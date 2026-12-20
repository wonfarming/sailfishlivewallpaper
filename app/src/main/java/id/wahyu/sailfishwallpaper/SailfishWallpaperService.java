package id.wahyu.sailfishwallpaper;
import android.content.*;
import android.graphics.Canvas;
import android.graphics.PixelFormat;
import android.os.*;
import android.service.wallpaper.WallpaperService;
import android.util.Log;
import android.view.*;
import android.view.Choreographer;
import java.util.*;

public final class SailfishWallpaperService extends WallpaperService {
    // v4.0.22 audit lanjutan: sistem bisa membuat beberapa
    // engine sekaligus (wallpaper aktif + pratinjau pemilih);
    // dulu hanya engine terakhir yang disimpan, trim memori
    // melewatkan engine lain. Sekarang semua engine hidup
    // disimpan, di-trim semua, dan dicabut saat destroy.
    private final Set<SailfishEngine> engines=
        Collections.synchronizedSet(new HashSet<>());
    @Override public Engine onCreateEngine(){
        SailfishEngine e=new SailfishEngine();
        engines.add(e); return e; }
    @Override public void onTrimMemory(int level){
        super.onTrimMemory(level);
        // v4.0.47 trim ringan (RUNNING_MODERATE ke bawah,
        // sering dipicu penghemat baterai OriginOS) jangan
        // membuang cache plate: decode ulang beruntun =
        // freeze+flicker. Hanya tekanan memori nyata.
        if(level<ComponentCallbacks2.TRIM_MEMORY_RUNNING_LOW)
            return;
        // v4.0.7 recycle bitmap di thread render, jangan
        // balapan dengan frame yang sedang menggambar
        List<SailfishEngine> copy;
        synchronized(engines){ copy=new ArrayList<>(engines); }
        for(SailfishEngine e:copy)e.postTrimMemory();
    }
    private final class SailfishEngine extends Engine {
        private volatile SceneRenderer renderer;
        private PowerManager powerManager; // di-cache, bukan per frame
        private Choreographer choreographer; // thread render saja
        // v4.0.7 MESIN LANCAR: frame loop + draw di thread
        // render khusus. Dulu di main thread: berebut dengan
        // UI launcher, GC, dan penulisan prefs refresh ->
        // frame telat tidak teratur (patah-patah), padahal
        // pratinjau aplikasi mulus.
        private HandlerThread renderThread;
        private Handler renderHandler;
        // v4.0.22 audit lanjutan: renderThread/renderHandler/
        // destroyed dijaga satu lock. Dulu ensureRenderThread/
        // postRender tanpa sinkronisasi: dua thread bisa membuat
        // dua thread render (satu bocor), dan postRender sesudah
        // onDestroy menghidupkan lagi thread render engine yang
        // sudah hancur (renderer sudah di-release).
        private final Object renderLock=new Object();
        private boolean destroyed=false; // dijaga renderLock
        private boolean isDestroyedEngine(){
            synchronized(renderLock){ return destroyed; }
        }
        private void ensureRenderThread(){
            synchronized(renderLock){
                if(destroyed||renderHandler!=null)return;
                renderThread=new HandlerThread("sailfish-render",
                    android.os.Process.THREAD_PRIORITY_DISPLAY);
                renderThread.start();
                renderHandler=new Handler(renderThread.getLooper());
            }
        }
        /** Post ke thread render; false bila engine sudah
         *  destroy (tidak menghidupkan thread lagi). Posting
         *  di dalam lock supaya tidak menyalip onDestroy:
         *  runnable yang diterima selalu antre sebelum
         *  runnable release di onDestroy. */
        private boolean postRender(Runnable r){
            synchronized(renderLock){
                if(destroyed)return false;
                if(renderHandler==null){
                    renderThread=new HandlerThread("sailfish-render",
                        android.os.Process.THREAD_PRIORITY_DISPLAY);
                    renderThread.start();
                    renderHandler=new Handler(
                        renderThread.getLooper());
                }
                return renderHandler.post(r);
            }
        }
        /** Seperti postRender tapi tidak membuat thread baru
         *  hanya untuk berhenti/trim. */
        private boolean postRenderIfAlive(Runnable r){
            synchronized(renderLock){
                if(destroyed||renderHandler==null)return false;
                return renderHandler.post(r);
            }
        }
        void postTrimMemory(){
            if(isDestroyedEngine())return;
            if(postRenderIfAlive(()->{
                if(renderer!=null)renderer.trimMemory();
            }))return;
            // Thread render belum pernah dibuat: tidak ada frame
            // yang balapan, trim langsung aman. Di dalam lock
            // yang sama dengan penanda destroyed onDestroy,
            // supaya trim tidak menyalip release renderer.
            synchronized(renderLock){
                if(!destroyed&&renderHandler==null&&renderer!=null)
                    renderer.trimMemory();
            }
        }
        // pacing adaptif: EMA waktu draw + target 60/30 rata
        private double drawEmaMs=0;
        private long adaptiveTargetNs=33_333_333L; // v4.0.51 dasar 30
        private long adaptiveSinceNs=0;
        // ditulis onSurfaceCreated (main), dibaca/diubah draw (render)
        private volatile boolean hwCanvasOk=true;
        private volatile int hwNullStreak=0;
        private volatile long hwRetryAtMs=0;
        private volatile int hwFailCount414=0; // v4.1.4 backoff
        private int drawFailStreak=0; // thread render saja
        // v3.7.5 latar joss: visibilitas dan surface dipisah. Dulu
        // onSurfaceDestroyed ikut mengosongkan visible, jadi surface
        // yang dibuat lagi (rotasi/ganti launcher/split-screen) tidak
        // pernah menghidupkan loop sampai visibilitas berubah lagi.
        private volatile boolean visible, surfaceAlive, screenOn=true;
        private volatile boolean loopRunning; // dibaca thread lain
        // anti loop ganda: start/stop/frame semua diserialkan
        // di thread render + removeFrameCallback sebelum post,
        // jadi hanya satu rantai frame yang pernah hidup.
        private volatile long lastRefreshCheck=0;
        // v4.0.53 watchdog rantai frame + token surface +
        // vote frame-rate (anti LTPO hunting/dim)
        private volatile long lastFrameCbNs453=0;
        private volatile int surfaceGen453=0;
        // v4.1.7 -1 = surface ini belum pernah divote
        // (keadaan bawaan tanpa vote); 0 = vote sudah
        // dibersihkan eksplisit; >0 = vote terpasang
        private volatile float votedFps453=-1f;
        // v4.1.6 vote yang diinginkan bertahan antar-
        // surface/loop/unlock (applied votedFps453 boleh
        // 0 di surface baru, desired tidak ikut reset)
        private volatile float desiredVote416=0f;
        private long voteHardSinceMs454=0, voteClearSinceMs454=0;
        // log diagnostik ringan build uji (.test saja):
        // transisi saverState/targetFps/canvasMode +
        // deltaAlpha ekstrem, throttle 1 dtk
        private String diagSaverState416="";
        private long diagTargetNs416=0;
        private String diagCanvasMode416="";
        private long diagLastLogMs416=0;
        // v4.1.7 log diperluas: delta antar-frame, powerSave,
        // surfaceGeneration, alasan fallback SW, vote
        // terpasang; transisi apa pun memaksa log seketika
        private long diagLastDrawNs417=0;
        private boolean diagPowerSave417=false;
        private int diagSurfaceGen417=-1;
        private float diagVoted417=-99f;
        private volatile String fallbackReason417="none";
        private volatile long lastPaceNs417=33_333_333L;
        // v4.1.8 scroll app drawer: offset berubah = scroll
        // aktif; statistik frameMs min/max + jankCount per
        // jendela log, canvasMode + scroll ikut dicatat
        private volatile long lastOffsetChangeMs418=0;
        private volatile float offsetX418=0f;
        // v4.1.9 scroll drawer vertikal: pantau Y + piksel
        private volatile float offsetY419=0f;
        private volatile int offsetXp419=0, offsetYp419=0;
        private volatile boolean scrollActive418=false;
        private double statFrameMsMin418=999.0;
        private double statFrameMsMax418=0.0;
        private int statJank418=0, statFrames418=0;
        private long lastDueNs418=0;
        private boolean diagEnabled416(){
            try{ return getPackageName()!=null
                &&getPackageName().endsWith(".test"); }
            catch(Throwable t){ return false; }
        }
        private void diagLog416(String saverState,
                long targetNs,String canvasMode,
                float deltaAlpha,boolean force){
            if(!diagEnabled416())return;
            long now=System.currentTimeMillis();
            long drawNs=System.nanoTime();
            long frameDeltaMs=diagLastDrawNs417==0?-1
                :(drawNs-diagLastDrawNs417)/1_000_000L;
            diagLastDrawNs417=drawNs;
            boolean transition=!saverState.equals(diagSaverState416)
                ||!canvasMode.equals(diagCanvasMode416)
                ||powerSave!=diagPowerSave417
                ||surfaceGen453!=diagSurfaceGen417
                ||votedFps453!=diagVoted417;
            boolean changed=transition
                ||targetNs!=diagTargetNs416;
            if(!force&&!changed&&deltaAlpha<=0.02f
                    &&frameDeltaMs<=50L)return;
            if(!force&&!transition
                    &&now-diagLastLogMs416<1000L)return;
            diagSaverState416=saverState;
            diagTargetNs416=targetNs;
            diagCanvasMode416=canvasMode;
            diagPowerSave417=powerSave;
            diagSurfaceGen417=surfaceGen453;
            diagVoted417=votedFps453;
            diagLastLogMs416=now;
            Log.i("LGA416","ts="+now
                +" saverState="+saverState
                +" powerSave="+powerSave
                +" targetFps="+(targetNs>0
                    ?Math.round(1e9/targetNs):0)
                +" vote="+desiredVote416
                +" voted="+votedFps453
                +" canvasMode="+canvasMode
                +" fallback="+fallbackReason417
                +" surfaceGen="+surfaceGen453
                +" frameDeltaMs="+frameDeltaMs
                +" frameMsMin="+(statFrames418==0?-1
                    :Math.round(statFrameMsMin418))
                +" frameMsMax="+Math.round(statFrameMsMax418)
                +" jankCount="+statJank418
                +" frames="+statFrames418
                +" scroll="+scrollActive418
                +" paceMs="+(lastPaceNs417/1_000_000L)
                +" offsetX="+offsetX418
                +" deltaAlpha="+deltaAlpha);
            statFrameMsMin418=999.0; statFrameMsMax418=0.0;
            statJank418=0; statFrames418=0;
        }
        private int demoteCount454=0; private long promoteCooldownUntilMs454=0;
        private int vsyncBigStreak453=0; // thread render saja
        private long lowEmaSinceNs453=0, highEmaSinceNs453=0;
        private boolean powerSave=false; private long powerSaveCheckedNs=0;
        // v4.0.51 thermal status (THERMAL_STATUS_*), dicek
        // maks 1x/5 dtk seperti power-save; -1 = tidak tahu
        private int thermalStatus451=-1;
        private long thermalCheckedNs451=0;
        // konteks perangkat: baterai lemah/hemat saja.
        // Sensor cahaya dibuang v4.0.21 (takut ngedim/flicker).
        private long batteryCheckedNs=0;
        private float batterySaver=0f;
        private final SharedPreferences.OnSharedPreferenceChangeListener prefListener=
            (sp,key)->{
                // Loop frame yang jalan menggambar data baru di frame
                // berikutnya (<33 mdtk); draw() ekstra per kunci prefs
                // yang ditulis refresh hanya membuang baterai. Hanya
                // hidupkan loop bila ia mati padahal harus jalan.
                if(visible&&surfaceAlive&&screenOn)ensureLoopAlive453();
            };
        private final BroadcastReceiver tickReceiver=new BroadcastReceiver(){
            @Override public void onReceive(Context c,Intent i){
                String a=i==null?null:i.getAction();
                if(Intent.ACTION_SCREEN_OFF.equals(a)){
                    screenOn=false; stopLoop(); // layar mati: nol frame
                }else if(PowerManager.ACTION_POWER_SAVE_MODE_CHANGED
                        .equals(a)){
                    // v4.1.4 invalidasi seketika via broadcast,
                    // polling IPC di loop diturunkan ke 30 dtk
                    powerSaveCheckedNs=0; batteryCheckedNs=0;
                    // v4.1.7 baca keadaan baru sekarang juga
                    // di thread render: power-save aktif =
                    // vote dibersihkan SEKALI (0), sesudah
                    // itu tidak ada request refresh-rate
                    // sama sekali, OS memegang 30 FPS penuh
                    try{
                        PowerManager pm=(PowerManager)
                            getSystemService(POWER_SERVICE);
                        powerSave=pm!=null&&pm.isPowerSaveMode();
                    }catch(Throwable ignored){}
                    final boolean psNow416=powerSave;
                    postRender(()->voteFrameRate453(
                        psNow416,psNow416));
                    if(visible&&surfaceAlive&&screenOn)
                        ensureLoopAlive453();
                }else if(Intent.ACTION_POWER_CONNECTED.equals(a)
                        ||Intent.ACTION_POWER_DISCONNECTED
                            .equals(a)){
                    // v4.3.0 charging berubah: polling baterai
                    // 60 dtk diinvalidasi seketika supaya tier
                    // saver tidak basi semenit
                    batteryCheckedNs=0;
                    if(visible&&surfaceAlive&&screenOn)
                        ensureLoopAlive453();
                }else if(Intent.ACTION_SCREEN_ON.equals(a)){
                    screenOn=true;
                    if(visible&&surfaceAlive)startLoop();
                }else if(visible&&surfaceAlive&&screenOn){
                    ensureLoopAlive453(); // watchdog loop mati/basi
                }
            }
        };
        private Choreographer choreographer(){
            // hanya dipanggil di thread render (Looper sendiri)
            if(choreographer==null)choreographer=Choreographer.getInstance();
            return choreographer;
        }
        /** Idempoten, aman dari thread mana pun: pekerjaan
         *  loop selalu dieksekusi di thread render. */
        private void startLoop(){
            postRender(()->{
                if(isDestroyedEngine()||loopRunning||!visible
                        ||!surfaceAlive||!screenOn||renderer==null)
                    return;
                loopRunning=true;
                baseFrameNs=0; lastDrawNs=0;
                nextDrawNs=0; drawEmaMs=0;
                // v4.0.53 EMA vsync direset: nilai basi 120 Hz
                // tidak boleh bertahan sesudah saver menurunkan
                // refresh-rate (akar celah frame sporadis)
                vsyncNs=16_666_667.0; vsyncBigStreak453=0;
                lowEmaSinceNs453=0; highEmaSinceNs453=0;
                lastFrameCbNs453=System.nanoTime();
                // v4.0.51 mulai dari dasar aman 30 fps rata;
                // naik 60 hanya sesudah draw terbukti muat
                adaptiveTargetNs=33_333_333L; adaptiveSinceNs=0;
                // v4.1.6 timer vote + desiredVote + cooldown
                // TIDAK direset per loop/surface/unlock:
                // reset lama membuat saver aktif divote 60
                // lagi lalu melangkah 30 sesudah 5 dtk
                // berulang tiap visibilitas berubah
                // v4.1.7 vote terpasang TIDAK direset di
                // startLoop: reset lama membuat setFrameRate
                // dikirim ulang tiap visibilitas/unlock pada
                // surface yang sama = negosiasi refresh-rate
                // berulang dengan OriginOS (brightness
                // melangkah). Reset hanya saat surface
                // benar-benar berganti (onSurfaceCreated/
                // Destroyed -> -1).
                choreographer().removeFrameCallback(frameCb);
                choreographer().postFrameCallback(frameCb);
            });
        }
        /** v4.0.53 loopRunning bukan bukti rantai frame hidup:
         *  bila callback terakhir >2 dtk padahal harus jalan,
         *  paksa rantai baru (flag basi = freeze permanen). */
        private void ensureLoopAlive453(){
            if(!loopRunning){ startLoop(); return; }
            long last=lastFrameCbNs453;
            if(last>0&&System.nanoTime()-last<2_000_000_000L)
                return;
            postRender(()->{
                if(isDestroyedEngine()||!visible||!surfaceAlive
                        ||!screenOn||renderer==null)return;
                loopRunning=true;
                baseFrameNs=0; nextDrawNs=0;
                lastFrameCbNs453=System.nanoTime();
                choreographer().removeFrameCallback(frameCb);
                choreographer().postFrameCallback(frameCb);
            });
        }
        /** v4.1.7 vote frame-rate surface (API 30+):
         *  power-save EKSPLISIT = TANPA vote sama sekali
         *  (want 0). Vote lama dibersihkan sekali dengan
         *  setFrameRate(0) hanya bila memang terpasang di
         *  surface ini; surface baru (voted -1) tidak
         *  dipanggil sama sekali. OS memegang 30 FPS penuh
         *  tanpa negosiasi ulang tiap unlock/surface.
         *  Saver keras turunan thermal/baterai tetap vote
         *  30 hysteresis; normal vote 60 sesudah bebas
         *  saver 15 dtk. */
        private void voteFrameRate453(boolean hardSaver,
                boolean explicitPowerSave){
            if(Build.VERSION.SDK_INT<30)return;
            // v4.0.54 hysteresis waktu: saver/thermal berayun
            // di ambang tidak mengganti vote berulang (LTPO
            // ganti refresh = dim melangkah)
            long nowV=System.currentTimeMillis();
            if(hardSaver){ if(voteHardSinceMs454==0)
                    voteHardSinceMs454=nowV; voteClearSinceMs454=0; }
            else { if(voteClearSinceMs454==0)
                    voteClearSinceMs454=nowV; voteHardSinceMs454=0; }
            // v4.2.3 hemat baterai: vote panel 30 sejalan
            // presentasi 30 rata; power-save eksplisit
            // tetap tanpa vote (OS memegang, v4.1.7)
            float want=LiveLogic.voteFps423(explicitPowerSave);
            desiredVote416=want;
            if(votedFps453==want)return;
            if(want==0f&&votedFps453<0f){
                // surface baru belum pernah divote: keadaan
                // bawaan sudah tanpa vote, JANGAN panggil
                // setFrameRate sama sekali
                votedFps453=0f; return;
            }
            try{
                Surface s=getSurfaceHolder().getSurface();
                if(s!=null&&s.isValid()){
                    s.setFrameRate(want,want==0f
                        ?Surface.FRAME_RATE_COMPATIBILITY_DEFAULT
                        :Surface.FRAME_RATE_COMPATIBILITY_FIXED_SOURCE);
                    votedFps453=want;
                }
            }catch(Throwable ignored){}
        }
        private void stopLoop(){
            // v4.0.22 lewat lock yang sama: dulu cek-null lalu
            // post bisa balapan onDestroy (NPE / post ke thread
            // yang sudah quit).
            postRenderIfAlive(()->{
                loopRunning=false;
                if(choreographer!=null)
                    choreographer.removeFrameCallback(frameCb);
            });
        }
        // v3.0.7: frame mengikuti vsync layar (Choreographer) dan
        // waktu animasi monoton dari frameTimeNanos dipetakan ke
        // wall-clock, jadi gerak kecepatan konstan tidak patah-patah
        // oleh jitter Handler.
        private long baseWallMs=0, baseFrameNs=0;
        // v3.4.9 frame pacing: ukur periode vsync layar (60/90/120Hz)
        // dengan EMA, target 60fps rata dengan toleransi setengah
        // vsync supaya gerak tidak patah-patah di semua refresh rate,
        // dan jam animasi disinkron ulang ke wall-clock bila meleset
        // (mis. sesudah deep sleep) agar matahari/bulan tidak loncat.
        private long lastFrameNs=0, lastDrawNs=0, nextDrawNs=0;
        private long lastVisibleRefreshMs=0;
        private double vsyncNs=16_666_667.0;
        private final Choreographer.FrameCallback frameCb=frameTimeNs->{
            // v4.0.22 audit lanjutan: try/catch/finally. Dulu
            // exception di tengah frame (mis. refreshAsync)
            // membunuh rantai frame permanen padahal
            // loopRunning tetap true, jadi watchdog tidak
            // pernah menghidupkannya lagi. Sekarang exception
            // ditelan dan rantai diposting ulang di finally
            // selama loop memang harus jalan; bila keadaan
            // berhenti, loopRunning dikosongkan konsisten.
            try{
                if(!visible||!surfaceAlive||!screenOn){ loopRunning=false; return; }
                lastFrameCbNs453=frameTimeNs;
                if(baseFrameNs==0){ baseFrameNs=frameTimeNs;
                    baseWallMs=System.currentTimeMillis();
                    lastFrameNs=0; lastDrawNs=0; }
                if(lastFrameNs>0){
                    long d=frameTimeNs-lastFrameNs;
                    // v4.0.53 EMA vsync tidak macet saat refresh
                    // turun 120->60 (saver): delta besar konsisten
                    // 4x = snap; jank tunggal tetap ditolak.
                    if(d>vsyncNs*1.5&&d<40_000_000L)
                        vsyncBigStreak453++;
                    else vsyncBigStreak453=0;
                    vsyncNs=LiveLogic.snapVsync414(
                        LiveLogic.vsyncEma453(vsyncNs,d,
                        vsyncBigStreak453)); // v4.1.4 snap standar
                }
                lastFrameNs=frameTimeNs;
                long nowMs=baseWallMs+(frameTimeNs-baseFrameNs)/1_000_000L;
                long wall=System.currentTimeMillis();
                if(Math.abs(wall-nowMs)>500L){
                    baseFrameNs=frameTimeNs; baseWallMs=wall; nowMs=wall;
                }
                // v3.5.9 low-power: mode hemat baterai = 30fps, gerak
                // tetap halus karena delta ter-clamp; offscreen frame
                // berhenti total di onVisibilityChanged.
                float saver=deviceSaver(frameTimeNs);
                // v4.0.7 pacing adaptif: baterai hemat tetap
                // membatasi, selain itu 60 fps bila draw muat,
                // 30 fps RATA bila draw berat berkelanjutan.
                // v4.0.47 saver tidak pernah 15 fps (patah
                // terasa flicker/dim); hemat dari tier
                // kualitas renderer, frame tetap 30 rata
                // v4.0.51: 30 fps rata dasar anti-dim/flicker,
                // 60 fps hanya bila draw terbukti muat dan
                // saver/thermal aman; turun halus ke 30 saat
                // battery saver / thermal / frame-drop, tanpa
                // reset deadline (tanpa judder/dim melangkah)
                boolean ps453=isPowerSave(frameTimeNs);
                int th453=thermalStatus451(frameTimeNs);
                voteFrameRate453(ps453||saver>=0.45f||th453>=3,ps453);
                // v4.0.53 dwell = lama EMA rendah/tinggi
                // BERKELANJUTAN (dulu lama di target: EMA baru
                // turun langsung promosi 60 karena dwell lama)
                if(drawEmaMs>0&&drawEmaMs<4.5){ // v4.0.54 sama ambang frameTarget
                    if(lowEmaSinceNs453==0)
                        lowEmaSinceNs453=frameTimeNs;
                }else lowEmaSinceNs453=0;
                if(drawEmaMs>11.0){
                    if(highEmaSinceNs453==0)
                        highEmaSinceNs453=frameTimeNs;
                }else highEmaSinceNs453=0;
                boolean at60_453=adaptiveTargetNs<=16_666_667L;
                long dwell451=at60_453
                    ?Math.max(highEmaSinceNs453==0?0
                        :(frameTimeNs-highEmaSinceNs453)/1_000_000L,
                        (saver>=0.30f||th453==2)
                            &&adaptiveSinceNs!=0
                            ?(frameTimeNs-adaptiveSinceNs)
                                /1_000_000L:0)
                    :(lowEmaSinceNs453==0?0
                        :(frameTimeNs-lowEmaSinceNs453)
                            /1_000_000L);
                // v4.2.3 hemat baterai vivo: tidak promosi
                // 60 fps lagi, selalu 30 fps rata (paceFloor
                // + kuantisasi vsync di bawah tetap menjaga
                // interval rata, judder saver tidak balik)
                long targetNs=LiveLogic.frameTarget423();
                // v4.0.54 anti ping-pong promosi: sesudah
                // demosi EMA, promosi ditahan cooldown/latch
                if(!at60_453&&targetNs<adaptiveTargetNs
                        &&(promoteCooldownUntilMs454<0
                            ||wall<promoteCooldownUntilMs454))
                    targetNs=adaptiveTargetNs;
                if(at60_453&&targetNs>adaptiveTargetNs
                        &&drawEmaMs>11.0){
                    demoteCount454++;
                    long cd=LiveLogic.promoteCooldown454(
                        demoteCount454);
                    promoteCooldownUntilMs454=cd<0?-1L:wall+cd;
                }
                // v4.0.53 target dikuantisasi kelipatan vsync:
                // interval rata (90/144 Hz tidak judder pola)
                // v4.1.7 lantai pacing 30 fps saat power-save
                // atau latch software canvas: presentasi 60
                // dari draw SW full-screen menumpuk antrean
                scrollActive418=LiveLogic.scrollActive419(
                    lastOffsetChangeMs418,wall);
                if(renderer!=null)renderer.setScrollActive418(
                    scrollActive418);
                long paceNs=LiveLogic.quantizeFrameTarget453(
                    LiveLogic.paceFloor419(targetNs,ps453,
                        !hwCanvasOk,scrollActive418,drawEmaMs,
                        (long)vsyncNs),
                    (long)vsyncNs);
                lastPaceNs417=paceNs;
                if(nextDrawNs==0)nextDrawNs=frameTimeNs;
                boolean due=frameTimeNs>=nextDrawNs-(long)(vsyncNs/2);
                if(due){
                    lastDrawNs=frameTimeNs;
                    nextDrawNs=LiveLogic.advanceFrameDeadline417(
                        nextDrawNs,frameTimeNs,paceNs,(long)vsyncNs);
                    long drawStartNs=System.nanoTime();
                    boolean ok453=draw(nowMs);
                    double drawMs=(System.nanoTime()-drawStartNs)
                        /1_000_000.0;
                    // frame gagal/null bukan sampel murah: penalti
                    // supaya surface bermasalah tidak promosi 60
                    drawEmaMs=LiveLogic.drawEmaUpdate(drawEmaMs,
                        ok453?drawMs:25.0);
                    // v4.1.8 statistik jank per jendela log
                    statFrames418++;
                    if(drawMs<statFrameMsMin418)
                        statFrameMsMin418=drawMs;
                    if(drawMs>statFrameMsMax418)
                        statFrameMsMax418=drawMs;
                    if(lastDueNs418>0&&LiveLogic.jank418(
                            (frameTimeNs-lastDueNs418)
                                /1_000_000L,paceNs))
                        statJank418++;
                    lastDueNs418=frameTimeNs;
                    if(adaptiveSinceNs==0)adaptiveSinceNs=frameTimeNs;
                    // v4.0.51 target frame ini menjadi target
                    // adaptif berikutnya; dwell dari perubahan
                    // terakhir, deadline TIDAK direset (reset
                    // fase = judder/dim tiap transisi 60<->30)
                    if(targetNs!=adaptiveTargetNs){
                        adaptiveTargetNs=targetNs;
                        adaptiveSinceNs=frameTimeNs;
                    }
                    if(nowMs-lastRefreshCheck>=60_000L
                            &&!scrollActive418){
                        // v4.1.8 refresh cuaca ditunda selama
                        // scroll drawer (retry frame berikut)
                        lastRefreshCheck=nowMs;
                        Weather.refreshAsync(SailfishWallpaperService.this,null);
                    }
                }
            }catch(Throwable ignored){
                // satu frame gagal tidak mematikan loop
            }finally{
                if(loopRunning&&visible&&surfaceAlive&&screenOn
                        &&!isDestroyedEngine()){
                    // satu rantai frame saja: callback basi dari
                    // transisi Terapkan/onSurfaceChanged tidak
                    // memposting loop kedua
                    // v4.3.0 tidur sampai mendekati deadline
                    // gambar berikutnya: thread render tidak
                    // bangun di tiap vsync panel (60-120x/dtk)
                    // hanya untuk cek deadline; presentasi
                    // tetap 30 fps rata ter-align vsync.
                    try{
                        long delay430=LiveLogic
                            .frameCallbackDelay430(
                                System.nanoTime(),nextDrawNs,
                                (long)vsyncNs);
                        if(delay430>0)
                            choreographer()
                                .postFrameCallbackDelayed(
                                    this.frameCb,delay430);
                        else choreographer()
                            .postFrameCallback(this.frameCb);
                    }
                    catch(Throwable t){ loopRunning=false; }
                }else loopRunning=false;
            }
        };
        @Override public void onCreate(SurfaceHolder h){
            super.onCreate(h); setTouchEventsEnabled(false); // v4.0.23 sentuh dibuang
            // v4.0.68 paksa RGBA_8888: permukaan default
            // RGB565 mengkuantisasi gradien langit jadi
            // blok +1 level (pita), walau semua efek OFF
            try{ getSurfaceHolder().setFormat(
                PixelFormat.RGBA_8888); }catch(Throwable ignored){}
            try{
                PowerManager pm=(PowerManager)getSystemService(POWER_SERVICE);
                screenOn=pm==null||pm.isInteractive();
            }catch(Throwable ignored){ screenOn=true; }
            ensureRenderThread(); // v4.0.7 thread render khusus
            renderer=new SceneRenderer(SailfishWallpaperService.this);
            renderer.prewarmBitmaps(); // v3.9.0 decode latar
            // kerangka latar ala Bus Radar: tick per menit + heartbeat + job
            // v4.0.22 engine pratinjau (pemilih wallpaper) tidak
            // boleh memasang/membatalkan scheduler: schedule()
            // membatalkan alarm/job bila wallpaper belum aktif,
            // jadi sekadar membuka pratinjau bisa mematikan
            // update latar wallpaper yang sedang terpasang.
            if(!isPreview())
                LiveScheduler.schedule(SailfishWallpaperService.this);
            lastRefreshCheck=System.currentTimeMillis();
            // visibilitas pertama sesudah ini tidak mengulang
            // schedule+refresh yang baru saja dilakukan onCreate
            lastVisibleRefreshMs=lastRefreshCheck;
            Weather.refreshAsync(SailfishWallpaperService.this,null);
            try{
                IntentFilter f=new IntentFilter(LiveScheduler.ACTION_REDRAW);
                f.addAction(Intent.ACTION_SCREEN_OFF);
                f.addAction(Intent.ACTION_SCREEN_ON);
                f.addAction(PowerManager
                    .ACTION_POWER_SAVE_MODE_CHANGED); // v4.1.4
                f.addAction(Intent.ACTION_POWER_CONNECTED);
                f.addAction(Intent.ACTION_POWER_DISCONNECTED);
                if(Build.VERSION.SDK_INT>=33)
                    registerReceiver(tickReceiver,f,
                        Context.RECEIVER_NOT_EXPORTED);
                else
                    registerReceiver(tickReceiver,f);
            }catch(Throwable ignored){}
            try{ getSharedPreferences("sailfish_wallpaper",MODE_PRIVATE)
                .registerOnSharedPreferenceChangeListener(prefListener);
            }catch(Throwable ignored){}
            if(visible&&surfaceAlive&&screenOn)startLoop();
        }
        /** Faktor hemat perangkat, dicek maks 1x/60 dtk
         *  (v4.3.0; power-save/charging menginvalidasi
         *  seketika lewat broadcast): baterai lemah tidak
         *  charging / mode hemat. */
        private float deviceSaver(long frameTimeNs){
            if(batteryCheckedNs!=0
                    &&frameTimeNs-batteryCheckedNs
                        <LiveLogic.batteryPollNs430())
                return batterySaver;
            batteryCheckedNs=frameTimeNs;
            try{
                Intent bi=registerReceiver(null,
                    new IntentFilter(Intent.ACTION_BATTERY_CHANGED));
                int level=-1; boolean charging=false;
                if(bi!=null){
                    int lv=bi.getIntExtra(
                        BatteryManager.EXTRA_LEVEL,-1);
                    int sc=bi.getIntExtra(
                        BatteryManager.EXTRA_SCALE,100);
                    if(lv>=0&&sc>0)level=lv*100/sc;
                    int st=bi.getIntExtra(
                        BatteryManager.EXTRA_STATUS,-1);
                    charging=st==BatteryManager.BATTERY_STATUS_CHARGING
                        ||st==BatteryManager.BATTERY_STATUS_FULL;
                }
                batterySaver=LiveLogic.batterySaverFactor(level,
                    charging,isPowerSave(frameTimeNs));
            }catch(Throwable t){ batterySaver=0f; }
            return batterySaver;
        }
        @Override public void onVisibilityChanged(boolean v){
            visible=v;
            if(v){ // v3.8.7 toggle visibilitas beruntun (buka-tutup
                   // panel/launcher) tidak memukul IPC+refresh tiap
                   // kali; loop frame tetap hidup seketika.
                   long nowV=System.currentTimeMillis();
                   // v4.1.8 visibilitas parsial (drawer terbuka):
                   // schedule+refresh ditunda bila scroll aktif,
                   // lastVisibleRefreshMs tidak distempel supaya
                   // toggle berikut mencoba lagi
                   if(nowV-lastVisibleRefreshMs>=10_000L
                           &&!LiveLogic.scrollActive419(
                               lastOffsetChangeMs418,nowV)){
                       lastVisibleRefreshMs=nowV;
                       if(!isPreview()) // pratinjau: jangan sentuh scheduler
                           LiveScheduler.schedule(SailfishWallpaperService.this);
                       lastRefreshCheck=nowV;
                       Weather.refreshAsync(SailfishWallpaperService.this,null);
                   }
                   startLoop(); }
            else stopLoop(); // offscreen: frame berhenti total
        }
        // v3.6.0 audit: surface hancur lalu dibuat lagi (rotasi,
        // ganti launcher, split-screen) dulu mematikan loop frame
        // permanen sampai visibilitas berubah. Sekarang hidup lagi.
        @Override public void onSurfaceCreated(SurfaceHolder h){
            super.onSurfaceCreated(h);
            surfaceAlive=true;
            surfaceGen453++; votedFps453=-1f;
            // v4.1.6 latch fallback canvas + backoff
            // BERTAHAN antar-surface/unlock: reset lama
            // mencoba hardware lagi tiap surface baru =
            // transisi HW<->SW berulang saat saver
            startLoop(); // watchdog: surface baru = loop hidup lagi
        }
        @Override public void onSurfaceChanged(SurfaceHolder h,int f,int w,int ht){
            super.onSurfaceChanged(h,f,w,ht);
            surfaceAlive=true;
            // v4.0.7 ukuran surface diterapkan di thread
            // render (draw juga menerapkannya tiap frame)
            if(renderer!=null)postRender(
                ()->renderer.setSurfaceSize(w,ht));
            // v3.8.7 loop yang jalan menggambar ukuran baru di
            // frame berikutnya; draw() langsung di sini dulu
            // membuat frame dobel di luar pacing.
            if(visible&&screenOn&&!loopRunning)startLoop();
        }
        @Override public void onOffsetsChanged(float x,float y,float xs,float ys,int xp,int yp){
            // v2.7.3 parallax dibuang, wallpaper diam.
            // v4.1.8 hanya catat waktu+posisi scroll (volatile,
            // tanpa draw/postRender/beban): jendela scroll
            // aktif dipakai pacing + isolasi beban drawer.
            // v4.1.9 sumbu mana pun: scroll drawer vertikal
            // mengubah Y/piksel tanpa X; dulu jendela scroll
            // tidak aktif dan isolasi beban tidak bekerja
            if(LiveLogic.offsetChanged419(offsetX418,
                    offsetY419,offsetXp419,offsetYp419,
                    x,y,xp,yp)){
                offsetX418=x; offsetY419=y;
                offsetXp419=xp; offsetYp419=yp;
                lastOffsetChangeMs418=
                    System.currentTimeMillis();
            }
        }
        @Override public void onTouchEvent(MotionEvent e){
            // v4.0.23 efek sentuh/parallax DIBUANG total.
            super.onTouchEvent(e);
        }
        @Override public void onDestroy(){
            visible=false; surfaceAlive=false; loopRunning=false;
            engines.remove(this);
            // v4.0.22 tandai destroyed + cabut handler/thread
            // di dalam lock dulu: postRender/startLoop yang
            // balapan sesudah ini ditolak, tidak menghidupkan
            // thread render engine mati.
            Handler h; HandlerThread t;
            synchronized(renderLock){
                if(destroyed){ super.onDestroy(); return; }
                destroyed=true;
                h=renderHandler; t=renderThread;
                renderHandler=null; renderThread=null;
            }
            // v4.0.7 berhenti + release bitmap di thread
            // render, baru thread dimatikan (tidak balapan
            // recycle vs frame yang sedang menggambar).
            // Runnable yang sudah antre sebelum destroy tetap
            // jalan sebelum release ini (urutan antrean sama).
            if(h!=null){
                h.post(()->{
                    loopRunning=false;
                    if(choreographer!=null)
                        choreographer.removeFrameCallback(frameCb);
                    if(renderer!=null)renderer.release();
                });
                if(t!=null)t.quitSafely();
            }else if(renderer!=null)renderer.release();
            try{ unregisterReceiver(tickReceiver); }catch(Throwable ignored){}
            try{ getSharedPreferences("sailfish_wallpaper",MODE_PRIVATE)
                .unregisterOnSharedPreferenceChangeListener(prefListener); }catch(Throwable ignored){}
            super.onDestroy();
        }
        @Override public void onSurfaceDestroyed(SurfaceHolder h){
            // visible TIDAK dikosongkan: itu keadaan wallpaper, bukan
            // surface. Surface berikutnya menghidupkan loop lagi.
            surfaceAlive=false; surfaceGen453++; votedFps453=-1f;
            stopLoop(); super.onSurfaceDestroyed(h);
        }
        /** Cek mode hemat baterai adalah IPC ke system server; dulu
         *  dipanggil tiap frame. Sekarang maks 1x per 5 dtk. */
        private boolean isPowerSave(long frameTimeNs){
            if(powerSaveCheckedNs!=0
                    &&frameTimeNs-powerSaveCheckedNs<30_000_000_000L)
                return powerSave;
            powerSaveCheckedNs=frameTimeNs;
            try{
                if(powerManager==null)
                    powerManager=(PowerManager)getSystemService(POWER_SERVICE);
                powerSave=powerManager!=null&&powerManager.isPowerSaveMode();
            }catch(Throwable t){ powerSave=false; }
            return powerSave;
        }
        /** Status thermal perangkat (API 29+), maks 1x/10 dtk
         *  (v4.3.0; dulu 5 dtk).
         *  Dipakai frameTarget451: SEVERE ke atas = turun
         *  30 fps rata sebelum throttle memicu flicker/dim. */
        private int thermalStatus451(long frameTimeNs){
            if(thermalCheckedNs451!=0
                    &&frameTimeNs-thermalCheckedNs451
                        <LiveLogic.thermalPollNs430())
                return thermalStatus451;
            thermalCheckedNs451=frameTimeNs;
            try{
                if(android.os.Build.VERSION.SDK_INT>=29){
                    if(powerManager==null)powerManager=(PowerManager)
                        getSystemService(POWER_SERVICE);
                    thermalStatus451=powerManager==null?-1
                        :powerManager.getCurrentThermalStatus();
                }else thermalStatus451=-1;
            }catch(Throwable t){ thermalStatus451=-1; }
            return thermalStatus451;
        }
        private boolean draw(long now){
            // jangan lock+post buffer kosong bila belum ada
            // renderer: itu kedip hitam 60x/detik
            if(!surfaceAlive||renderer==null)return false;
            SurfaceHolder holder=null; Canvas c=null;
            int gen453=surfaceGen453;
            try{ holder=getSurfaceHolder(); }
            catch(Throwable t){ return false; }
            if(holder==null)return false;
            try{
                // v4.0.53 audit: satu exception lockHardwareCanvas
                // dulu = fallback software PERMANEN (hwRetryAtMs
                // tidak diset di jalur exception): CPU full-screen
                // selamanya = freeze+panas+dim. Jalur null dulu
                // menahan frame 9x (~300 ms freeze) lalu campur
                // software, retry tiap 30 dtk = flicker berkala.
                // Sekarang exception/null diperlakukan sama:
                // tahan buffer lama maks 2 frame, lalu software
                // sementara + retry hardware 30 dtk.
                // v4.1.7 retry hardware DILARANG saat power-
                // save: transisi SW->HW di tengah saver =
                // langkah luminance. Mode canvas beku selama
                // saver, retry ditunda sampai saver mati.
                if(!hwCanvasOk&&LiveLogic.hwRetryAllowed417(
                        powerSave,System.currentTimeMillis(),
                        hwRetryAtMs)){
                    hwCanvasOk=true; hwNullStreak=0; hwRetryAtMs=0;
                    fallbackReason417="hw-retry-after-saver";
                }
                boolean hwMode416=false;
                if(hwCanvasOk){
                    boolean hwThrew417=false;
                    try{ c=holder.lockHardwareCanvas(); }
                    catch(Throwable t){ c=null; hwThrew417=true; }
                    if(c==null){
                        // v4.1.6 gagal pertama langsung latch
                        // software + backoff: dulu 2 frame
                        // ditahan tanpa post (freeze) lalu
                        // pindah SW (luminance melangkah)
                        hwNullStreak++;
                        hwCanvasOk=false;
                        fallbackReason417=hwThrew417
                            ?"hw-lock-exception":"hw-lock-null";
                        hwFailCount414++;
                        hwRetryAtMs=System.currentTimeMillis()
                            +LiveLogic.hwRetryDelay414(
                                hwFailCount414); // v4.1.4 backoff
                    }else{ hwNullStreak=0; hwFailCount414=0;
                        hwMode416=true;
                        fallbackReason417="none"; }
                }
                if(c==null)c=holder.lockCanvas();
                if(c==null)return false;
                // surface berganti di tengah lock: jangan gambar
                // frame basi ke surface baru
                if(gen453!=surfaceGen453||!surfaceAlive)
                    return false;
                // thermal/power-save ikut tier kualitas renderer
                renderer.setDeviceContext(
                    LiveLogic.effectiveSaver453(batterySaver,
                        thermalStatus451,powerSave));
                String canvasMode416=hwMode416?"HW":"SW";
                renderer.draw(c,c.getWidth(),c.getHeight(),now,
                    Weather.code(SailfishWallpaperService.this),
                    Weather.temp(SailfishWallpaperService.this),
                    Weather.place(SailfishWallpaperService.this),0.5f,null,false,Weather.mode(SailfishWallpaperService.this));
                diagLog416(powerSave?"power-save"
                    :batterySaver>=0.45f?"hard-saver":"normal",
                    lastPaceNs417,canvasMode416,
                    renderer.lastSaverDelta416(),false);
                drawFailStreak=0;
                return true;
            }catch(Throwable ignored){
                // v4.0.47 frame gagal TIDAK ditutup warna gelap
                // penuh: sapuan biru gelap satu frame persis
                // flicker+dim yang dilaporkan Wahyu. Frame
                // parsial diposting apa adanya, frame berikut
                // menggambar utuh lagi.
                drawFailStreak++;
                return false;
            }
            finally{ if(c!=null)try{holder.unlockCanvasAndPost(c);}catch(Throwable ignored){} }
        }
    }
}
