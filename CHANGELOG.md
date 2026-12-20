## v4.3.2 (254) — teknologi mesin Kawan E9 di belakang layar, tampilan tetap
Wahyu: semua teknologi Kawan E9 yang layak dimasukkan, di belakang layar, tidak mengubah tampilan. Basis v4.3.1. Yang masuk sebagai konsep native Java (tanpa WebView/Tailwind/PWA): pemeriksa otomatis `tools/check-432.py` dijalankan build-apk.sh sebelum tes (versi sinkron, saveLayer panggilan 0, fxOrphan413 ada, WebView/Tailwind ditolak, split Korea tepat 182 aset + SCENE_LOCK=1 + tanpa Mercusuar/cloud/ambiences/KR2/Japan di nama aset); cache HTTP aux berversi skema 2 + timestamp + cadangan offline maks 7 hari + timeout adaptif power-save 4 dtk (normal tetap 6 dtk, provider fallback/circuit breaker lama tetap); kalender libur Korea berikutnya `nextKoreaHoliday432` dari kalender astronomis yang sudah ada (tanpa tabel kedaluwarsa); governor partikel hujan/salju dengan faktor saver persis rumus lama + reduced-motion sistem (animator duration scale 0) dibaca 1x/detik; safe-area inset status/nav/cutout hanya menambah padding menu; pencarian saklar diagnostik token label/grup/key. Widget cuaca/libur yang sudah ada dipertahankan apa adanya (tidak mengubah tampilan widget/scene). Guard: aset split Korea 182, saveLayer 0, fxOrphan413 OFF, hemat baterai 30 fps rata + smooth tetap. APK uji Korea saja, tanpa rilis/commit/push, belum terbukti di HP Wahyu.

## v4.3.1 (253) — posisi ukuran kincir angin ditukar
Wahyu: kincir angin ditukar posisi untuk ukurannya. Basis v4.3.0: tiga kincir kaki gunung kiri, yang besar (R 0.034w, hub y 0.560) pindah ke posisi yang kecil di kanan (x 0.190) dan yang kecil (R 0.026w, hub y 0.584) pindah ke posisi yang besar di kiri (x 0.055); kincir tengah (R 0.030w) tetap. Hanya array posisi/ukuran drawWindTurbine495 yang berubah, putaran smooth mengikuti angin/gust asli tidak diubah. Guard: aset split Korea 182, saveLayer 0, fxOrphan413 OFF, hemat baterai 30 fps rata + smooth tetap. APK uji Korea saja, tanpa rilis/commit/push, belum terbukti di HP Wahyu.

## v4.3.0 (252) — baterai awet saat terpasang, tanpa judder
Wahyu: buat baterai awet ketika dipasang, serta tidak judder. Audit basis v4.2.9: presentasi sudah 30 fps rata + vote panel 30 (v4.2.3), tetapi thread render masih bangun di setiap vsync panel (60-120x/dtk) hanya untuk memeriksa deadline gambar, polling sticky baterai 1x/10 dtk + thermal 1x/5 dtk, dan cek refresh 60 dtk selalu memicu update widget force 10 varian walau cache segar dan tidak ada data berubah. Perbaikan tanpa mengubah gambar/fps terlihat: callback Choreographer ditidurkan sampai mendekati deadline gambar (frameCallbackDelay430, delay dari waktu posting sesudah draw, margin anti-overshoot, bangun tetap ter-align vsync, ambang due dan interval presentasi 30 fps rata persis sama), polling baterai 60 dtk + thermal 10 dtk dengan invalidasi seketika lewat broadcast power-save/charging, widget hanya di-update force bila rencana refresh benar-benar jalan (widgetUpdateAfterRefresh430). Guard: aset split Korea 182, saveLayer 0, fxOrphan413 OFF, voting power-save tetap mati. APK uji Korea saja, tanpa rilis/commit/push, belum terbukti di HP Wahyu. Audit menyusul perintah Wahyu: aset repo 331 di disk + 30 cloud hanya di manifest (file tidak ada); split Korea 182 persis, 141 aset mercusuar + 8 ambiences + 30 entri cloud + launcher Mercusuar di-strip, 0 entri mercusuar/cloud/ambiences/KR2 di APK, scene terkunci KR, 0 string Japan/Jepang/Tokyo di dex (JP hanya tes penjaga). Registry saklar 80: 73 terlihat Korea semuanya menggerbang renderer, 7 yatim tersembunyi+OFF. Kandidat aset mati Korea (tidak pernah di-decode, hanya beban ukuran ~5,70 MB): branch*.png 4, scene-foreground.png, sailboat.png, santa-sleigh-cc0.png — tidak dihapus karena guard 182 aset, menunggu perintah eksplisit. Kode Mercusuar gabungan masih ada di dex tapi tidak terjangkau (SCENE_LOCK=1); penghapusan total perlu perintah eksplisit.

## v4.2.9 (251) — balon interaktif 15.00-16.00 hanyut angin/gust + impuls sentuh
Wahyu: balon udara masih tenang, tidak interaktif, keluar jam 15.00-16.00. Akar: posisi horizontal balon cuma mengikuti progres jam 15.00-18.00 sehingga geraknya sangat pelan, bob/sway kecil, sentuh dekat balon hanya menaikkan api burner. Perbaikan basis v4.2.8: jadwal balon 15.00-16.00 (balloonPass429, progres hanya fade), posisi hanyut diintegrasikan per frame dari arah+kecepatan angin dan gust asli/simulasi (balloonDrift429, tenang tetap hanyut pelan terlihat, badai jauh lebih cepat, arah utara/selatan tidak membeku), kecepatan di-slew tau ~2,2 dtk + noise gust halus + dt ter-clamp 50 ms (smooth, tanpa jedag-judder), terombang naik-turun mengikuti gust (balloonBobAmp429) + ayunan keranjang membesar saat angin kencang, ketuk dekat balon memberi impuls sekali per ketukan: terangkat pegas halus, terdorong menyamping menjauhi sentuhan, burner menyala meluruh (balloonTouch429). Guard: aset split Korea 182, saveLayer 0, fxOrphan413 OFF, hemat baterai 30 fps rata + smooth tetap. APK uji Korea saja, tanpa rilis/commit/push, belum terbukti di HP Wahyu.

## v4.2.8 (250) — KR.png vegetasi bawah gunung, basis v4.2.5
Wahyu: kembali ke v4.2.5, v4.2.6 dianggap tidak ada (adegan cerah/mendung per musim termasuk tonggeret/manusia salju dihapus). KR.png diganti: gunung Bukhansan saja, dari bawah gunung ke bawah efek vegetasi pinus/canopy sewarna vegetasi gunung, gubuk reyot diperhalus dengan lampu temaram, apartemen baked-in dan lampu jendelanya hilang sehingga tidak bertumpuk dengan apartemen vektor dan tidak nyangkut di vegetasi semua musim. KR.png 1440x3200 RGBA SHA256 f161aa577959b60e397f0e7d5ba10d0e5bfe3ce8ba7747fa7df96f09df422314. Guard: aset split Korea 182, saveLayer 0, fxOrphan413 OFF, hemat baterai 30 fps rata + smooth tetap. APK uji Korea saja, tanpa rilis/commit/push, belum terbukti di HP Wahyu.

## v4.2.5 (247) — adegan lucu badai: magpie kejar daun, payung nyangkut Namsan, lampion mendarat balkon
Wahyu memilih semua tiga adegan lucu pas badai. Magpie keluar dari cabang mengejar daun badai searah angin asli, berputar sekali mengelilingi daun, lalu balik hinggap persis di cabang kayak tidak terjadi apa-apa (satu model sprite yang sama, siklus 18 dtk). Payung terbalik terbang masuk lalu nyangkut bergetar gust di sisi pod Namsan Tower, kemudian lepas terbawa angin (siklus 22 dtk). Lampion copot melayang turun mendarat menyala di balkon apartemen, bergoyang kecil, lalu terangkat gust lagi (siklus 24 dtk). Pose deterministik LiveLogic magpieChase425/umbrellaNamsan425/lanternBalcony425 easing smooth01 semua segmen (smooth, tanpa jedag-judder), gerbang funnyGate425 mengikuti kekuatan badai asli/simulasi, palet sama dengan benda berterbangan v4.2.4 (menyatu, bukan tempelan). Guard: aset split Korea 182, saveLayer 0, fxOrphan413 OFF, hemat baterai 30 fps rata tetap. APK uji Korea saja, tanpa rilis/commit/push, belum terbukti di HP Wahyu.

## v4.2.4 (246) — balon lebih bagus + adegan badai berterbangan lebih sering
Balon Cappadocia tunggal 15.00-18.00 diperdetail: jahitan panel gore, pita ekuator, mahkota, highlight sore/bayangan dingin, anyaman keranjang, dua penumpang siluet, tali burner, kemiringan mengikuti angin asli. Adegan badai berterbangan ditambah payung terbalik terbang + kain/bendera copot mengepak (30 benda 6 jenis). Badai lebih sering keluar: ambang mendung hitam diturunkan dan angin/gust kencang asli saja (23 mulai, 44 penuh) sudah memunculkan adegan berterbangan bertahap, kode badai/hujan deras memperkuat; angin biasa tetap bersih. Menyatu palet lanskap, interaktif data asli, hemat baterai 30 fps rata + smooth tetap, aset split Korea 182, saveLayer 0, fxOrphan413 OFF. APK uji Korea saja, tanpa rilis/commit/push, belum terbukti di HP Wahyu.

## v4.2.3 (245) — hemat baterai vivo + kincir badai smooth kencang
Wallpaper tidak promosi 60 fps lagi: presentasi selalu 30 fps rata + vote panel 30 (power-save eksplisit tetap tanpa vote, OS memegang); TTL jaringan power-save cuaca 10->30 mnt, pesawat/ISS 5->15 mnt. Kincir mendung hitam/salju lebat naik ~73 rpm (salju lebat angin rendah ~49 rpm) dengan slew rpm halus anti jedag-judug. Aset split Korea 182, saveLayer 0, fxOrphan413 OFF. APK uji Korea saja, tanpa rilis/commit/push, belum terbukti di HP Wahyu.

## v4.2.2 (244) — kincir + daun badai dipercepat mengikuti angin/gust

Screenshot Wahyu mendung hitam badai: kincir angin dan daun masih pelan, tidak muter banget. Akar: kurva kincir lama mentok 18 rpm, gust simulasi chip cuaca tidak dipakai kincir, siklus daun/benda berterbangan tetap 7-12,5 dtk, rotasinya hanya ~4 derajat/detik, flutter daun maks ~0,83 Hz. Perbaikan: `stormWindKmh422/stormWind01422` dari angin+gust asli/simulasi, kincir badai 48 km/jam+gust ~70 mencapai ~51 rpm (cut-in tetap pelan, cap 56), fase daun dan benda badai terintegrasi per frame (siklus lintas ~2-4 dtk, putaran sampai ~720 derajat/detik, flutter komponen cepat ~1,9 Hz + amplitudo membesar), streak/atap mengepak mengikuti gust. Guard: split Korea 182 aset persis, saveLayer 0, fxOrphan413 OFF, voting saver mati. Belum terbukti di HP Wahyu.

## v4.2.1 (243) — mendung+salju dibedakan ringan/sedang/lebat + scene salju subuh/pagi/siang/sore/malam/tengah malam

Permintaan Wahyu: mode salju dibedakan hujan salju ringan, sedang hingga moderat (lebat sekalian), dan scene ketika mendung salju dibedakan pagi/siang/sore/malam/tengah malam/subuh. Koreksi Wahyu: waktu umum sudah dibedakan, fokus mendung salju saja jangan ubah scene waktu umum. Jadi bobot `LiveLogic.salju421` (kode WMO 71/77 ringan, 73 sedang, 75 lebat, 85 ringan-sedang, 86 sedang-lebat + dek awan rendah + angin/gust + suhu asli) dan `sceneMendungSalju421` (jam + terbit/terbenam asli) hanya berpengaruh saat kode salju aktif: tint langit/awan salju per scene (subuh indigo-rose, pagi emas pucat, siang putih-kelabu terang, sore amber-slate, malam biru dalam, tengah malam indigo tergelap) di-lerp dari palet frame ini menyatu lanskap, kerapatan/ukuran/alpha serpihan + whiteout mengikuti ringan<sedang<lebat, label HUD "Mendung salju ringan/sedang/lebat · subuh/pagi/siang/sore/malam/tengah malam", chip simulasi Salju ringan/sedang/lebat. Guard: split Korea 182 aset, saveLayer 0, fxOrphan413 OFF, voting saver mati. Belum terbukti di HP Wahyu.

## v4.2.0 (242) — mendung dibedakan + mendung hitam badai berterbangan
- Permintaan Wahyu: bedakan mendung tanpa hujan, mendung banget, mendung ada matahari dari data cuaca asli; ditambah mendung hitam banget kayak langit mau ambruk + badai angin aset berterbangan termasuk atap apartemen dan lampion; semua menyatu cahaya lanskap vektor gunung, awas kayak tempelan.
- LiveLogic.mendung420: bobot kontinu 4 keadaan dari kode WMO + cloud_cover total/rendah ter-smoothing + UV (bukti matahari menembus) + elevasi matahari + angin/gust asli. Label HUD: Mendung tanpa hujan / Mendung banget / Mendung ada matahari / Mendung hitam badai. Chip simulasi baru: Mendung+matahari (2:58), Mendung kering (3:78), Mendung banget (3:92), Mendung hitam badai (95:98).
- Visual menyatu: warna langit + awan genus di-lerp dari palet frame ini (tanpa hujan kelabu rata difus + matahari tertutup pendaran samar; banget slate gelap pekat + lampu menyala awal; ada matahari biru hidup horizon hangat tepi awan keemasan cakram menembus celah; hitam nyaris hitam + dek awan menurun ragged kayak langit mau ambruk). Dim mendung mengikuti keadaan, satu pass gradient tetap.
- Badai hitam: daun/kertas, genteng, lembaran atap apartemen, lampion copot menyala berterbangan mengikuti angin/gust asli (streak gerak, kedalaman alpha/skala, tumble save/rotate/restore berpasangan) + lembaran atap terangkat mengepak di garis atap blok apartemen. Palet siluet dari apartemen/lampion/lanskap frame ini, feather/alpha berlapis, tanpa tepi keras.
- Guard: saveLayer=0, save/restore berpasangan, fxOrphan413 OFF, 182 aset inti dipertahankan, voting saver tetap mati. APK uji Korea ZIP saja, tanpa rilis/commit/push.

## v4.1.9 (241) — judder scroll app drawer saver dihaluskan lagi
- Uji HP v4.1.8: masih sedikit judder scroll app drawer saat battery saver (bukan flicker: diam aman). Akar tersisa: onOffsetsChanged hanya memantau offset X (scroll drawer vertikal mengubah Y/piksel, jendela scroll tidak aktif), paceFloor418 50 ms bukan pembagi vsync panel saver 30 Hz (pola 33/66 ms), grain 3 pass full-screen berebut GPU di belakang drawer.
- Perbaikan: offsetChanged419 pantau x/y/piksel, jendela scroll 450 ms anti putus fling (scrollActive419), paceFloor419 kelipatan vsync persis >=50 ms saat scroll+saver/SW+draw EMA>14 ms (30 Hz=66,6 ms rata, 60 Hz=50 ms rata), grain dilewati selama scroll+saver (scrollLight419, kembali utuh saat berhenti), log LGA416 tambah paceMs. Voting refresh-rate tetap mati total saat power-save.
- Guard: saveLayer=0, save/restore berpasangan, fxOrphan413 OFF, 182 aset inti dipertahankan. APK uji Korea ZIP saja, tanpa rilis/commit/push.

## v4.1.8 (240) — micro-stutter saver saat scroll app drawer dihaluskan
- Uji HP v4.1.7: flicker berkurang, diam aman; flicker khusus vivo battery saver saat scroll app drawer memilih ikon, gerak kurang mulus micro-stutter saver scroll menu. Wallpaper visible parsial di belakang drawer berebut GPU/CPU dengan animasi scroll launcher.
- Perbaikan: slew saver/sekunder ease-out proporsional lebih kecil (saverSmooth418 cap naik 0,006/turun 0,002, saverSecondaryAlpha418 cap 0,005/0,004 per 33 ms); onOffsetsChanged hanya mencatat waktu+offset scroll (nol draw/beban); selama scroll aktif (<300 ms) beban berkala ditunda (decode bucket, fx reload, prefs cache, refresh cuaca, schedule/refresh visibilitas parsial); pacing scroll+saver/SW+draw berat turun sementara 20 fps rata (paceFloor418) daripada 30 tidak rata; log LGA416 tambah frameMsMin/frameMsMax/jankCount/frames/scroll/offsetX. Voting refresh-rate tetap mati total saat power-save (v4.1.7 dipertahankan).
- Guard: saveLayer=0, save/restore berpasangan, fxOrphan413 OFF, 182 aset inti dipertahankan. APK uji Korea ZIP saja, tanpa rilis/commit/push.

## v4.1.7 (239) — flicker saver masih di vivo: voting refresh-rate dimatikan saat power-save
- Uji HP v4.1.6: flicker masih saat hemat baterai. Audit luminance di luar pass utama: tidak ada brightness/window flag/setFixedSize di jalur wallpaper; satu-satunya sentuhan surface adalah setFormat RGBA_8888 sekali per engine di onCreate dan setFrameRate. Temuan: startLoop mereset vote terpasang sehingga setFrameRate dikirim ulang tiap visibilitas/unlock pada surface yang sama, dan vote 30 FIXED_SOURCE tetap bernegosiasi dengan OriginOS tiap surface baru.
- Perbaikan persis perintah Wahyu: power-save eksplisit = TANPA vote (voteFps417=0); vote lama dibersihkan sekali setFrameRate(0) hanya bila terpasang di surface ini, surface baru tidak dipanggil sama sekali, OS memegang 30 FPS penuh. Vote terpasang hanya direset saat surface berganti. Lantai pacing 30 fps saat power-save/latch software canvas (paceFloor417) + deadline snap anti antrean (advanceFrameDeadline417, frame terlewat dibuang bukan dikejar). Retry hardware canvas dilarang selama power-save (hwRetryAllowed417, mode canvas beku, tidak ada langkah luminance SW->HW di tengah saver). Log LGA416 diperluas khusus .test: ts, powerSave, vote/voted, fallback reason, surfaceGen, frameDeltaMs; transisi memaksa log seketika.
- Guard: saveLayer=0, save/restore berpasangan, fxOrphan413 OFF, 182 aset inti dipertahankan, 30 FPS saver. APK uji Korea ZIP saja, tanpa rilis/commit/push.

## v4.1.6 (238) — flicker saver masih muncul di vivo: vote latch + slew alpha
- Uji HP v4.1.5: flicker masih saat hemat baterai. Akar tersisa: startLoop/surface baru mereset timer+vote (saver aktif divote 60 lagi lalu melangkah 30 sesudah 5 dtk tiap unlock/visibilitas), durasi crossfade berubah mengikuti saver (progres mundur), alpha sekunder curam 0,30..0,45, dt saver cap 2 dtk, latch fallback canvas direset tiap surface, state Paint dim bisa dikalikan sisa pass lain.
- Perbaikan: power-save eksplisit langsung vote 30 + desiredVote bertahan antar-surface/loop/unlock + vote seketika dari broadcast; saverSmooth416 slew naik 0,010/turun 0,003 per frame dt clamp 50 ms; alpha sekunder slew 0,008/0,006; durasi crossfade dibekukan saat bucket berganti; gagal hardware canvas pertama langsung latch software+backoff bertahan antar-surface; reset state Paint sebelum cloudyDim/fog/grain/wet/dimManual/scrim + cache shader cloudy/fog; log diagnostik LGA416 khusus package .test (saverState/targetFps/vote/canvasMode/deltaAlpha).
- Guard: saveLayer=0, save/restore berpasangan, fxOrphan413 OFF, 182 aset inti dipertahankan, 30 FPS saver. APK uji Korea ZIP saja, tanpa rilis/commit/push.

## v4.1.5 (237) — patch pembersihan & optimasi terbatas (izin Wahyu)
- Split Korea: 8 ambiences/element-*.webp dibuang dari split (-4.939.734 byte), drawable/mipmap launcher Mercusuar dibuang dari split, string wallpaper_desc split Korea tanpa Mercusuar. sprites/branch.png DIPERTAHANKAN: masih dirujuk dinamis names[] drawKoreaBranch.
- Helper mati Mugunghwa/portal LiveLogic dibuang (trainPass498/trainDir498/TRACK499/trackY499/trackSlope499/TUNNEL_*/tunnelVisible401/portalMouthAlpha412) + tes terkait disesuaikan.
- Optimasi: 2 saveLayer drawHoliday diganti alpha per-motif (holDim415, saveLayer=0), cache shader wet/haze + Path/RectF daun, cache prefs lat/lon/dim/flight per detik, prefetch bucket sky-moon+dekad berikut, decode sinkron mati decodeAsset dibuang (decode hanya async/prewarm), scrim HUD+dim manual satu pass gradient.
- Ditahan utuh: kode Mercusuar repo, plate437/445, skyMoon, grain, KR/KR-lamps, Namsan, apartemen, Bukhansan, cabang+magpie, balon, kincir, widget. 30 FPS saver, save/restore berpasangan. APK uji Korea ZIP saja, tanpa rilis/commit/push.

## v4.1.4 (236) — flicker khusus battery saver
- Wahyu: flicker adanya di hemat baterai. Vote LTPO turun 30 hanya saver keras berkelanjutan >=5 dtk, naik 60 hanya bebas >=15 dtk (dulu vote tetap 60 padahal presentasi 30 fps saver, panel berburu 60<->30 Hz). Alpha saver asimetris (naik tau 1,2 dtk, turun tau 8 dtk + deadband 0,02). Crossfade bucket kompensasi energi + durasi 1,4->3,0 dtk mengikuti saver. Snap EMA vsync ke refresh standar. Backoff retry hardware canvas 30->480 dtk. Broadcast ACTION_POWER_SAVE_MODE_CHANGED, polling power-save 30 dtk. Layer inti tidak diubah. APK uji Korea ZIP saja, tanpa rilis/commit/push.

## v4.1.3 (235)
- Audit keras Korea: Mugunghwa/portal/windsock atap dibuang atas perintah Wahyu; 7 toggle yatim Korea disembunyikan+dipaksa OFF; registry FX di-cache, reload prefs via listener, async bitmap cache-hit tanpa boxing, shader scrim HUD di-cache.

## v4.1.2 (234) — lima perbaikan ridge/portal/HUD/bulan
- Wahyu screenshot v4.1.1: stroke ridge gunung siang diturunkan feather+haze atmosfer; portal terowongan disamakan warna/luminance/feather lereng/fog, Z-order/clipping rel dirapikan; scrim HUD bawah lokal diperkuat halus; fase bulan tidak ditampilkan siang di luar simulasi/pratinjau; aturan keras 30 FPS saver, save/restore, reset state, tanpa saveLayer baru, split Korea, saklar diagnostik/FPS tetap. 0 layer utama terhapus. APK uji Korea ZIP saja, tanpa rilis/commit/push.

## v4.1.1 (233) — portal terowongan kereta menyatu lereng
- Wahyu (video): dua kapsul gelap portal terowongan nabrak/tumpang tindih tidak blend. Portal diganti gundukan lereng rendah ber-feather sewarna slope/fog + mulut lengkung rendah; kereta/rel ter-clip tepat di bibir mulut (koridor 0,030–0,790, tidak memotong Namsan/apartemen/kincir), bibir rim/wisp di depan kereta. Balon+magpie dipertahankan. APK uji Korea ZIP saja, tanpa rilis/commit/push.

## v4.1.0 (232) — kereta/balon/windsock disesuaikan vektor gunung
- Wahyu: disesuaikan sama vektor gunung. Kereta Mugunghwa, balon Cappadocia tunggal, dan windsock atap diturunkan ke palet/gaya/siluet/cahaya/skala vektor gunung v4.0.94: slate-biru, teal pinus, hijau gelap, krem lampu hangat, terracotta/rust redup, rim slate, strata kontur tipis. Gunung/apartemen/kincir tidak diubah. APK uji Korea ZIP saja, tanpa rilis/commit/push.

## v4.0.99 (231) — Mugunghwa meliuk mengikuti alur gunung
- Wahyu: kereta kurang bagus, jangan lurus. Rel Mugunghwa sekarang melengkung naik-turun mengikuti kontur kaki gunung (spline trackY499), tanggul/bantalan/viaduk mengikuti kurva, tiap gerbong diputar mengikuti tangen rel, sambungan antar gerbong mengikuti kurva, portal terowongan di ujung kurva. Balon jadi SATU saja siluet Cappadocia interaktif sentuh burner (Wahyu). Windsock atap dibenerin menyatu atap apartemen (dudukan parapet, bayangan matahari, kerucut organik, warna cahaya waktu). Gunung/kincir tetap, tidak diubah lain. APK uji Korea ZIP saja, tanpa rilis/commit/push.

## v4.0.98 (230) — balon Cappadocia 15.00-18.00 + Mugunghwa 10 gerbong 1 jam sekali
- Wahyu: balon udara kayak Cappadocia lewat interval siang jam 15.00-18.00 (armada warna-warni hanyut mengikuti angin asli, bergoyang, cahaya menghangat sore, burner berkedip, hujan meredam), kereta Mugunghwa 10 gerbong interval 1 jam sekali (6 menit pertama tiap jam, arah bergantian) melintas di rel kaki gunung menembus terowongan kiri-kanan di belakang apartemen, jendela menyala senja/malam, lampu kepala.
- Gunung v4.0.94/kincir tiga/apartemen tetap, tidak diubah lain. APK uji Korea ZIP saja, tanpa rilis/commit/push.

## v4.0.97 (229) — tiga kincir kecil berjejeran di kejauhan kaki gunung
- Wahyu: kincir v4.0.96 ketutupan apartemen dan kegedean. Sekarang tiga kincir kecil berjejeran di kejauhan kaki/lereng landai gunung kiri (titik screenshot), hub+baling di atas garis atap apartemen, tidak ketutupan apartemen, berputar mengikuti angin asli, fase beda, beacon malam, sentuh denyut.
- Gunung v4.0.94 + siluet + kontras matahari melintas tetap, tidak diubah lain. APK uji Korea ZIP saja, tanpa rilis/commit/push.

## v4.0.96 (228) — gunung/background kembali v4.0.94, kincir di kaki gunung, siluet + kontras matahari
- Wahyu: gunung v4.0.95 jelek, kembalikan ke v4.0.94 (KR.png/KR-lamps.png persis aset v4.0.94). Kincir angin dipindah ke kaki gunung kiri lereng landai, digambar di belakang apartemen vektor (pangkal tertutup blok apartemen, hub di atas garis atap), bukan di depan apartemen, bukan puncak.
- Siluet gunung ditegaskan lagi (rim gelap dingin tipis di band gunung). Warna ketika matahari melintas dipertegas beda: sisi kena matahari terang hangat (kuning-emas, oranye saat rendah), sisi bayangan gelap dingin biru, keduanya berubah mengikuti posisi matahari (strip siluet 24, alpha lit/shadow naik); bulan tetap perak dengan bayangan lebih lembut.
- Ambience tinggal Hidup Otomatis dan varian kedua terhapus tetap. Layer lain/aturan keras utuh. APK uji Korea ZIP saja, tanpa rilis/commit/push.

## v4.0.95 (227) — background perdetail + menu dibersihkan
- Wahyu: background apartemen Seoul + Bukhansan kurang detail. KR.png 1440x3200/KR-lamps.png 2160x4800 diperdetail: fasad balkon/railing/AC/tirai/panel, atap tangki/antena/surya, jalan marka/zebra/mobil/trotoar, pohon kanopi berlapis/semak/batu/jalur taman/bangku, Bukhansan retakan slab granit/batu benteng/lumut, pinus lebih rapat, grain Sailfish. Windsock atap + cerobong asap interaktif tetap. Kincir angin ala Jeju/Pyeongchang di lereng landai kiri gunung (bukan puncak), baling-baling berputar mengikuti kecepatan+gust angin asli, beacon malam, sentuh denyut putaran.
- Menu Ambience: Water/Earth/Air/Fire/Water Senja/Earth Pagi/Air Senja/Fire Malam dihapus, sisakan Hidup Otomatis; pilihan lama dipaksa auto.
- Varian kedua KR2/KR2-lamps + pemilih Varian 2 dihapus.
- Layer lain/aturan keras utuh. APK uji Korea ZIP saja, tanpa rilis/commit/push.

## v4.0.94 (226) — background apartemen Seoul + Bukhansan lebih bagus
- Wahyu: background apartemen Seoul depan, Bukhansan bergelombang belakang dibuat lebih bagus dari screenshot, Namsan kanan (vektor renderer). KR.png 1440x3200 transparan siluet granit strata mengalir/lereng pinus/benteng/apartemen Seoul; KR-lamps.png 2160x4800 pixel-aligned jendela/benteng/jalur/jalan. Interaktif cahaya azimuth matahari/bulan warna bangunan/pohon/musim, cuaca meredupkan, sentuh denyut, lampu senja. Layer lain/aturan keras utuh. APK uji Korea ZIP saja.

## v4.0.93 (225)
- Gunung Bukhansan granit interaktif cahaya azimuth/musim pohon/cuaca/sentuh.

## v4.0.93 (223) — KR/KR-lamps vektor Wahyu + varian KR2/KR2-lamps di assets/landscapes

## v4.0.89 (221) — flicker scroll menu depan vivo
- Wahyu: aplikasi di vivo flicker pas scroll menu depan (bukan pratinjau). Perbaikan hanya UI menu: latar kartu/tombol opak tanpa elevasi, satu latar kolom opak, gate callback panel (updateInfo) selama scroll di-flush scrollIdle, scrollIdle dikoalesi satu runnable pending, scrollbar fading mati. Scene/pratinjau tidak diubah. APK uji Korea dalam ZIP, tanpa rilis/commit/push.

## v4.0.88 (220) — skyline dicabut, gunung asli + kabut kaki
- Wahyu: gak cocok pake skyline. Pilihan: gunung asli v4.0.86 kembali, pemanggilan Seoul skyline/lampu interaktif dihapus, tambah kabut tipis di kaki gunung mengikuti cuaca (cerah sangat tipis, berawan sedang, kabut/hujan tebal) menutup sisa kotakan alami. Panel/aturan keras utuh. APK uji Korea saja, tanpa rilis/commit/push.

## v4.0.87 (219) — Seoul skyline ganti jalur Cache gunung
- Arahan Wahyu: desain Cache gunung diganti perkotaan gedung tinggi Seoul mid/high-rise bertingkat, celah Namsan, lampu jendela interaktif bertahap waktu/cuaca/sentuh/angin, feather dasar tanpa blok solid, panel/split/guard utuh. APK uji Korea saja, tanpa rilis/commit/push.

## v4.0.86 (218) — sisa pita bawah gunung dibersihkan
- Desain gunung asli 443 utuh, tidak didesain ulang/dihapus. Kaki cache diteruskan ke 0,80 (di bawah dasar apartemen 0,762), feather dasar 0,68-0,80: tidak ada garis horizontal di MTN_BASE 0,718, jendela tidak melayang, apartemen/foreground menutup dasar.
- Tanpa rilis/commit/push; APK uji Korea saja.

## v4.0.84 (216) — gunung ASLI dikembalikan, sisa kotak cache dibersihkan
- Wahyu: jangan desain ulang gunung. Desain gunung asli pra-v4.0.81 (443: 3 lapis M0/M1/M2, faset lit/shadow, palet 4 musim mountainColor443, salju, bukit Namsan, cahaya faset azimut, haze puncak) dikembalikan persis; desain slate v4.0.81/v4.0.83 dibuang.
- Hanya sisa kotak cache dibersihkan: feather DST_OUT smoothstep tepi atas cache 0,485-0,515, dasar konten 0,635-0,718 (nol tepat di MTN_BASE), tepi kiri/kanan 0,012w (LiveLogic.mountainCacheFeather484).
- Saklar Cache gunung + Mode Pengembang tetap. Tanpa rilis/commit/push; APK uji Korea saja.

## v4.0.83 (215) — gunung bersih dikembalikan
Wahyu sedih gunung dihapus total: cache gunung + gunung vektor Korea dikembalikan bersih menyatu gaya sekarang, palet slate gelap, feather semua tepi (atas blur tipis, dasar/kiri/kanan mask DST_OUT), tanpa sisa kotak dan tanpa biru terang lama. Saklar mountainCache kembali, Mode Pengembang tetap tampil di bawah pratinjau. APK uji Korea saja, tanpa rilis/commit/push.

# Living Geographic Ambience v4.0.82 — gunung vektor dihapus total (APK uji Korea)

## v4.0.82 (214) — cache gunung + gunung vektor Korea DIHAPUS TOTAL
Temuan Wahyu "Masih ada. Kenapa kamu gak hapus?": gunung biru + tepi bawah cache masih ada. Cache gunung dan gunung vektor Korea dihapus total dari renderer (drawKoreaMountains443/buildMountainLayers443/drawKoreaMountainLight443, konstanta MTN_*, helper LiveLogic gunung, saklar mountainCache), bukan desain ulang. Lanskap gunung dari plate detail437/445 + KR baru saja. Kabut gunung (efek cuaca) tetap. Mode Pengembang tetap, guard utuh. APK uji Korea saja, tanpa rilis/commit/push.

# Living Geographic Ambience v4.0.81 — gunung desain ulang (APK uji Korea)

## v4.0.81 (213) — gunung vektor/cache desain ulang
Temuan Wahyu: hanya Cache gunung+gunung vektor ON, gunung biru gaya lama, atas/bawah sisa tidak bersih. Palet dingin slate-teal gelap selaras plate malam, faset/salju dilembutkan blur+alpha, fade bawah lebar 0,635-0,718 smoothstep, feather atas 0,485-0,515 dan tepi kiri+kanan 0,02w, tanpa sisa kotak. Mask/crop plate + magpie utuh, Mode Pengembang tetap, guard utuh. APK uji Korea saja, tanpa rilis/commit/push.

# Living Geographic Ambience v4.0.80 — KR.png gaya sekarang (APK uji Korea)

## v4.0.80 (212) — KR.png gaya sekarang
Temuan Wahyu "Hayo kok masih ada": hanya Lanskap dasar KR.png + Cahaya bulan ON, gunung biru gaya lama masih kelihatan. Isi KR.png di sumber assets/landscapes/ diganti total: komposit plate detail445 korea-hour22 + detail437 korea-winter (mid+fg) gaya sekarang, alpha 62% agar tidak dobel gelap, langit transparan bersih (alpha 0 v<0,58, feather 0,58-0,66), tanpa gunung biru lama; gunung/apartemen/Namsan tetap vektor sekarang. KR-lamps dibuat ulang dari piksel hangat komposit yang sama, glow lembut. Mode Pengembang tetap, guard utuh. APK uji Korea saja, tanpa rilis/commit/push.

## v4.0.79 (211) — Mode Pengembang/Analisis
- Semua saklar + tombol fungsi dipertahankan, dimasukkan satu tombol induk Mode Pengembang/Analisis dekat pratinjau, default OFF, prefs dev479_mode tersimpan.
- OFF: kartu Diagnostik efek + Simulasi FPS/cek FPS disembunyikan (GONE). ON: ditampilkan.
- Guard 30 FPS saver, save/restore, reset state, tanpa saveLayer baru, mask/crop/magpie utuh, split bersih.

# Living Geographic Ambience v4.0.78 — polish minimal + verifikasi akhir (APK uji Korea)

## v4.0.78 (210) — polish minimal
- Feather tepi kiri cache gunung (garis vertikal tipis kiri atas dibersihkan).
- Tint biru-keunguan puncak gunung malam dinetralkan biru-abu alpha maks 16.
- Scrim bawah dock/ikon lebih landai 0,88h alpha 64-84.
- Guard 30 FPS saver, save/restore, reset state, tanpa saveLayer baru, mask/crop/magpie utuh, split bersih.

# Living Geographic Ambience v4.0.73 — saklar dekat pratinjau (APK uji Korea)

## v4.0.77 (209) — fokus KR sumber, langit, Bima Sakti
- KR.png/KR-lamps.png diganti di sumber assets/landscapes: langit transparan bersih, tepi feather, deband ringan.
- Flavor Korea: Scene/Sorot Mercusuar OFF default.
- Feather horizon plate diperlebar 0,50-0,66; fondasi langit dither stochastic reset paint.
- Bima Sakti redam/mati otomatis siang/awan tebal/kabut/hujan.

Kartu Diagnostik efek (80 saklar + saklar per bagian +
background RGB) dan kartu Simulasi FPS/diagnostik scroll
dipindah tepat di bawah pratinjau scene (layar pengujian)
supaya tidak scroll bolak-balik. Semua fungsi, guard
30 FPS saver, save/restore, tanpa saveLayer baru,
RGBA_8888, split Korea/Mercusuar dipertahankan.
versionCode 205, versionName 4.0.73. APK uji Korea saja.

# Living Geographic Ambience v4.0.72 — background RGB+putih + saklar per bagian (APK uji Korea)

80 saklar + FPS/diagnostik scroll v4.0.71 dipertahankan.
Tambahan: pilihan background warna Semula/Merah/Hijau/
Biru/Putih/Hitam untuk latar kosong diagnostik, dan
saklar per bagian (6 kelompok) ON/OFF sekaligus, saklar
individu tetap ada. Guard 30 FPS saver, save/restore,
tanpa saveLayer baru, RGBA_8888, split Korea/Mercusuar.
versionCode 204, versionName 4.0.72. APK uji Korea saja.

# Living Geographic Ambience v4.0.71 — saklar FPS + diagnostik scroll (APK uji Korea)

80 saklar v4.0.70 dipertahankan (blank=1 warna).
Tambahan uji non-rilis: Simulasi FPS Auto|30|60|120
(Auto/power-save=30 stabil), badge target vs aktual +
power-save/LTPO, saklar Pause Simulasi Saat Scroll,
Lock Luminansi/Anti-Dim, Pin Bitmap Saat Decode/Scroll,
Log 1-Baris Pemicu. Guard 30 FPS saver, save/restore,
tanpa saveLayer baru, RGBA_8888, split Korea/Mercusuar.
versionCode 203, versionName 4.0.71. APK uji Korea saja.

# Living Geographic Ambience v4.0.70 — panel ON/OFF semua fitur/aset (APK uji Korea)

Panel diagnostik ON/OFF dikembalikan (keputusan Wahyu,
pita berawan v4.0.69 masih ada) dan diperluas jadi
80 saklar semua fitur/aset: fondasi/langit, matahari/
bulan/bintang, awan/cuaca, lanskap/aset (KR.png,
plate detail437/445, cache gunung, apartemen, Namsan,
Mercusuar), objek/foreground (pesawat, cabang, magpie,
hari besar), lampu dan akhir. Semua OFF = wallpaper
kosong polos satu warna (fill saja). Default semua ON,
prefs fx470_<key>, registry LiveLogic.FX470 satu sumber
untuk panel + gerbang renderer. Aset/mask/magpie tidak
diubah, RGBA_8888, 30 FPS saver, tanpa saveLayer baru.
versionCode 202, versionName 4.0.70. APK uji Korea .test
saja, bukan rilis; Mercusuar tidak disentuh.

# Living Geographic Ambience v4.0.69 — blend cerah/berawan (APK uji Korea)

Video Wahyu: garis horizontal hanya cuaca CERAH
dan BERAWAN; mendung/embun/gerimis/hujan/salju/
kabut tidak ada. Penyebab jalur cerah: gradien
langit gelap landai + zenith depth/haze/baris
genus paling kuat saat cf rendah.
v4.0.69: gradien langit cerah/berawan bitmap
ter-cache dither Bayer +-1 (1 drawBitmap/frame),
zenith peak cerah 34->18, haze horizon cerah
x0,55, antisolar dilembutkan, baris genus cerah
x0,57/berawan x0,75 (mendung ~x0,96 tetap).
Panel diagnostik ON/OFF DIHAPUS, prefs fx466
dibersihkan. Awan/garis rasi ada, cahaya bulan
cerah menyatu, pesawat mulus, RGBA_8888 tetap.
versionCode 201, versionName 4.0.69. APK uji
Korea .test saja.

---

# Living Geographic Ambience v4.0.68 — permukaan RGBA_8888 (APK uji Korea)

Akar pita: permukaan wallpaper default RGB565
mengkuantisasi gradien langit jadi blok +1 level
periode +-112px, terbukti screenshot semua OFF
Wahyu (warna datar 0xFF0A1626 + blok 92px).
v4.0.68: getSurfaceHolder().setFormat(
PixelFormat.RGBA_8888) di SailfishWallpaperService
saat engine dibuat; jendela pratinjau MainActivity
RGBA_8888 juga (PreviewView adalah View, bukan
SurfaceView). setDither(true) gradien dipertahankan.
Panel diagnostik TETAP ada untuk verifikasi.
Awan/garis rasi default seperti semula, pesawat
mulus, guard utuh. versionCode 200, versionName
4.0.68. APK uji Korea .test saja.

---

# Living Geographic Ambience v4.0.67 — biang pita zenith/haze/gunung (APK uji Korea)

Panel diagnostik Wahyu (semua OFF) menemukan biangnya:
zenith depth 33 stop alpha maks ~56 tidak ter-toggle
di atas fill polos (kuantisasi blok = pita), haze
horizon tanpa toggle, tepi atas cache gunung
MTN_TOP443=0,485 step horizontal.
v4.0.67: zenith 129 stop kontinu alpha maks 56->34
toggle "Kedalaman zenith"; haze horizon toggle
sendiri + feather lebih lebar/landai; feather tepi
atas cache gunung alpha nol y0,485-0,50h smoothstep.
Panel diagnostik TETAP ada (45 toggle) supaya Wahyu
verifikasi semua OFF benar-benar polos. Awan/garis
rasi default seperti semula, pesawat mulus, tanpa
dither per-frame, guard utuh. Aset tidak diubah.
versionCode 199, versionName 4.0.67. APK uji Korea
.test saja.

---

# Living Geographic Ambience v4.0.66 — cahaya bulan cerah jernih berwarna (APK uji Korea)

Keputusan Wahyu: cahaya bulan v4.0.64 malah kusam.
v4.0.66: warna cahaya bulan diperbaiki lebih cerah,
jernih, berwarna — krem hidup -> perak cerah -> biru
hidup (ujung lama biru-abu desaturasi 8FA8D8/546E9E
diganti 9FC2FF/4F7FE0), tint bulan dijenuhkan
(siang CFE9FF, senja FFC98A, blue hour FFE0A3, malam
FFEFC4). Peak alpha langit 48->64, inti 30->40,
horizon 34->44, glow 52->64; gradien tetap 129 stop
kontinu, step maks 0,94 level (<1), langit mengikuti
warna bulan saat berjalan. Siang tetap halus cerah.
Awan semua seperti semula, garis rasi ADA, tanpa
dither per-frame, pesawat mulus. Aset tidak diubah.
Guard utuh. versionCode 198, versionName 4.0.66.
APK uji Korea .test saja.

---

# Living Geographic Ambience v4.0.64 — cahaya bulan lebih terang ngeblend, siang diperhalus (APK uji Korea)

Keputusan Wahyu: pita cahaya bulan tetap tidak hilang
di v4.0.63. "Cahaya bulan lebih diterangkan dan dibuat
ngeblend sama langit. Jadi ketika bulan berjalan
langitnya mengikuti bulan warnanya. Perhalus itu dan
siangnya juga perhalus."
v4.0.64: gradien cahaya bulan + matahari jadi 129 stop
kontinu (profil smootherstep terbalik LiveLogic
gradFalloff464), warna perjalanan kontinu mengikuti
tint bulan/matahari. Bulan: peak langit 30->48 (lebih
terang), inti 18->30, horizon 22->34, glow 40->52,
radius langit 1,18w->1,45w; step alpha antar-stop
maksimum 7 (8 stop lama) -> 0,70 level. Siang: wash/
main/core matahari 129 stop, radius diperlebar, step
wash maks 1,26 level. Awan semua seperti semula,
garis rasi ADA, tanpa dither per-frame, pesawat mulus.
Aset tidak diubah. Guard utuh. versionCode 196,
versionName 4.0.64. APK uji Korea .test saja.

---

# Living Geographic Ambience v4.0.63 — awan kembali semua, cahaya bulan dilembutkan (APK uji Korea)

Keputusan Wahyu: "Bukan itu. Kembalikan seperti semula
awannya semua. Ini masalah cahaya bulan sepertinya."
v4.0.63: drawCloudDetail437 (tumpukan asli cirrus+
cumulus+dawn/dusk/night+storm+genus), plate genus
detail445 cloud-*-dawn/day/dusk/night, sky-moon0-7,
dan genus vektor drawCloudGenus440 + cloudGenus440
dipulihkan dari v4.0.56. Garis rasi tetap ADA.
Cahaya bulan dilembutkan: drawMoonSkyLight alpha maks
54->30, inti 34->18, wash horizon 40->22, radius
feather 0,92w->1,18w; halo bulan alpha 11->7 radius
3,1r->3,9r. Tanpa dither per-frame, pesawat mulus.
Aset tidak diubah. Guard utuh. versionCode 195,
versionName 4.0.63. APK uji Korea .test saja.

---

# Living Geographic Ambience v4.0.62 — plate awan detail437/445 dibuang (APK uji Korea)

Pita awan diagonal tetap terlihat di v4.0.61. Audit
semua lapisan awan: plate cloud-* detail437 (dulu
hanya Mercusuar), plate cloud-*-dawn/day/dusk/night
+ sky-moon* detail445, bank awan matahari/bulan,
plate cuaca Korea (alpha nol separuh atas, bukan
pita), kabut gunung/horizon. v4.0.62: drawCloudDetail437
dihapus total, blok genus+sky-moon detail445 dihapus,
guard DRAW_CLOUD_PLATE462=false. Jenis awan
klasifikasi tidak digambar sebagai plate full-screen
lagi. Bank awan kecil + plate cuaca Korea tetap.
Garis rasi tetap ADA, genus vektor tetap terbuang,
dither per-frame tidak ada (pesawat mulus), aset
tidak diubah isinya. Guard utuh: 30 FPS saver,
save/restore, tanpa saveLayer baru, mask/crop/magpie
utuh, split aman. versionCode 194, versionName
4.0.62. APK uji Korea .test saja, bukan rilis.

---

# Living Geographic Ambience v4.0.61 — awan satu plate, garis rasi kembali (APK uji Korea)

Keputusan Wahyu 2026-12-19: jenis-jenis awan klasifikasi
(Cirrus, Cirrocumulus, Cirrostratus, Altocumulus,
Altostratus, Cumulonimbus, Stratocumulus, Cumulus,
Stratus, Nimbus) tetap ada tapi render plate awan
detail437 jangan bertumpuk: dulu cirrus+cumulus+
night+genus 4 plate sekaligus membentuk pita diagonal
keras. v4.0.61: SATU plate genus dominan per frame
sesuai cuaca, alpha maks 46 (badai 84), hanyut pelan
di overscan. Genus vektor tetap terbuang, dither
per-frame tetap tidak ada (pesawat mulus), aset sama
v4.0.57 (361/361). Garis rasi bintang DIKEMBALIKAN
ada (CONSTEL423 25 pasangan + drawLine alpha 52,
membalikkan v4.0.58). Output APK langsung berakhiran
.apk. Guard utuh: 30 FPS saver, save/restore, tanpa
saveLayer baru, mask/crop/magpie utuh, split aman.
versionCode 193, versionName 4.0.61. APK uji Korea
.test saja, bukan rilis.

---

# Living Geographic Ambience v4.0.60 — genus dibuang, render kembali v4.0.57 (APK uji Korea)

Keputusan Wahyu 2026-12-19: "Lapisan awan yang banyak itu
dihapus aja. Jadi untuk aset kembalikan ke v4.0.57 semua.
Koreksi jalannya pesawat. Nah lapisan awan genus itu
dibuang aja." v4.0.60: drawCloudGenus440 + pemanggil +
cloudGenus440/helper v4.0.57 DIBUANG total; pass deband/
dither v4.0.59 (2 pass full-screen per frame, pesawat
tersendat + Bayer berkorelasi baris) DICABUT, jalur render
kembali seperti v4.0.57; aset sama persis v4.0.57
(361/361 manifest). Garis rasi tetap terhapus (v4.0.58),
fade gunung v4.0.57 tetap, mask/crop plate & magpie utuh,
30 FPS saver utuh, tanpa saveLayer baru, split aman.
versionCode 192, versionName 4.0.60. APK uji Korea .test
saja, bukan rilis.

---


# Living Geographic Ambience v4.0.59 — deband Bayer pita horizontal (APK uji Korea)

Screenshot cerah awan 5% Wahyu: pita horizontal 1-level selebar
layar tetap kelihatan walau genus mati = banding gradien pelan.
Deband lama noise acak per-piksel hilang dirata-rata skala
preview dan tertutup lapisan sesudahnya. v4.0.59: dither
Bayer 8x8 blok 2x2 alpha asimetris putih maks 7/hitam maks 18,
pass langit alpha 140 + pass akhir scene alpha 255 sesudah
grain. Garis rasi tetap terhapus, mask/crop plate & magpie
utuh, 30 FPS saver utuh, tanpa saveLayer baru. versionCode
191, versionName 4.0.59. APK uji Korea .test saja, bukan rilis.

---
# Living Geographic Ambience v4.0.58 — garis rasi dibuang (APK uji Korea)

Atas perintah Wahyu 2026-12-19 (titik screenshot wallpaper
19:33: garis diagonal kiri, belakang Namsan, dan titik
langit lain; "Misal gak bisa dibenerin dibuang aja
dihapus aja itu"): garis rasi bintang (CONSTEL423 +
loop drawLine di drawStars422) DIBUANG total semua
scene. Bintang katalog, medan bintang, Bima Sakti,
planet, bulan tetap. versionCode 190, versionName
4.0.58. APK uji Korea .test saja, bukan rilis; signing
keystore uji lokal sama dengan APK uji v4.0.57 (bisa
menimpa APK uji itu, tetap tidak bisa menimpa .test
v4.0.56 asli). Guard: 30 FPS saver, save/restore
berpasangan, tanpa saveLayer baru, mask/crop plate &
magpie utuh, split Korea/Mercusuar aman.

---

# Living Geographic Ambience v4.0.57 — strata genus/fade gunung/deband (preview A/B)

Tahap preview 2026-12-19 atas persetujuan Wahyu (preview A/B
kondisi video; APK JANGAN di-build sebelum A/B lolos dan
Wahyu menyuruh). versionCode 189, versionName 4.0.57.
Audit screenshot+video v4.0.56: kotak Korea = strata
horizontal periodik 0,049-0,061h baris awan genus Korea
(terkuat sore mendung 84%), seam y0,500, garis cache
gunung y0,718; aset alpha bersih, mask/crop plate tidak
diubah. Perbaikan: jitter y deterministik per wisp
+-0,018-0,030h, fase antar-genus digeser, cap alpha
gabungan lembar/gumpalan, alpha genus sore/mendung turun
kontinu, fade cache gunung dipindah ke konten nyata
y0,69-0,718, deband langit alpha 0-10. Guard: 30 FPS
saver, save/restore berpasangan, tanpa saveLayer
berlapis baru, split Korea/Mercusuar, magpie satu model
tidak disentuh. Menunggu ok Wahyu atas preview A/B.

---

# Sinkronisasi v4.0.56 untuk Muse akun lain — 2026-12-19

Atas perintah Wahyu ("Perbarui ini; aku mau buka di Muse akun
lain, sinkronkan") + persetujuan eksplisit memproses repo lokal,
keadaan Living Geographic Ambience v4.0.56 (188) disinkronkan ke
GitHub branch `backup-v4.0.11` dan Google Drive Wahyu.
GitHub berisi snapshot source teks UTF-8 terbaru (Java, XML,
manifest, tests, script teks, README, CHANGELOG, HANDOVER,
BACKUP-GITHUB, index, ASSETS-MANIFEST). Aset biner 361 file /
192.525.048 byte, APK/ZIP, preview, keystore, dan password TIDAK
ikut GitHub. ZIP split v4.0.56 dan HANDOVER sinkron diunggah ke
Google Drive Wahyu (tidak dibagikan ke siapa pun oleh Muse).
ZIP: Living-Geographic-Ambience-Split-Korea-Mercusuar-v4.0.56.zip,
217.726.894 byte, SHA256
c96b498587a7ac2b95d0d5b63296c035c6c4ace71082da32a37ca08f77141830.
Isi ZIP: APK Korea 110.793.753 byte + APK Mercusuar 108.232.264
byte + README-SPLIT + README + CHANGELOG + HANDOVER + 2 preview +
telemetri + SHA256SUMS. Untuk membuka di Muse akun lain: hubungkan
GitHub repo kawan-e9/sailfishlivewallpaper branch backup-v4.0.11,
baca HANDOVER.md + BACKUP-GITHUB.md dulu, unduh ZIP v4.0.56 dari
Drive Wahyu untuk memulihkan assets/ dari APK dan cocokkan
ASSETS-MANIFEST.txt 361/361. Jangan build dari main (source lama).
Jangan buat APK/commit/push berikutnya sebelum Wahyu eksplisit
menyuruh. Flicker/dim/freeze dan kotak malam v4.0.56 BELUM
terbukti hilang di HP; menunggu cek Wahyu.

---

# Living Geographic Ambience v4.0.56 — split Korea/Mercusuar (APK)

Dua APK dibuat 2026-12-19 atas perintah Wahyu ("Hasilnya jadikan
apk") + persetujuan build repo lokal eksplisit. versionCode 188,
versionName 4.0.56, minSdk 26, targetSdk 34, signing key sama.
Korea: package id.wahyu.sailfishwallpaper.test (menimpa instalasi
.test sebelumnya, v4.0.11 asli tidak disentuh), label Living
Geographic Ambience, ikon Namsan tematik, scene terkunci Korea.
Mercusuar: package id.wahyu.sailfishwallpaper.mercusuar.test,
label Living Geographic Ambience Mercusuar, ikon mercusuar,
scene terkunci Mercusuar, aset Korea distrip (Korea juga tanpa
aset Mercusuar). Aset gabungan 361/361, 192.525.048 byte, kualitas
tidak diturunkan; aset bersama terduplikasi di kedua APK.
Isi perbaikan v4.0.55+v4.0.56: magpie SATU model sprite detail
yang Wahyu bilang bagus (frame terbang turunan sprite sama;
magpie lama/fallback vektor/poligon pasangan dibuang total);
drift awan dalam overscan; vote LTPO tetap 60, gambar 30 FPS
rata saat saver; kotak/kolom malam 18:00-pagi ditutup (mask
plate Korea profil vertikal murni tanpa kolom x, offset tint
tidak bocor ke piksel transparan, feather tepi plate langit
di dalam overscan). Debug outline sementara TEMP456 sudah
dihapus total sebelum build (grep nol). Tes 874 pemeriksaan,
0 gagal. Commit/push GitHub dan upload Drive TIDAK dibuat.
JUJUR: build bersih bukan bukti HP. Menunggu cek Wahyu: hemat
baterai beberapa menit, scroll menu cepat, simulasi
18:00->07:00 (kotak belakang Namsan sampai atas, meteor, HUD),
magpie satu model, flicker/dim/freeze, switch Korea-Mercusuar,
widget, App Info + folder Alat, aplikasi tidak mental.

---

# Living Geographic Ambience v4.0.56 — kotak malam saja (preview)

Tahap preview 2026-12-19 atas persetujuan eksplisit Wahyu
("Saya paham repo lokal bisa menjalankan kode di dalamnya
dan tetap setuju lanjut perbaikan kotak malam"). Fokus
HANYA kotak/kolom transparan malam 18:00-pagi dari belakang
Namsan sampai atas. Magpie TIDAK disentuh (v4.0.55 disimpan).
APK/ZIP/commit/push/upload TIDAK dibuat; menunggu
koreksi/ok Wahyu + perintah eksplisit buat APK.
versionCode 188, versionName 4.0.56.
Tes 874 pemeriksaan, 0 gagal. Aset 361/361,
192.525.048 byte, tidak diubah.

Audit: debug outline sementara bounds semua layer/plate
aktif 18:00-08:00 (fg/grain/deband full, mountain cache
y0,485-0,80, land plate dst y0,496-1,004, mask rect lama,
sky plate dst, fog clip, crest haze) dibuat, dibuktikan di
preview-v4.0.56-kotak-malam.jpg panel 1, lalu DIHAPUS TOTAL
dari kode (grep TEMP456 = nol) sebelum build apa pun.
Tidak ada draw call malam lain berbatas vertikal tetap
x0,66/x0,94 sampai atas: awan genus wisp feather bergerak,
glow menara radial pendek, bulan radial, scrim selebar
layar, MainActivity preview bersih.

Tiga akar yang ditutup:
- Mask plate Korea lama rect landmark x0,66-0,94,y0,55-0,84
  + rect vegetasi = satu-satunya bounds persis kolom Wahyu;
  strip kanan x0,94-1,0 wash lebih terang. Sekarang profil
  vertikal murni plateMask449 kind 1, TIDAK bergantung x:
  penuh v<=0,50, lantai 0,30 pada v0,62-0,84, penuh lagi
  v>=0,90. Batas kolom tidak bisa terbentuk.
- Offset RGB color-matrix sceneTint (musim dingin malam
  R4/G7/B12) bocor ke piksel transparan = wash persegi
  sebesar dst bitmap bertint (gunung, plate, landscape).
  Sekarang offset lewat kolom alpha: piksel opak hasil
  sama persis, transparan tetap nol, semi sebanding alpha.
  Langit malam dingin bisa sedikit lebih dalam.
- Feather tepi plate langit kind 3 sebesar 0,10/0,06
  menggambar gradien kolom/pita di tepi layar padahal
  overscan dst 0,018w. Sekarang 0,02 di dalam overscan;
  feather bawah nol 0,535-0,645 tetap.

JUJUR: preview komposit replika aset asli (crop bersih
19:30 + 01:30 belakang Namsan sampai atas), bukan
screenshot HP. Kotak + tidak ada regresi flicker/dim/
freeze hanya terbukti sesudah APK berikutnya (atas
perintah Wahyu) dipasang dan simulasi 18:00->07:00
hemat baterai 30 FPS dicek Wahyu di HP.

---

# Living Geographic Ambience v4.0.55 — magpie satu model + flicker/kotak (preview)

Tahap preview 2026-12-19 atas konfirmasi Wahyu sesudah
v4.0.54-rc1 terpasang: magpie baru oke, magpie lama jelek
buang, flicker/dim masih, kotak malam masih keluar.
APK/ZIP/commit/push/upload TIDAK dibuat; menunggu
koreksi/ok Wahyu + perintah eksplisit buat APK.
versionCode 187, versionName 4.0.55.
Tes 873 pemeriksaan, 0 gagal. Aset 361/361,
192.525.048 byte (frame magpie baru +112.558 byte).

Magpie SATU model (single-source):
- Dikunci: sprite hinggap detail sprites/magpie.png yang
  Wahyu bilang bagus. Frame terbang magpie-fly-0..11
  diganti turunan sprite yang sama (badan/kepala/ekor/
  perut persis, hanya sayap berputar di bahu), dibuat
  generate-magpie-fly455.py.
- Dibuang total: frame terbang lama flat kepala-bulat
  ekor-teal, fallback vektor drawMagpie (dulu tampil
  opak mengabaikan alpha saat sprite async-miss),
  poligon pasangan Chilseok/Samjinnal (sekarang sprite
  yang sama). Frame lama di rollback-magpie-lama lokal.
- Satu gambar per frame: lepas landas/mendarat hinggap
  ATAU terbang (dulu dua bentuk alpha-silang bersamaan
  = ghost dua model), kepakan satu frame terdekat alpha
  penuh (tanpa sayap ghost/semi-transparan), landing
  meluncur ke anchor hinggap persis, memudar masuk
  malam 0,55-0,62 bukan pop. Sprite belum siap = tidak
  digambar; 12 frame dipanaskan di awal, prewarm sprite
  branch mati dibuang. Plate/landscape/branch terbukti
  tidak menyimpan magpie baked (alpha nol y<0,40).

Kotak/kolom malam + flicker/dim:
- Drift plate awan/genus dulu menyapu -0,25w..+1,25w
  padahal overscan plate 0,018w: tepi quad+feather
  mask masuk layar sebagai kolom transparan berjalan.
  Sekarang ayunan pelan di dalam overscan mengikuti
  angin; gerak awan besar tetap helai vektor ter-tile.
- Mask plate langit: alpha nol smoothstep 0,535-0,645
  sebelum tepi konten y0,629 (dulu mask masih 1,0 di
  sana, alpha berhenti mendadak = seam horizontal).
- Mask Korea: plateau skyF v4.0.52 dibuang; langit
  utuh selebar layar, feather hanya rect daratan.
- Vote frame-rate LTPO di-reset per surface baru
  supaya setFrameRate benar-benar diterapkan lagi
  sesudah Terapkan/rotasi (dulu want==voted lama).
- Audit lanjutan: lantai mask 0,30 di zona landmark
  (wash ~10 plate malam tidak putus di kolom menara),
  feather dx 0,16, vote panel tetap 60 selalu (turun
  vote saat saver = panel LTPO ganti refresh = dim
  melangkah; gambar tetap 30 rata), promosi 60 hanya
  saver ~0 + thermal 0, prefetch bucket jam berikut
  sejak frac>0,5, wash sky-moon lantai alpha saver
  0,4, plate muncul dari alpha 3 bukan pop di 6.
Guard utuh: split Korea/Mercusuar, Jepang/API key
terhapus, pesawat belakang Namsan, gunung 3 lapis
tanpa outline, 30 FPS stabil saver, tanpa saveLayer
baru. Jujur: preview bukan bukti HP; flicker/kotak
hanya terbukti sesudah APK berikutnya dipasang dan
dicek hemat baterai + scroll menu cepat + simulasi
18:00-07:00. Builder split masih v4.0.54-rc1, naikkan
versi saat Wahyu menyuruh buat APK.

---

# Living Geographic Ambience v4.0.54-rc1 — split Korea/Mercusuar (APK uji)

Dua APK uji dibuat 2026-12-19 atas perintah + persetujuan build Wahyu.
Korea: package id.wahyu.sailfishwallpaper.test, label Living Geographic
Ambience, ikon Namsan tematik, 110.683.161 byte, aset 217 file.
Mercusuar: package id.wahyu.sailfishwallpaper.mercusuar.test, label
Living Geographic Ambience Mercusuar, ikon mercusuar, 108.236.360 byte,
aset 191 file (aset Korea distrip; Korea juga tanpa aset Mercusuar).
versionCode 186, versionName 4.0.54-rc1, signing sama 6a0b7b6d...553f.
Scene terkunci AppFlavor (GPS/prefs/chip/widget/preset seberang tidak
menyeberang), crop plate margin aman y0,50/y0,68, saver baseline 30 FPS.
ZIP split 216 MB berisi 2 APK + README-SPLIT + preview + SHA256SUMS.
Tes 872/0. Commit/push/Drive tidak dibuat. Bukti HP menunggu Wahyu:
scroll menu cepat + hemat baterai, simulasi 18:00->07:00, App Info +
folder Alat (cache launcher lama mungkin perlu seret ulang ikon).

---

# Living Geographic Ambience v4.0.54 — audit lanjutan (preview)

Tahap preview 2026-12-19 atas prompt Wahyu sesudah v4.0.53
masih flicker di HP + persetujuan audit. APK/ZIP/commit/
push/upload TIDAK dibuat; menunggu koreksi/ok Wahyu +
perintah eksplisit buat APK. versionCode 185,
versionName 4.0.54, package berdampingan .test.
Tes 872 pemeriksaan, 0 gagal. Aset 361/361,
192.412.490 byte (tidak berubah, kualitas utuh).

Status 10 item audit v4.0.53 (Lulus Kode vs Terbukti HP):
1 refresh latar, 2 EMA vsync snap, 3 hardware canvas
retry, 6 thermal tier, 8 cache gunung musim, 10
watchdog: lulus kode sejak v4.0.53, BELUM terbukti HP
(flicker masih dilaporkan Wahyu). Diperkuat v4.0.54:
4 vote LTPO hysteresis waktu (turun saver keras 3 dtk,
naik bebas 10 dtk; dulu berubah seketika tiap saver
berayun = panel ganti refresh berulang);
5 promosi 60 fps EMA<4,5 ms + dwell 15 dtk +
cooldown demosi 60 dtk/5 mnt/latch 30 (anti ping-pong
60<->30 periodik, tersangka utama flicker sisa);
7/9 crossfade bucket plate cuaca/bulan/genus/angin/
dekad/event 1,4 dtk, bucket lama ditahan penuh sampai
bitmap baru siap (dulu lama hilang, baru fade-in
sendirian = denyut terang-redup).

Akar beban tersisa yang diperbaiki: 12-25 blend plate
full-screen/frame padahal audit alpha 328 plate
membuktikan plate daratan nol di atas y0,547 dan plate
langit nol di bawah y0,629. Sekarang crop zona
alpha-nol (daratan dari 0,52, langit s.d. 0,66), fill
GPU turun ~45% per plate, piksel terlihat identik.

Scroll menu: gate invalidatePreview terpusat (callback
refresh dulu menembus gate = render scene di tengah
fling), deteksi sentuhan (jari menahan panel tidak lagi
dianggap idle), hardware layer pratinjau dibuang,
putar simulasi jeda saat scroll, refreshSimChips
sekali di onCreate (dulu 15x re-bind).

Identitas launcher: app_name eksplisit, label+icon di
MainActivity (badging launchable dulu label/icon
kosong), ikon diganti nama ic_launcher_living
(cache-bust OriginOS), ikon monokrom tematik baru.
Folder Alat: bila ikon lama itu shortcut v4.0.11 asli,
seret ikon Living dari daftar aplikasi masuk folder;
bila .test basi, nama resource baru memaksa resolve
ulang. Bukti screenshot HP menunggu install.

Temuan sampingan: build-apk.sh repo dulu menghasilkan
package ASLI; sekarang rename .test eksplisit +
penjaga badging package/label gagal keras.
Guard utuh: Korea+Mercusuar, Jepang/API key terhapus,
gunung 3 lapis tanpa outline, pesawat belakang Namsan,
tanpa saveLayer baru. Jujur: preview bukan bukti HP.

---

# Living Geographic Ambience v4.0.53 — audit flicker/dim/freeze

APK/ZIP dibuat 2026-12-19 atas perintah Wahyu (audit menyeluruh
flicker/dim/freeze/hang, hasil langsung APK) + persetujuan build
eksplisit. versionCode 184, versionName 4.0.53, package
berdampingan id.wahyu.sailfishwallpaper.test menimpa v4.0.52,
v4.0.11 tidak disentuh. Tes 868 pemeriksaan, 0 gagal.
Aset 361/361, 192.412.490 byte (tidak berubah).

Akar yang ditemukan audit kode (bukan klaim terbukti di HP):
- Refresh ternyata sinkron di thread pemanggil: preamble
  LiveEngine (baca file, IPC) + finish()->updateAll widget force
  memblokir render thread tiap 60 dtk / main thread panel.
  Sekarang refresh, scheduler, tick, dan update widget semua
  di executor latar terkoalesi.
- EMA vsync macet sesudah refresh-rate turun 120->60 Hz
  (penghemat baterai): syarat delta<ema*1,5 menolak delta baru
  selamanya. Sekarang delta besar konsisten snap, EMA direset
  tiap loop mulai.
- Satu exception lockHardwareCanvas = fallback software
  permanen; jalur null menahan frame ~300 ms lalu retry tiap
  30 dtk. Sekarang exception/null sama: tahan maks 2 frame,
  software sementara, retry hardware 30 dtk.
- Tanpa vote frame-rate: presentasi 30<->60 membuat panel LTPO
  berburu refresh-rate (brightness melangkah = dim/flicker).
  Vote surface tetap 60 normal, 30 saat saver/thermal keras.
- Promosi 60 fps terlalu mudah (EMA CPU tidak mengukur antrean
  GPU plate; dwell lama di target). Sekarang naik hanya EMA
  <5,5 ms berkelanjutan 10 dtk + saver rendah; turun EMA>11 ms
  1,2 dtk; frame gagal kena penalti EMA; target dikuantisasi
  kelipatan vsync (interval rata di 90/144 Hz).
- Thermal hanya menurunkan fps, beban per frame tetap penuh.
  Sekarang thermal/power-save ikut tier kualitas renderer
  (plate sekunder, rich, cache) di wallpaper dan panel.
- Decode sinkron foreground/ambience full-screen di thread
  gambar/main. Sekarang async + fade-in seperti plate.
- Cache gunung dibangun ulang identik saat bucket waktu/cuaca/
  event berubah + full-res software; vegetasi full-res.
  Sekarang kunci hanya musim/ukuran, cache setengah resolusi,
  bitmap yang pernah tampil tidak di-recycle (display list GPU).
- Plate alpha <=5 tetap membayar pass full-screen; bucket
  berikut tidak di-prefetch; antrean decode basi scrub dibakar
  CPU saver. Sekarang alpha tipis dilewati tapi di-prefetch,
  alpha 0 tidak decode, tugas basi >800 ms dibuang, mask plate
  tanpa sqrt untuk piksel jauh.
- Cache plate menyusut saat saver (32/52 MiB -> 24/40 MiB)
  padahal working set Mercusuar malam ~23 plate/46 MiB:
  evict plate yang masih dipakai + decode ulang churn
  permanen saat CPU di-throttle. Cache sekarang tetap
  32/52 MiB; prewarm tidak lagi decode scene-foreground
  tak terpakai; tekstur plate di-upload di thread decode
  (prepareToDraw), bukan hitch frame pertama.
- Watchdog rantai frame (flag basi = freeze permanen), token
  generasi surface, pacing preview accumulator, guard trim
  panel sama service, draw call vektor foreground dikurangi.
Guard utuh: Korea+Mercusuar (Jepang tetap terhapus), API key
tetap terhapus, gunung 3 lapis tanpa outline, pesawat di
belakang Namsan, meteor Bezier dt<=0,05, pipeline ~193 MB,
tanpa saveLayer baru, package/signing/service sama.
Jujur: build bersih bukan bukti HP; flicker/dim/freeze hanya
terbukti hilang sesudah Wahyu memasang dan memakai beberapa
menit, termasuk penghemat baterai hidup.

---

# Living Geographic Ambience v4.0.52 — kotak langit, meteor, HUD

APK final dibuat 2026-12-19 atas perintah + persetujuan build
eksplisit Wahyu. versionCode 183, versionName 4.0.52,
package berdampingan id.wahyu.sailfishwallpaper.test.
Tes 864 pemeriksaan, 0 gagal. Aset 361/361, 192.412.490 byte.

Diperbaiki dari screenshot/video HP v4.0.51 Wahyu:
- Kotak putih transparan naik dari belakang Namsan ke atas
  langit: akar mask plate Korea mengosongkan kolom
  x0,50-0,76 dari y=0. Langit kini tidak dimask; perlindungan
  landmark hanya di bawah horizon, feather diperlebar.
- Meteor: ekor lebih tipis/pendek/melengkung, alpha menirus
  kubik, inti putih tidak lagi garis panjang, kepala pijar.
- Sinar krepuskular dilembutkan (alpha 13->5, lebih ramping).
- Gunung musim dingin didesaturasi biru-keunguan; lerp musim
  smoothstep.
- Bar navigasi panel opak: teks scroll tidak tembus/bertumpuk.
Guard utuh: Korea+Mercusuar (Jepang tetap terhapus), pesawat
di belakang Namsan, 30 fps dasar/60 aman, tanpa saveLayer baru.

---

# Living Geographic Ambience v4.0.51 — langit gradien + pesawat 60 fps aman

APK/ZIP dibuat 2026-12-19 atas perintah + persetujuan build
eksplisit Wahyu. versionCode 182, versionName 4.0.51,
package berdampingan id.wahyu.sailfishwallpaper.test,
label Living Geographic Ambience, minSdk 26, targetSdk 34.
Tes 864 pemeriksaan, 0 gagal. Aset 361/361 cocok manifest,
192.412.490 byte.

Ditambah / diperbaiki:
- 38 plate langit (sky-moon + cloud genus) 1080 q95
  alpha_quality 100 dari asli 2160 lossless (Opsi C Wahyu:
  langit/gradien tidak dikompres agresif, anti banding/kotak);
  plate daratan tetap q88. Gradasi langit 129 stop kubik +
  deband tetap, kunci cache langit lengkap.
- Mode 60 fps aman: naik hanya bila draw EMA < 7 ms
  berkelanjutan + saver rendah + thermal aman; turun halus
  ke 30 fps rata saat battery saver/thermal/frame-drop,
  tanpa judder/dim. Dasar tetap 30 fps rata.
- Timing pesawat + contrail dipisah dari decode/crossfade
  plate (dt ter-clamp <= 0,05 dtk); tetap di belakang Namsan.

Ikut masuk dari v4.0.50 (APK tersendiri tidak dibuat):
- Aset dikecilkan 759.507.653 -> 186.315.132 byte, lalu
  192.412.490 byte sesudah plate langit q95; 361 file tetap,
  tidak ada fitur/plate dibuang, kualitas tampil dipertahankan.
- Anti flicker/dim: 30 fps rata, fade plate sekali, decode
  async 2 thread, cache LRU 32.

Dibuang sebelumnya dan tetap tidak ada: scene/tanggalan
Jepang (v4.0.48), fitur API key/proxy (v4.0.49).
Dua lanskap saja: Korea + Mercusuar Indonesia.
Detail lengkap per versi ada di README.md dan HANDOVER.md.

---

# Living Geographic Ambience v4.0.49 — semu kotak langit + hapus API key

Mask feather plate menggantikan clip keras; API key opsional
dihapus total, sumber gratis tanpa key. Penghapusan Jepang
v4.0.48 ikut masuk. Tes 859/0, aset 361/361
(759.507.653 byte). Detail di README.md.

---

# Sailfish Live Wallpaper v2.5 — bangunan ala referensi + kapal berlayar sangat pelan

Kelanjutan v2.4 (kunci tanda tangan sama, langsung ditimpa;
versionName 2.5 / versionCode 16 di build-apk.sh — manifest memang
tidak memuat versi). Interaktif lain TIDAK diubah
(pesawat radar, bintang, bulan fase, cuaca, simulasi, lampu gedung
tetap persis v2.4): kapal/jung berlayar SANGAT pelan bolak-balik di
lanskap berair, digambar prosedural di SceneRenderer.drawBoat
(wallpaper + pratinjau/simulasi sama, posisi fungsi waktu sehingga
selalu sinkron dan selalu terlihat di rentangnya; berbalik arah
halus di ujung, badan menyempit sesaat seperti berputar, bobbing &
miring ombak kecil). Jenis per lanskap: jung layar krem Ha Long
(Vietnam), jung layar MERAH khas Victoria Harbour (Hong Kong),
kapal atap kanopi (Singapura), perahu layar persegi danau (Jepang),
perahu layar kecil (Korea), longtail berporos panjang (Thailand),
perahu dayung (moat Angkor Kamboja), perahu layar (mercusuar/OTHER).
Malaysia & Jakarta tidak diberi kapal (foreground darat/taman, tidak
ada air). Wake garis-V + riak haluan sekuat kecepatan, pantulan
badan/layar gepeng samar di air, malam lentera kapal menyala +
jendela kabin hangat + jejak cahaya lentera di permukaan (seirama
lampu gedung). Hujan deras/badai kapal berlindung (sama seperti
burung/pesawat), kabut samar. Periode bolak-balik 260-380 detik.
Art v2.5 (art-src/make-landscapes-v25.py): bangunan/landmark per
negara dibuat ala referensi flat pengguna dengan sentuhan Sailfish;
kapal statis di aset (jung Vietnam, jung merah Hong Kong, longtail
Thailand) dihapus agar hanya kapal bergerak renderer yang terlihat.
Pratinjau: preview-v2.5.jpg. Build final v2.5 (versionCode 16),
belum teruji di HP pengguna.

---

# Sailfish Live Wallpaper v2.4 — kembali flat Sailfish v2.2 diperhalus, lampu live

Kelanjutan v2.3 (kunci tanda tangan sama, langsung ditimpa). Pengguna:
v2.3 painterly jatuhnya bukan Sailfish wallpaper, seperti gambar web
diedit, malam pucat tidak interaktif. v2.4 kembali ke gambar flat
Sailfish ala v2.2, dirender ulang per negara dan diperhalus
(art-src/make-landscapes-v24.py): bukit/gunung kurva mulus bergradasi
(tidak kotak/lancip), Fuji/Merapi/Mayon lereng cekung bertudung salju
mengikuti kontur, Tembok Besar mengalir mengikuti punggung bukit dengan
menara jaga beratap proporsional, Borobudur menapak dengan stupa duduk
di undakan, kelapa pelepah rimbun, Marina Bay tiga menara meruncing +
skypark melengkung + Supertree, hanok Korea menapak tanah desa (tidak
melayang) dan Menara Namsan berbadan menara kokoh (bukan tiang), sakura
Jepang di darat tepi danau (bukan di kolam). Aset resolusi tinggi
2160x4800 (ukuran besar 80-100 MB tidak masalah kata pengguna).

Lampu juga live: tiap negara punya lapisan lampu terpisah
(landscapes/KEY-lamps.webp). Siang cerah lampu mati (jendela kaca
pucat), senja menyala bertahap mengikuti elevasi matahari setempat,
malam menyala penuh (Singapura/Hong Kong/Jakarta jendela gedung,
hanok, pagoda, lampu jalan, Supertree), fajar padam lagi. Warna waktu
seperti Sailfish pertama: pagi hangat, siang cerah, malam pekat tidak
pucat dengan lampu menyala. Pesawat radar, bintang, bulan fase,
burung, cuaca slow, simulasi, dan kerangka latar Bus Radar tetap.
Pratinjau: preview-v2.4.jpg (17 negara siang + 6 malam lampu nyala).
Belum teruji di HP pengguna.

---

# Sailfish Live Wallpaper v2.3 — lanskap negara dibuat ulang realistis

Kelanjutan v2.2 (kunci tanda tangan sama, langsung ditimpa). Pengguna:
v2.2 sudah sesuai harapan, cuma gambar per negara aneh (gunung Jepang/
China/Thailand/Filipina/Korea, stupa Borobudur melayang, kelapa seperti
laba-laba, Marina Bay seperti payung). v2.3 mengganti 17 aset
landscapes/ (1440x3200) dari gambar flat segitiga-kotak prosedural
menjadi lukisan painterly realistis elegan ala ambience Sailfish,
proporsional: hanok + Namsan Korea, Fuji + torii + pagoda + sakura
Jepang, Borobudur berundak menapak sawah + Merapi Jateng, Monas
Jakarta, Gedung Sate Jabar, Tugu Yogya, Bromo + Semeru Jatim, gunung
api + kelapa Indonesia, Marina Bay Sands + Supertree Singapura,
Ha Long Vietnam, Angkor Kamboja, Wat Arun Thailand, Petronas
Malaysia, Victoria Harbour Hong Kong, Tembok Besar China, Taipei 101
Taiwan, Mayon + Chocolate Hills Filipina. Langit lukisan dipotong
transparan hybrid (kandidat langit + garis horizon per kolom, skrip
art-src/process-landscapes-v23.py) agar gunung berkabut tidak
terpotong/melayang dan matahari/bulan/bintang tetap berjalan di
belakang landmark; cahaya siang-malam, cuaca, burung, pesawat radar,
simulasi, dan kerangka latar Bus Radar v2.2 tidak berubah.
Pratinjau semua negara: preview-v2.3.jpg. Belum teruji di HP pengguna.

---

# Sailfish Live Wallpaper v2.2 — spesifikasi tahap 1-5 diterapkan

Kelanjutan v2.1 (kunci tanda tangan sama, langsung ditimpa), menerapkan
dua berkas spesifikasi pengguna: tahap 1-3 (langit, cuaca, lanskap)
dan tahap 4-5 (radar pesawat, izin latar belakang). Sebagian besar
sudah ada di v2.1; celah yang ditutup di v2.2:

- **Tahap 3**: lanskap Korea kini ada Menara Namsan Seoul di bukit jauh
  + desa hanok; Jawa Tengah ada Borobudur + Prambanan kecil. Label
  "Hanok & Namsan Korea". Deteksi lokasi akurasi seimbang tingkat kota
  (jaringan dulu, GPS cadangan), geocoder + bounding box 16 wilayah,
  kunci lanskap manual tetap.
- **Tahap 1**: burung memakai jendela jam spesifikasi 06:00-08:30 &
  16:30-18:30 digabung jendela terbit/terbenam asli (diredam saat
  masih gelap), dan tidak muncul saat hujan deras/badai.
- **Tahap 2**: hujan 25-28 garis tipis sangat pelan (~30% opasitas);
  salju 28 butir, dan suhu <=0°C memberi nuansa salju dingin sangat
  samar walau cerah. Gagal/offline: data cuaca tersimpan tetap dipakai,
  percobaan ulang berjeda 15 menit (tidak spam jaringan).
- **Tahap 4**: radar pesawat OpenSky tetap (kotak ±0,38°, >1.500 m,
  melintas sesekali arah kompas asli, contrail, strobe malam,
  disembunyikan hujan deras/badai).
- **Tahap 5**: BootReceiver kini juga QUICKBOOT_POWERON dan
  MY_PACKAGE_REPLACED (jadwal latar hidup lagi sesudah restart/update);
  onboarding OriginOS ditambah langkah 5 "Terapkan jadi wallpaper
  hidup" (ACTION_CHANGE_LIVE_WALLPAPER) dan ringkasan tahap 1-5 di
  aplikasi. WorkManager/DataStore/Kotlin tetap diganti kerangka Bus
  Radar Java terbukti di vivo (alarm per menit + heartbeat +
  JobScheduler persisten 15 menit, render tanpa HTTP/GPS, 30 FPS saat
  terlihat, 0 FPS layar mati); bintang tetap lebih jelas dari
  spesifikasi atas keluhan pengguna sebelumnya. Belum teruji di HP
  pengguna.

---

# Sailfish Live Wallpaper v2.1 — radar pesawat asli + kunci lanskap

Kelanjutan v2.0 (kunci tanda tangan sama, langsung ditimpa), menerapkan
spesifikasi lanjutan Wallpaper v2.0 dari pengguna. Sebagian besar
spesifikasi sudah ada di v2.0 (astronomi matahari/bulan Meeus/bintang
LST jelas, burung pagi-sore, cuaca Open-Meteo `cloud_cover` + cadangan
MET Norway sangat slow, lanskap 17 negara penuh + bounding box,
simulasi negara/cuaca/bulan/waktu, render 30 FPS saat terlihat dan
0 FPS saat layar mati/tertutup, thread render tanpa HTTP/GPS, jalan
di latar pola Bus Radar tanpa refresh, onboarding OriginOS).
Yang baru di v2.1 dari spesifikasi itu:

- **Radar pesawat melintas real-time (OpenSky Network ADS-B, §5)**:
  di latar tiap 5 menit (menyatu siklus cuaca 10 menit) mengambil
  pesawat mengudara terdekat dalam kotak ±0,38° (~40 km, koordinat
  kotak dibulatkan 2 desimal) dari lokasi, ketinggian >1.500 m.
  Pesawat hanya melintas sesekali (±35 detik tiap ±2,5 menit) di
  langit atas, arah kiri-kanan sesuai kompas aslinya, posisi vertikal
  sesuai altitude, contrail tipis memudar, malam strobe merah
  berkedip pelan; disembunyikan saat hujan deras/badai atau tidak
  ada pesawat. Callsign tampil di info pratinjau. Gagal/rate-limit
  OpenSky = diam dengan jeda panjang, wallpaper tetap jalan.
  Simulasi pesawat ditambahkan (Radar asli / Simulasi melintas /
  Tidak ada) agar bisa diuji kapan pun.
- **Kunci lanskap manual (§4)**: chip "Kunci lanskap wallpaper"
  (GPS asli + 17 negara + Mercusuar) mengunci lanskap wallpaper;
  cuaca, matahari, bulan, bintang, dan pesawat tetap asli mengikuti
  tempat pengguna. Simulasi pratinjau tidak mengubah kunci.
- Status panduan OriginOS kini menyegarkan sendiri di aplikasi.

Catatan jujur: WorkManager/DataStore/Kotlin di spesifikasi tetap
diganti kerangka Bus Radar Java yang sudah terbukti di vivo pengguna
(alarm per menit + heartbeat + JobScheduler persisten); bintang
tetap lebih jelas dari 60-80 titik spesifikasi atas keluhan pengguna
sebelumnya. Belum teruji di HP pengguna.

---

APK terpisah dari Sailfish Launcher: wallpaper hidup untuk sistem UI/launcher
bawaan vivo, tanpa harus jadi launcher utama. Langsung timpa v1.9 (kunci
tanda tangan sama). File lebih besar tidak apa-apa kata pengguna:
aset resolusi tinggi detail elegan. Satu gambar yang sama siang & malam
(matahari terbit sedikit, naik, turun; malam bulan berjalan), slider
"Waktu pratinjau" tetap bisa digeser, tanpa tombol jam contoh.

Baru di v2.0 dari tanda lingkaran hijau pengguna di v1.8/v1.9
("ini apa wkwkw"): awan oval besar bertepi keras dibuang, diganti
helai awan tipis pipih bertepi pudar total yang melayang sangat
perlahan; hanok Korea tidak lagi kotak samar — atap giwa melengkung
berujung terangkat, dinding plester krem, jendela hanji berpendar
berkisi kayu, pintu kayu, pilar, fondasi batu, onggi, dan pinus
Korea berumpun. Aset scene utama dibuat ulang native 2160x4800
detail (pegunungan berlapis bersalju tipis, ratusan pinus berlapis,
lahan terbuka tepi danau, mercusuar berpagar dan bertekstur batu,
danau berkilau rapat), 24 ambience dinaikkan ke 1440x3200 tajam.
Semua fitur slow v1.9 tetap:

Dari v1.9, spesifikasi Dynamic Scenic Live Wallpaper pengguna:
- Cuaca Open-Meteo persis endpoint spesifikasi, termasuk `cloud_cover`:
  tutupan awan di atas 75% menyembunyikan matahari/bulan di balik awan
  (tinggal pendaran), di bawahnya visibilitas diskalakan tutupan awan.
  Persen awan tampil di pratinjau.
- Cadangan MET Norway Locationforecast 2.0 compact (User-Agent
  `ScenicWallpaperApp/1.0`) bila Open-Meteo timeout/gagal: suhu, tutupan
  awan, dan simbol cuaca dipetakan ke kode WMO. Sumber cuaca aktif tampil
  di pratinjau (Open-Meteo / MET Norway).
- Bintang katalog nyata: 82 bintang terang (subset Yale Bright Star
  Catalog: RA, deklinasi, magnitudo, warna) diproyeksikan dari Local
  Sidereal Time + lintang/bujur pengguna, jadi rasi bergeser timur ke
  barat seiring jam; kelip sangat pelan, paralaks halus saat geser layar,
  slider pratinjau ikut menggeser langit. Mendung/hujan nyaris hilang.
- Fase bulan Meeus offline persis spesifikasi: Julian Day - JD 2451550.1
  dibagi bulan sinodis 29,53058867 hari, rentang nama fase sesuai tabel
  (baru/sabit/kuartal/cembung/purnama), persen terang di pratinjau.
- Geo bounding box persis tabel spesifikasi untuk 16 negara/wilayah
  (KR, JP, ID-JT/DIY, ID-JK, ID-JB, ID-JI, ID, SG, VN, KH, TH, MY, HK,
  CN, TW, PH) sebagai cadangan bila geocoder offline; geocoder tetap
  didahulukan. DIY tetap dipisah (Tugu Yogyakarta) dari Jawa Tengah
  (Borobudur) atas permintaan pengguna sebelumnya.
- Izin lokasi latar (`ACCESS_BACKGROUND_LOCATION`) + onboarding OriginOS
  di aplikasi: panduan 4 langkah berstatus (lokasi selalu, baterai tanpa
  batas, auto-start/background running vivo, alarm tepat) dengan tombol
  langsung ke pengaturan masing-masing.
- Partikel cuaca sangat slow sesuai spesifikasi: hujan maks 35 garis
  opasitas ~30% jatuh sangat pelan, salju maks 30 butir melayang sinus,
  burung 5-7 ekor hanya 150 menit sesudah terbit dan 90 menit sebelum
  sampai 30 menit sesudah terbenam.
- Arsitektur latar pola Eumseong Bus Radar dipertahankan (pengganti
  WorkManager/DataStore/Kotlin di spesifikasi, tanpa dependensi baru):
  alarm tepat tiap menit + heartbeat 15 menit + JobScheduler persisten
  15 menit, cuaca/lokasi disegarkan sendiri tiap 10 menit, render 30 FPS
  hanya saat terlihat dan berhenti total saat layar mati/tertutup.
  Wallpaper tidak melakukan HTTP/GPS di thread render; membaca state
  tersimpan terakhir.

Pasang: buka aplikasi -> ikuti "Panduan latar OriginOS" 1-4 ->
"Pasang jadi wallpaper hidup" -> Terapkan untuk Layar utama (dan Layar
kunci bila mau). Paket id.wahyu.sailfishwallpaper, kunci tanda tangan sama
dengan launcher dan versi sebelumnya.

Tambahan v2.0 lanjutan dari keluhan pengguna berikutnya:
- Bintang malam JELAS elegan: sebelumnya nyaris tidak kelihatan karena
  visibilitas cuaca mengalikan sampai ~4%. Sekarang lantai visibilitas
  35% (cuaca hanya meredupkan), bintang katalog nyata lebih besar
  berpendaran + kilau silang tipis, medan 190 bintang latar, Bima
  Sakti tipis diagonal, garis rasi Biduk & Orion; semuanya bergeser
  mengikuti Local Sidereal Time/jam asli.
- Lanskap khas tiap negara PENUH satu layar (tidak harus gunung
  danau): 17 aset landscapes/ 1440x3200 — desa hanok Korea, Fuji +
  torii + sakura Jepang, Borobudur + sawah Jateng, Monas Jakarta,
  Gedung Sate Jabar, Tugu Yogya, Bromo Jatim, gunung-kelapa
  Indonesia, Marina Bay Singapura, Ha Long Vietnam, Angkor Kamboja,
  Wat Arun Thailand, Petronas Malaysia, Victoria Harbour Hong Kong,
  Tembok Besar China, Taipei 101 Taiwan, Mayon Filipina. Di luar
  daftar: mercusuar Sailfish. Pindah negara = lanskap berganti
  sendiri dari lokasi asli.
- Simulasi di aplikasi: chip negara/lanskap, cuaca (cerah, berawan,
  mendung, gerimis, hujan, salju, kabut, badai), fase bulan (baru,
  sabit awal, kuartal, cembung, purnama terang, sabit akhir), chip
  waktu (fajar sampai tengah malam), tombol putar gerak matahari,
  bulan, dan bintang mengikuti pergerakan aslinya (1 hari = 60
  detik), dan reset. Simulasi hanya pratinjau; wallpaper tetap
  mengikuti lokasi, cuaca, dan fase bulan asli.


## v4.0.74 (206) — KR.png/KR-lamps lama dibuang
Artefak lama landscapes/KR.png + KR-lamps.png tidak lagi di-prewarm/digambar; lanskap Korea vektor/plate sekarang. Panel 80 saklar dekat pratinjau dipertahankan. APK uji Korea saja, menunggu cek HP Wahyu.

## v4.0.75 (207) — fondasi langit satu bitmap cache
Temuan Wahyu: hanya Gradien langit dasar ON pita tetap kelihatan. Fondasi (gradien+zenith+haze+antisolar+krepuskular) dikomposit float satu bitmap cache 256x768 dither stochastic hash tak berkorelasi baris, semua cuaca/jam, per frame 1 drawBitmap. Veil super-sky 129 stop. Panel saklar tetap. APK uji Korea saja.

## v4.0.77 (208) — gerbang lanskap dasar dipisah
Temuan Wahyu: saklar Lanskap dasar OFF membuat gunung/apartemen/Namsan hilang, jendela melayang. Gerbang fgBase dipisah: cache gunung, apartemen, Namsan, menara, foreground masing-masing saklarnya sendiri; lanskap dasar hanya plate dasarnya. KR.png/KR-lamps DIEDIT (biru malam menyatu, tepi feather, lampu hangat lembut selaras apartemen) dan dipakai lagi. Default semua ON tampilan sama. Panel saklar tetap. APK uji Korea saja.
