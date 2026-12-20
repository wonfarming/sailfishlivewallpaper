#!/usr/bin/env python3
"""Pemeriksa otomatis v4.3.2 (konsep CI Kawan E9).

Gagal cepat sebelum build panjang bila guard belakang layar
mundur: versi tidak sinkron, saveLayer muncul lagi,
fxOrphan413 hilang, WebView/Tailwind masuk, atau split
Korea tidak tepat 182 aset. Repo gabungan (ada aset
Mercusuar) hanya diperiksa guard sumbernya; split Korea
diperiksa jumlah aset + ketiadaan Mercusuar/cloud/
ambiences/KR2/Japan pada nama aset.
"""
import pathlib, re, sys
root = pathlib.Path(sys.argv[1] if len(sys.argv) > 1 else '.').resolve()
errors = []
def read(rel):
    p = root / rel
    return p.read_text(errors='ignore') if p.exists() else ''
build = read('build-apk.sh')
main = read('app/src/main/java/id/wahyu/sailfishwallpaper/MainActivity.java')
logic = read('app/src/main/java/id/wahyu/sailfishwallpaper/LiveLogic.java')
java_files = list((root/'app/src/main/java').rglob('*.java'))
java_all = '\n'.join(p.read_text(errors='ignore') for p in java_files)
if '--version-code 254' not in build or '--version-name "4.3.2"' not in build:
    errors.append('versi build-apk.sh bukan 254/4.3.2')
if 'v4.3.2' not in main:
    errors.append('label MainActivity bukan v4.3.2')
# panggilan saveLayer, bukan kata di komentar
code_no_comments = re.sub(r'//.*', '', java_all)
code_no_comments = re.sub(r'/\*.*?\*/', '', code_no_comments, flags=re.S)
if re.search(r'\.saveLayer\s*\(', code_no_comments):
    errors.append('saveLayer panggilan ditemukan (guard 0)')
if 'fxOrphan413' not in logic:
    errors.append('fxOrphan413 hilang')
if 'CACHE_SCHEMA_432' not in logic or 'particleCount432' not in logic:
    errors.append('mesin v4.3.2 belum lengkap')
if re.search(r'android\.webkit\.WebView|tailwind', java_all, re.I):
    errors.append('WebView/Tailwind tidak boleh masuk wallpaper')
assets = [p for p in (root/'app/src/main/assets').rglob('*') if p.is_file()]
names = [str(p.relative_to(root/'app/src/main/assets')).lower() for p in assets]
# Checkout GitHub/CI sengaja tanpa aset biner besar (hanya
# LICENSES.txt terlacak): jumlah aset split tidak bisa
# diperiksa di sana, guard sumber tetap jalan penuh.
# Lokal split/combined (aset ratusan) tetap diperiksa ketat.
ci_tanpa_aset = len(assets) < 50
is_split_korea = not ci_tanpa_aset and not any('mercusuar' in n for n in names)
if ci_tanpa_aset:
    bad = [n for n in names if any(x in n for x in
           ('mercusuar','cloud-','ambiences/','kr2','japan','tokyo'))]
    if bad:
        errors.append('aset terlarang di checkout CI: ' + ', '.join(bad[:8]))
if is_split_korea:
    if len(assets) != 182:
        errors.append(f'split Korea aset {len(assets)} != 182')
    bad = [n for n in names if any(x in n for x in
           ('mercusuar','cloud-','ambiences/','kr2','japan','tokyo'))]
    if bad:
        errors.append('aset terlarang di split Korea: ' + ', '.join(bad[:8]))
    flavor = read('app/src/main/java/id/wahyu/sailfishwallpaper/AppFlavor.java')
    if 'SCENE_LOCK=1' not in flavor:
        errors.append('split Korea SCENE_LOCK bukan 1')
if errors:
    print('GAGAL pemeriksa v4.3.2:', file=sys.stderr)
    for e in errors: print('-', e, file=sys.stderr)
    sys.exit(1)
print(f'Pemeriksa v4.3.2 OK (aset={len(assets)}, splitKorea={is_split_korea}, ciTanpaAset={ci_tanpa_aset})')
