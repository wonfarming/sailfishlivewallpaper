## CI GitHub tes otomatis — .github/workflows/tes-otomatis.yml
Wahyu memilih CI GitHub tes otomatis. Workflow `Tes Otomatis` jalan pada push/PR ke branch `backup-v4.0.11` dan manual (workflow_dispatch): checkout, JDK 17 Temurin, Python 3.12, `python3 tools/check-432.py .`, lalu `bash run-tests.sh` (935 pemeriksaan logika murni). Sengaja tanpa build APK di CI: aset biner besar dan keystore tidak ada di GitHub, APK uji tetap dibuat lokal. Checkout CI hanya kode/dokumen (aset terlacak hanya LICENSES.txt), pemeriksa v4.3.2 mengenali mode `ciTanpaAset` (aset < 50): jumlah aset split 182 tidak diperiksa di CI, semua guard sumber tetap jalan (versi sinkron, saveLayer panggilan 0, fxOrphan413, mesin v4.3.2, WebView/Tailwind ditolak, nama aset terlarang). Lokal split/combined tetap diperiksa ketat seperti sebelumnya. Disimulasikan dari checkout bersih: pemeriksa OK (aset=1, ciTanpaAset=True), tes 935/0 gagal.

## v4.3.2 (254) — teknologi mesin Kawan E9 di belakang layar, tampilan tetap
Wahyu: semua teknologi Kawan E9 yang layak dimasukkan, di belakang layar, tidak mengubah tampilan. Basis v4.3.1. Yang masuk sebagai konsep native Java (tanpa WebView/Tailwind/PWA): pemeriksa otomatis `tools/check-432.py` dijalankan build-apk.sh sebelum tes (versi sinkron, saveLayer panggilan 0, fxOrphan413 ada, WebView/Tailwind ditolak, split Korea tepat 182 aset + SCENE_LOCK=1 + tanpa Mercusuar/cloud/ambiences/KR2/Japan di nama aset); cache HTTP aux berversi skema 2 + timestamp + cadangan offline maks 7 hari + timeout adaptif power-save 4 dtk (normal tetap 6 dtk, provider fallback/circuit breaker lama tetap); kalender libur Korea berikutnya `nextKoreaHoliday432` dari kalender astronomis yang sudah ada (tanpa tabel kedaluwarsa); governor partikel hujan/salju dengan faktor saver persis rumus lama + reduced-motion sistem (animator duration scale 0) dibaca 1x/detik; safe-area inset status/nav/cutout hanya menambah padding menu; pencarian saklar diagnostik token label/grup/key. Widget cuaca/libur yang sudah ada dipertahankan apa adanya (tidak mengubah tampilan widget/scene). Guard: aset split Korea 182, saveLayer 0, fxOrphan413 OFF, hemat baterai 30 fps rata + smooth tetap. APK uji Korea saja, tanpa rilis/commit/push, belum terbukti di HP Wahyu.

## Sinkron GitHub 2026-12-20 — v4.3.1 (253) ter-push
Atas perintah eksplisit Wahyu (20 Des 2026), keadaan terbaru v4.3.1 di-commit dan di-push ke `kawan-e9/sailfishlivewallpaper` branch `backup-v4.0.11`: seluruh perubahan kode + dokumen v4.0.57–v4.3.1 yang sebelumnya hanya lokal (17 file termodifikasi + 3 script generator `art-src/`). Yang TIDAK masuk GitHub: aset besar (`detail437/` ±40 MB, `detail445/` ±122 MB, dan aset gambar lain yang memang tidak terlacak git — sumbernya ZIP Drive/lokal), keystore, password, APK, dan ZIP. Jadi clone GitHub saja tidak cukup untuk build; aset harus dipulihkan dari ZIP Drive sesuai ASSETS-MANIFEST.txt, toolchain JDK 17 + build-tools 35, `build-apk.sh`. Keadaan aplikasi: split Korea terkunci (SCENE_LOCK=1), 182 aset di APK uji, 0 mercusuar/cloud/ambiences/KR2/Japan di APK, saveLayer=0, fxOrphan413 OFF, presentasi 30 fps rata hemat baterai tanpa judder, balon interaktif 15.00–16.00, kincir besar di kanan/kecil di kiri. Rilis final tetap ditahan sampai Wahyu memerintahkan dan memverifikasi di HP; v4.3.1 belum terbukti di HP Wahyu. Catatan "tanpa commit/push" di entri-entri lama di bawah berlaku saat entri itu ditulis, sebelum sinkron ini.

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

## v4.1.3 (235) audit keras Korea
Mugunghwa+windsock dibuang. Toggle yatim Korea: ambienceMode/Night/Glow, cloudPlate437, genusPlate445, mercusuar, mercusuarBeam disembunyikan+dipaksa OFF. Split Korea strip aset mercusuar/cloud + drawable launcher Mercusuar.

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

## v4.0.93 (225) — gunung Bukhansan interaktif
- Wahyu: kaya Bukhansan, ada siluet, kena sinar matahari warna mengikuti pohon, interaktif, buat ulang semua. KR.png 1440x3200 siluet granit kubah Baegundae/Insubong/Mangyeongdae + lereng pinus/jalur/kuil/benteng transparan; KR-lamps.png 2160x4800 pixel-aligned. Renderer strip siluet SRC_IN cahaya azimuth matahari/bulan, warna pohon/musim, cuaca meredupkan, sentuh denyut hangat. Layer lain/aturan keras utuh. APK uji Korea ZIP saja.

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

# Living Geographic Ambience v4.0.73 — saklar dekat pratinjau (APK uji Korea)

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

## v4.0.52 — kotak langit/meteor/HUD (APK final atas perintah Wahyu)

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


# Handover Living Geographic Ambience v4.0.51

Dokumen ini diperbarui 2026-12-19 KST atas permintaan Wahyu untuk
serah-terima pengembangan. Baca dokumen ini dulu, lalu `README.md`
(riwayat per versi sangat detail), `BACKUP-GITHUB.md`,
`DATA-SOURCES.md`/`DATA_SOURCES.md`, dan `ASSETS-MANIFEST.txt`.

## Keadaan terakhir

- Aplikasi: **Living Geographic Ambience**, live wallpaper Android
  Java murni + Canvas, pemakaian pribadi Wahyu (bukan Play Store).
  Nama lama Sailfish tidak lagi dipakai sebagai nama tampil sejak
  v4.0.29.
- Versi terakhir: **v4.0.51, versionCode 182, versionName 4.0.51**,
  minSdk 26, targetSdk 34. APK/ZIP dibuat 2026-12-19 atas perintah
  + persetujuan build eksplisit Wahyu; README/CHANGELOG/index/
  HANDOVER diperbarui dan diunggah ke GitHub atas perintahnya.
- ZIP v4.0.51: **219.770.810 byte** (~210 MiB), SHA256
  `0ce9521a059a7792b96f4bb381d8d8232aa2534aab40d8debc0982e50579ded5`.
  Isi 127 file: APK + README + CHANGELOG + 123 preview +
  `SHA256SUMS.txt` (126 entri, semua cocok).
- APK v4.0.51: **193.196.948 byte**, SHA256
  `7083125df01fb1fcab61e91c675f9d5abe44c75953556651855ae4ded8f7e773`.
- ZIP v4.0.49 sebelumnya: 786.551.092 byte, SHA256
  `226b687b76e569491baf6da73fa9a6ea4e15532ffc203d10a3918e9e770dcb70`.
- Package APK yang dikirim berdampingan:
  `id.wahyu.sailfishwallpaper.test`, label “Living Geographic
  Ambience” tanpa Tes/Test. Package internal source tetap
  `id.wahyu.sailfishwallpaper`; salinan build mengganti package
  manifest menjadi `.test` dengan `--custom-package` kelas asli.
  Tujuannya menimpa instalasi tes sebelumnya tanpa menyentuh
  v4.0.11 lama. Final package asli masih ditahan sampai Wahyu
  eksplisit meminta final.
- Sertifikat APK berdampingan SHA-256:
  `6a0b7b6da99eb84b4fe3aa4859c36ae97ab0a1842daefd765cdb55b5d405553f`.
  Keystore/password tidak pernah masuk GitHub/chat dan jangan diminta.
- Uji otomatis terakhir: **864 pemeriksaan, 0 gagal**
  (`tests/LiveLogicTest.java`, otomatis di awal `build-apk.sh`).
  Compile semua Java platform-35 COMPILE_OK. Aset **361/361 cocok**
  manifest, total **192.412.490 byte** (dikecilkan di v4.0.50,
  plate langit q95 di v4.0.51; aset asli v4.0.49 utuh di
  `rollback-v4049-assets` lokal Wahyu/Muse, tidak di GitHub).
- Repo publik: `kawan-e9/sailfishlivewallpaper`
  (https://github.com/kawan-e9/sailfishlivewallpaper).
- Branch source terbaru: **`backup-v4.0.11`** (nama branch lama
  dipertahankan). Snapshot handover ini mengunggah file teks terbaru
  v4.0.51 ke branch itu atas perintah Wahyu 2026-12-19. `main` masih
  source lama + landing GitHub Pages; jangan build dari `main` dan
  jangan push/merge ke `main` tanpa perintah baru Wahyu.

## Dua lanskap saja — Jepang sudah dihapus

Atas perintah Wahyu 2026-12-19 (jarang ke Jepang), **semua scene,
tanggalan, dan hal berhubungan Jepang dihapus total di v4.0.48**
dan masuk APK v4.0.49. Jangan kembalikan tanpa perintah baru.

Tersisa:

1. **Korea** — Seoul/Namsan, apartemen full kaca, gunung vektor
   3 lapis lima puncak 일월오봉도 tanpa outline, dermaga + jalur
   granit S, dahan sakura kiri atas + magpie sprite lama, empat
   musim, kalender Korea Solar+Lunar, hari libur Korea, windsock di
   atas gunung di atas apartemen nomor 3, semua pesawat Korea di
   belakang Namsan.
2. **Mercusuar Indonesia** — pesisir tropis, rumah masa kecil teras
   teplok + petromaks + lampu badai, sorot berputar, bendera Merah
   Putih + windsock mengikuti angin, musim hujan Nov–Apr/kemarau
   Mei–Okt apa pun lintang HP, kalender Masehi+Hijriyah dan 21 hari
   libur Indonesia, chip hari besar Indonesia di panel.

Negara lain jatuh ke Mercusuar. Migrasi lama: kunci `JP` dan
koordinat Jepang jatuh ke GPS asli/Mercusuar, snapshot lama
`countryKey=JP` dibaca `OTHER`, baris `kasagumo=` lama diabaikan,
chip cuaca lama tidak menghidupkan Jepang. 162 aset Jepang
(207.880.114 byte) dibuang; aset turun 523 file/967.391.171 byte
menjadi 361 file/759.507.653 byte.

## Perubahan terbaru v4.0.45–v4.0.51

- **v4.0.45 (176)** ekspansi vektor terukur menuju 1 GB:
  +340 plate `detail445` 2160×4800 WebP lossless transparan
  (jam 144, cuaca 24, angin 12, event 24, dekad fenologi 108,
  fase bulan 8, genus awan 20), digambar perintah vektor, bukan
  rendering model dan bukan padding. Total saat itu 523 file /
  967.391.171 byte. ZIP 990.908.025 byte terkirim, tidak di-push
  saat itu atas perintah Wahyu.
- **v4.0.46 (177)** horizon warna berbeda diperbaiki: haze puncak
  gunung profil lonceng alpha nol di tepi, diklip mask siluet M0,
  tidak menimpa langit di atas horizon. Masuk APK v4.0.47.
- **v4.0.47 (178)** flicker/dim/freeze/smooth/penghemat baterai:
  decode plate/sprite/lampu async + fade-in 700 ms, cache
  26 plate/52 MiB (saver 20/40 MiB, evict tanpa recycle),
  hysteresis angin/genus, saver dihaluskan + tier kualitas,
  frame saver minimum 30 fps (tidak pernah 15), trim tanpa
  recycle, sapuan gelap frame gagal dibuang, panel membaca
  `isPowerSaveMode`. ZIP 972.535.604 byte terkirim, tidak di-push
  saat itu.
- **v4.0.48 (179)** hapus Jepang total (lihat di atas). APK
  tersendiri tidak dibuat; masuk v4.0.49.
- **v4.0.50 (181)** aset dikecilkan 759.507.653 -> 186.315.132
  byte (361 file tetap, plate 1080 q83/q88, kualitas tampil sama
  karena decode HP 400-512px) + anti flicker/dim: 30 fps rata,
  fade plate sekali, decode async 2 thread, cache LRU 32.
  APK tersendiri tidak dibuat; masuk v4.0.51.
- **v4.0.51 (182)** langit gradien Opsi C + pesawat 60 fps aman:
  38 plate langit 1080 q95 alpha_quality 100 dari asli 2160
  lossless (total aset 192.412.490 byte, APK ~193 MB), gradasi
  129 stop + deband, kunci cache langit lengkap; mode 60 fps
  naik hanya bila draw EMA < 7 ms berkelanjutan + saver rendah
  + thermal aman, turun halus ke 30 fps rata saat battery
  saver/thermal/frame-drop tanpa judder/dim; timing pesawat
  terpisah dt ter-clamp <= 0,05 dtk, tetap di belakang Namsan.
  ZIP 219.770.810 byte dibuat atas perintah Wahyu.
- **v4.0.49 (180)** semu kotak langit + hapus API key:
  clip keras plate `clipOutRect`/`clipRect` dibuang, mask feather
  smoothstep `plateMask449`/`featherRect449` dibakar ke alpha plate
  sekali saat decode async; plate langit/awan feather semua tepi;
  crossfade bucket memakai bounds/blend/mask identik; tanpa
  saveLayer baru. Fitur API key opsional dihapus total (kartu panel,
  adapter Visual Crossing/Tomorrow.io/WeatherAPI.com/AccuWeather/
  AirLabs/AviationStack, URL proxy, konverter, tesnya); key/proxy
  lama di prefs dibersihkan sekali saat panel dibuka.

## Yang tidak ada di GitHub

Snapshot GitHub hanya menerima teks UTF-8 (maks 16 MiB), jadi branch
ini tidak berisi:

1. **361 aset biner** total 192.412.490 byte: plate
   `detail437/`+`detail445/` 1080×2400 WebP transparan (daratan
   q88, 38 plate langit q95), ambience q90, landscape/foreground
   1440×3200 PNG, sprite. Semua tercatat
   path + ukuran + SHA256 di `ASSETS-MANIFEST.txt`. Untuk build
   ulang persis, pulihkan `assets/` dari APK/ZIP v4.0.51 yang
   dipegang Wahyu, lalu cocokkan manifest 361/361. Jangan render
   ulang/mengganti aset sembarangan; plate benar-benar dirender
   renderer dan dipilih dari data asli (jam/cuaca/angin/event/
   dekad/fase bulan/genus awan), decode on-demand 400-512px,
   cache LRU, bukan padding.
2. **Keystore + password** — tidak pernah di-push. Tanpa keystore
   persisten yang sama, APK baru tidak bisa menimpa instalasi
   berdampingan Wahyu; perlu uninstall sekali dan Play Protect
   mungkin memperingatkan developer belum dikenal.
3. APK/ZIP hasil build, preview, folder build/dist, dan salinan
   build lokal.

## Mesin live dan sumber data

Semua sumber gratis **tanpa API key** sejak v4.0.49:

- Cuaca: Open-Meteo → MET Norway → NOAA/NWS (AS) → cache+offline.
- Pesawat: OpenSky → adsb.fi → cache segar. Callsign per scene;
  JAL tidak muncul di Mercusuar.
- ISS/Tiangong/Hubble/Starlink train data asli bila segar; tanpa
  data segar tidak digambar sebagai satelit asli.
- Astronomi offline NOAA/Meeus: azimuth/elevasi matahari-bulan asli,
  fase bulan, planet, bintang sidereal, Bima Sakti, hujan meteor
  tanggal puncak, gerhana bulan satu bulan tembaga.
- Kalender offline Solar+Lunar resolver, tier MAJOR/MINOR, status
  EXACT_HOLIDAY/WINDOW_TRANSITION/NORMAL_DAY, priority, crossfade,
  mutual exclusion: satu tema hari besar aktif, anti-numpuk.
- Panel simulasi + 10 varian widget interaktif. Simulasi hanya
  pratinjau aplikasi; wallpaper terpasang selalu data asli.
- Render hardware canvas, thread khusus, pacing adaptif, 0 fps
  layar mati, deltaTime ter-clamp, save/restore berpasangan, tanpa
  saveLayer berlapis di onDraw (satu saveLayer hari libur lama
  tetap, tidak berlapis dan bukan jalur plate/langit).

## Keputusan Wahyu yang tidak boleh dilanggar

- **Aturan APK:** jangan buat APK/ZIP sebelum Wahyu eksplisit
  menyuruh buat APK. Preview hemat data dulu, tunggu koreksi
  bertanda/bernomor atau ok; bila ok, simpan perubahan saja karena
  ia akan menambah perbaikan. Push GitHub juga hanya atas perintah.
- Bahasa Indonesia informal; penjelasan detail dengan istilah teknis
  sederhana. Jangan minta Wahyu menulis prompt panjang lagi.
- Elemen harus menyatu cahaya/lanskap, interaktif mengikuti data
  asli, bukan tempelan. Bila tambalan aneh/kaku/hambar, hapus lalu
  desain ulang dari nol menyatu; bila jelek, kembali versi sebelum.
  Jangan mengganti bagian yang sudah Wahyu bilang cocok/ok.
- Jangan kembalikan: Jepang, API key/proxy, aurora, pasang surut,
  parallax/efek sentuh, Super Wallpaper Xiaomi, sensor cahaya,
  kartu info wallpaper, lingkaran keras/genangan cermin, kupu-kupu
  siang, gereja/salib merah, hanok, salju ranting sakura, balkon/AC
  apartemen, overlay gunung polos/outline gunung, kabut kotak saat
  cerah, lampion Tahun Baru Korea, lampu warna-warni jalur/Namsan
  (amber satu warna; AQI hanya grid jendela dek), lapisan gambar
  model Mercusuar v4.0.33 (`merc433`).
- Matahari dan bulan menyatu langit sebagai gradasi bergerak tanpa
  tepi keras; tidak pernah bertumpuk; bulan siang/senja tipis boleh.
- Semua pesawat Korea di belakang Namsan (utama/kedua/ketiga,
  contrail, callsign, heli, jet Gwangbokjeol), tertutup menara.
- Magpie desain sprite lama dipertahankan, gerakannya sudah
  disempurnakan; ranting satu pivot, puncak semi/panas/gugur lebat,
  goyang pelan. Barisan bendera/lampion dobel adalah keputusan
  Wahyu sendiri. Bendera berkibar angin asli, setengah tiang Korea
  hanya Hyeonchungil 6 Juni, Mercusuar Hari Pahlawan.
- Kembang api Korea hanya 31 Des 23.00–1 Jan 01.00, puncak 00.00;
  countdown drone 23:59:50 lalu 새해 복 많이 받으세요 [tahun]년.
  Drone Gwangbokjeol 20.00–22.00, jet bendera 10.00–10.02.
- Mercusuar halus tidak kaku/hambar, rumah teplok+petromaks tetap,
  Nyepi semua lampu buatan padam dan sorot redup sangat lembut.
- Aset/file maksimal 1 GB tidak masalah asal vektor kepakai, halus,
  tidak jomplang/tempelan; sisa tidak diisi padding/upscale kosong.
  Perkaya aset = vektor, bukan rendering model. Sesudah v4.0.49
  terasa flicker/dim karena file gede, Wahyu memilih arah
  150-200 MB kualitas tampil dipertahankan (v4.0.50-51, ~193 MB);
  jangan gembungkan lagi tanpa perintah baru.

## Cara melanjutkan

1. Ambil branch `backup-v4.0.11`; pulihkan aset dari APK/ZIP
   v4.0.51 dan verifikasi `ASSETS-MANIFEST.txt` 361/361.
2. Toolchain: Temurin JDK 17, Android build-tools 35, platform
   android-35. `build-apk.sh` membaca `TOOLCHAIN_ROOT` (default
   `~/workspace/.build-kawan` dengan `jdk/`, `bt/android-15/`,
   `plat/android-35/android.jar`).
3. Revisi apa pun naikkan versionCode di atas 182 dan samakan
   versionName, judul panel, nama output, README, manifest aset,
   penjaga versi build script. Semua nama komponen manifest harus
   lengkap (komponen relatif pernah menyebabkan crash v4.0.32);
   launchable activity harus
   `id.wahyu.sailfishwallpaper.MainActivity`.
4. Preview dulu; APK hanya atas perintah eksplisit Wahyu +
   persetujuan build repo lokal. ZIP pola: APK + README changelog
   ditambah/diperbaiki/dibuang + preview + `SHA256SUMS.txt`.
   Laporkan ukuran + SHA256, ingatkan unduh besar saat Wi-Fi,
   baterai Tanpa batas/background OriginOS, Play Protect wajar.

## Belum terbukti di HP / langkah berikutnya

Preview adalah komposit replika rumus/plate asli, bukan screenshot
HP. Menunggu hasil cek HP Wahyu untuk v4.0.51, terutama:
flicker/dim/freeze sesudah beberapa menit + penghemat baterai
vivo/OriginOS dan Samsung hidup, rasa 60 fps dan turunnya ke
30 fps, semu kotak/banding langit hilang (siang/berawan/malam
bulan/scrub), aplikasi tidak mental/crash, Jepang benar-benar
hilang dan switch Korea↔Mercusuar mulus, kartu API key hilang,
horizon menyatu, gunung 4 musim, pesawat tertutup Namsan dan
halus saat jam berganti, bendera bersih, meteor sparkle, HUD
bawah, magpie lama, Mercusuar tropis tanpa JAL, chip hari
besar Indonesia, widget 10 varian.

Belum dikerjakan: countdown drone Tahun Baru Bahasa Indonesia dan
drone 17 Agustus Mercusuar. Final package asli tetap ditahan.


## v4.0.74 (206) — KR.png/KR-lamps lama dibuang
Artefak lama landscapes/KR.png + KR-lamps.png tidak lagi di-prewarm/digambar; lanskap Korea vektor/plate sekarang. Panel 80 saklar dekat pratinjau dipertahankan. APK uji Korea saja, menunggu cek HP Wahyu.

## v4.0.75 (207) — fondasi langit satu bitmap cache
Temuan Wahyu: hanya Gradien langit dasar ON pita tetap kelihatan. Fondasi (gradien+zenith+haze+antisolar+krepuskular) dikomposit float satu bitmap cache 256x768 dither stochastic hash tak berkorelasi baris, semua cuaca/jam, per frame 1 drawBitmap. Veil super-sky 129 stop. Panel saklar tetap. APK uji Korea saja.

## v4.0.77 (208) — gerbang lanskap dasar dipisah
Temuan Wahyu: saklar Lanskap dasar OFF membuat gunung/apartemen/Namsan hilang, jendela melayang. Gerbang fgBase dipisah: cache gunung, apartemen, Namsan, menara, foreground masing-masing saklarnya sendiri; lanskap dasar hanya plate dasarnya. KR.png/KR-lamps DIEDIT (biru malam menyatu, tepi feather, lampu hangat lembut selaras apartemen) dan dipakai lagi. Default semua ON tampilan sama. Panel saklar tetap. APK uji Korea saja.

## v4.0.78 (210) — polish minimal + verifikasi akhir
Feather tepi kiri cache gunung, tint puncak malam dinetralkan, scrim bawah landai. APK uji Korea saja, tanpa rilis/commit/push.

## v4.0.79 (211) — Mode Pengembang/Analisis
Saklar + semua tombol fungsi dipertahankan di balik tombol Mode Pengembang/Analisis dekat pratinjau, default OFF (prefs dev479_mode): OFF kartu Diagnostik + FPS GONE, ON VISIBLE. APK uji Korea saja, tanpa rilis/commit/push.

## v4.0.80 (212) — KR.png gaya sekarang
Temuan Wahyu "Hayo kok masih ada": hanya Lanskap dasar KR.png + Cahaya bulan ON, gunung biru gaya lama masih kelihatan. Isi KR.png di sumber assets/landscapes/ diganti total: komposit plate detail445 korea-hour22 + detail437 korea-winter (mid+fg) gaya sekarang, alpha 62% agar tidak dobel gelap, langit transparan bersih (alpha 0 v<0,58, feather 0,58-0,66), tanpa gunung biru lama; gunung/apartemen/Namsan tetap vektor sekarang. KR-lamps dibuat ulang dari piksel hangat komposit yang sama, glow lembut. Mode Pengembang tetap, guard utuh. APK uji Korea saja, tanpa rilis/commit/push.

## v4.0.81 (213) — gunung vektor/cache desain ulang
Temuan Wahyu: hanya Cache gunung+gunung vektor ON, gunung biru gaya lama, atas/bawah sisa tidak bersih. Palet dingin slate-teal gelap selaras plate malam, faset/salju dilembutkan blur+alpha, fade bawah lebar 0,635-0,718 smoothstep, feather atas 0,485-0,515 dan tepi kiri+kanan 0,02w, tanpa sisa kotak. Mask/crop plate + magpie utuh, Mode Pengembang tetap, guard utuh. APK uji Korea saja, tanpa rilis/commit/push.

## v4.0.82 (214) — cache gunung + gunung vektor Korea DIHAPUS TOTAL
Temuan Wahyu "Masih ada. Kenapa kamu gak hapus?": gunung biru + tepi bawah cache masih ada. Cache gunung dan gunung vektor Korea dihapus total dari renderer (drawKoreaMountains443/buildMountainLayers443/drawKoreaMountainLight443, konstanta MTN_*, helper LiveLogic gunung, saklar mountainCache), bukan desain ulang. Lanskap gunung dari plate detail437/445 + KR baru saja. Kabut gunung (efek cuaca) tetap. Mode Pengembang tetap, guard utuh. APK uji Korea saja, tanpa rilis/commit/push.

## v4.0.83 (215) — gunung bersih dikembalikan
Wahyu sedih gunung dihapus total: cache gunung + gunung vektor Korea dikembalikan bersih menyatu gaya sekarang, palet slate gelap, feather semua tepi (atas blur tipis, dasar/kiri/kanan mask DST_OUT), tanpa sisa kotak dan tanpa biru terang lama. Saklar mountainCache kembali, Mode Pengembang tetap tampil di bawah pratinjau. APK uji Korea saja, tanpa rilis/commit/push.
