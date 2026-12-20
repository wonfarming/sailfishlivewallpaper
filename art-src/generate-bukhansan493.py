#!/usr/bin/env python3
"""v4.0.93 Bukhansan: siluet granit khas (kubah Baegundae/Insubong/
Mangyeongdae), lereng pinus, jalur meliuk, kuil, benteng.
KR.png 1440x3200 transparan; KR-lamps.png 2160x4800 pixel-aligned."""
import math, random
from PIL import Image, ImageDraw, ImageFilter
import numpy as np
random.seed(493); np.random.seed(493)
W,H=1440,3200
img=Image.new('RGBA',(W,H),(0,0,0,0)); d=ImageDraw.Draw(img,'RGBA')

def smooth_pts(pts,sub=14):
    # Catmull-Rom -> kurva meliuk organik
    p=[pts[0]]+pts+[pts[-1]]; out=[]
    for i in range(1,len(p)-2):
        for j in range(sub):
            t=j/sub; t2,t3=t*t,t*t*t
            out.append(tuple(0.5*((2*p[i][k])+(-p[i-1][k]+p[i+1][k])*t+
                (2*p[i-1][k]-5*p[i][k]+4*p[i+1][k]-p[i+2][k])*t2+
                (-p[i-1][k]+3*p[i][k]-3*p[i+1][k]+p[i+2][k])*t3) for k in (0,1)))
    out.append(pts[-1]); return out

def ridge(pts,base,col):
    sp=smooth_pts(pts); d.polygon(sp+[(W+80,base),(-80,base)],fill=col); return sp

def lerp(a,b,t): return tuple(int(a[i]+(b[i]-a[i])*t) for i in range(3))+(255,)
def vgrad(mask_pts,top,bot,base):
    m=Image.new('L',(W,H),0); md=ImageDraw.Draw(m)
    md.polygon(smooth_pts(mask_pts)+[(W+80,base),(-80,base)],fill=255)
    ys=[p[1] for p in mask_pts]; y0,y1=min(ys),base
    arr=np.zeros((H,W,4),dtype=np.uint8)
    for y in range(int(y0),int(y1)):
        t=max(0,min(1,(y-y0)/max(1,y1-y0))); arr[y,:,:3]=lerp(top,bot,t)[:3]; arr[y,:,3]=255
    layer=Image.fromarray(arr,'RGBA'); img.paste(layer,(0,0),m)

# --- lapis belakang: punggungan jauh berkabut ---
back=[(-80,2050),(150,1900),(360,1980),(560,1810),(760,1930),(980,1780),(1180,1900),(1360,1840),(1520,1960)]
vgrad(back,(126,154,166),(84,116,126),3200)
# --- kubah granit Bukhansan (tiga puncak) ---
# Insubong kiri, Baegundae tengah tertinggi, Mangyeongdae kanan
granite=[(-80,2320),(90,2140),(210,1960),(330,1845),(430,1885),(520,2010),
         (610,1880),(700,1720),(790,1648),(880,1715),(955,1885),(1030,1800),
         (1120,1710),(1210,1785),(1300,1960),(1400,2070),(1520,2180)]
vgrad(granite,(150,166,172),(92,112,118),3200)
sp=smooth_pts(granite)
# faset granit: bidang miring terang/gelap mengikuti kubah + garis slab vertikal
for i in range(46):
    x=random.uniform(0,W); top_y=None
    for px,py in sp:
        if abs(px-x)<14: top_y=py; break
    if top_y is None: continue
    ln=random.uniform(180,560); wd=random.uniform(26,110); lean=random.uniform(-70,70)
    lit=random.random()<0.5
    col=(196,208,210,random.randint(34,78)) if lit else (52,72,82,random.randint(34,84))
    d.polygon([(x,top_y+8),(x+wd,top_y+30),(x+wd+lean,top_y+ln),(x+lean,top_y+ln-40)],fill=col)
for i in range(90):  # retakan slab granit
    x=random.uniform(20,W-20); top_y=min(sp,key=lambda p:abs(p[0]-x))[1]
    y=top_y+random.uniform(10,320); ln=random.uniform(60,300)
    d.line([(x,y),(x+random.uniform(-26,26),y+ln)],fill=(44,62,72,random.randint(50,110)),width=random.randint(2,4))
# sorot puncak (rim cahaya pucat di siluet)
d.line(sp,fill=(226,236,236,150),width=5)
# --- lereng pinus tengah ---
mid=[(-80,2520),(180,2330),(420,2420),(660,2280),(900,2400),(1140,2310),(1520,2460)]
vgrad(mid,(62,110,88),(34,76,58),3200)
# --- hutan depan ---
front=[(-80,2820),(240,2640),(560,2740),(880,2620),(1180,2720),(1520,2800)]
vgrad(front,(34,82,58),(16,48,36),3200)

def ridge_y(pts,x):
    sp=smooth_pts(pts); return min(sp,key=lambda p:abs(p[0]-x))[1]
def trees(pts,yoff,n,smin,smax,cols):
    for _ in range(n):
        x=random.uniform(-20,W+20); y=ridge_y(pts,x)+yoff+random.random()**1.6*620
        if y>H-30: continue
        s=random.uniform(smin,smax); c=random.choice(cols)
        d.ellipse([x-s,y-s*1.25,x+s,y+s*0.55],fill=c)
        d.polygon([(x-s*0.62,y+s*0.3),(x+s*0.62,y+s*0.3),(x,y-s*1.7)],fill=c)
trees(mid,26,900,10,30,[(38,96,66,235),(48,116,76,235),(28,78,54,235),(66,132,88,220)])
trees(front,20,1100,14,42,[(20,70,46,245),(28,88,56,245),(14,56,38,245),(40,104,66,235)])
trees(granite,300,420,8,22,[(52,104,78,210),(40,88,66,210),(70,124,90,200)])

# jalur pendakian meliuk (switchback) dari lembah ke puncak tengah
trail=[(180,3160),(420,3020),(300,2900),(560,2780),(470,2640),(720,2520),(640,2380),(820,2260),(760,2110),(860,1970),(815,1830),(800,1700)]
tp=smooth_pts(trail,20)
d.line(tp,fill=(196,182,150,235),width=17); d.line(tp,fill=(226,214,182,235),width=8)
# benteng Seoul di punggung kanan
wall=[(1030,1845),(1120,1760),(1210,1830),(1300,1990),(1385,2110)]
wp=smooth_pts(wall,16); d.line(wp,fill=(112,112,106,255),width=20); d.line(wp,fill=(150,150,140,255),width=9)
for x,y in wp[::9]: d.rectangle([x-9,y-24,x+9,y-4],fill=(128,128,118,255))
# kuil kecil di lembah kiri + paviliun
def temple(cx,cy,s):
    d.rectangle([cx-s,cy,cx+s,cy+s*0.75],fill=(236,226,204,255))
    d.polygon([(cx-s*1.35,cy),(cx+s*1.35,cy),(cx+s*0.8,cy-s*0.62),(cx-s*0.8,cy-s*0.62)],fill=(44,58,66,255))
    d.polygon([(cx-s*0.75,cy-s*0.62),(cx+s*0.75,cy-s*0.62),(cx,cy-s*1.15)],fill=(56,72,80,255))
    for dx in (-0.55,0,0.55): d.rectangle([cx+dx*s-9,cy+12,cx+dx*s+9,cy+s*0.55],fill=(92,64,44,255))
temple(255,2690,86); temple(1175,2580,58)
# pos puncak + antena
d.rectangle([772,1648,828,1696],fill=(70,84,92,255))
d.line([(800,1648),(800,1568)],fill=(70,84,92,255),width=7)
# kabut antar-lembah lembut
fog=Image.new('RGBA',(W,H),(0,0,0,0)); fd=ImageDraw.Draw(fog)
for cy,hh,a in [(2380,90,52),(2620,110,44),(2860,120,36)]:
    fd.ellipse([-260,cy-hh,W+260,cy+hh],fill=(214,228,230,a))
img.alpha_composite(fog.filter(ImageFilter.GaussianBlur(46)))
# grain halus hanya di lanskap
arr=np.array(img).astype(np.int16)
noise=np.random.randint(-7,8,(H,W,1)); m=arr[:,:,3:4]>0
arr[:,:,:3]=np.clip(arr[:,:,:3]+noise*m,0,255)
# langit bersih total + RGB nol di transparan
arr[arr[:,:,3]==0]=0
img=Image.fromarray(arr.astype(np.uint8),'RGBA')
img.save('app/src/main/assets/landscapes/KR.png',optimize=True)

# --- lamps 2160x4800 pixel-aligned (skala 1,5) ---
S=1.5; LW,LH=int(W*S),int(H*S)
lamps=Image.new('RGBA',(LW,LH),(0,0,0,0)); glow=Image.new('RGBA',(LW,LH),(0,0,0,0))
gd=ImageDraw.Draw(glow); ld=ImageDraw.Draw(lamps)
def lamp(x,y,r=7,col=(255,196,110)):
    x,y,r=x*S,y*S,r*S
    gd.ellipse([x-r*4.2,y-r*4.2,x+r*4.2,y+r*4.2],fill=col+(64,))
    ld.ellipse([x-r,y-r,x+r,y+r],fill=col+(255,))
    ld.ellipse([x-r*0.45,y-r*0.45,x+r*0.45,y+r*0.45],fill=(255,240,205,255))
for x,y in tp[::13]: lamp(x,y-16,7)
for x,y in wp[::11]: lamp(x,y-26,6,(255,214,140))
for cx,cy,s in [(255,2690,86),(1175,2580,58)]:
    for dx in (-0.55,0,0.55): lamp(cx+dx*s,cy+s*0.34,9)
    lamp(cx-s*1.15,cy-6,7); lamp(cx+s*1.15,cy-6,7)
lamp(800,1568,8,(255,84,72))          # beacon puncak
lamp(800,1672,8)
for _ in range(70):                    # lampu desa lembah
    x=random.uniform(40,W-40); y=random.uniform(2920,3140); lamp(x,y,random.uniform(4.5,7.5))
lamps.alpha_composite(glow.filter(ImageFilter.GaussianBlur(16)))
la=np.array(lamps); la[la[:,:,3]==0]=0
Image.fromarray(la,'RGBA').save('app/src/main/assets/landscapes/KR-lamps.png',optimize=True)
print('KR + KR-lamps Bukhansan v4.0.93 selesai')
