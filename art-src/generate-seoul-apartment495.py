#!/usr/bin/env python3
# v4.0.95 background perdetail apartemen Seoul + Bukhansan lebih bagus:
# siluet granit bergelombang berlapis atmosfer, strata kontur
# mengalir, lereng pinus, benteng Seoul, apartemen Seoul di
# depan, Namsan kanan (vektor renderer). KR 1440x3200 langit
# transparan; KR-lamps 2160x4800 pixel-aligned jendela/lampu.
import math, random
import numpy as np
from PIL import Image, ImageDraw, ImageFilter

W,H=1440,3200; S=2; w,h=W*S,H*S
rng=random.Random(495)
img=Image.new('RGBA',(w,h),(0,0,0,0))
lamps=[]  # (x,y,r,color) koordinat KR 1440x3200

def ridge_y(x, base, domes, waves):
    y=base
    for cx,amp,sig in domes:
        y-=amp*math.exp(-((x-cx)/sig)**2)
    for amp,per,ph in waves:
        y+=amp*math.sin(2*math.pi*x/per+ph)
    return y

def layer(base,domes,waves,top,bottom,alpha=255):
    """Lapisan punggungan gradien vertikal + mask."""
    xs=np.arange(W)
    ys=np.array([ridge_y(x/W,base,domes,waves) for x in xs])*H
    mask=np.zeros((H,W),np.uint8)
    yy=np.arange(H)[:,None]
    mask[yy>=ys[None,:]]=255
    t=np.clip((yy-ys.min())/(H-ys.min()),0,1)
    top=np.array(top,float); bottom=np.array(bottom,float)
    rgb=(top[None,None,:]*(1-t[...,None])+bottom[None,None,:]*t[...,None])
    out=np.zeros((H,W,4),np.uint8)
    out[...,:3]=rgb; out[...,3]=(mask*(alpha/255)).astype(np.uint8)
    return Image.fromarray(out,'RGBA'),ys

def strata(base_img,ys,color,n=26,step=34,alpha=46,width=5):
    ov=Image.new('RGBA',(W,H),(0,0,0,0)); d=ImageDraw.Draw(ov)
    for i in range(1,n+1):
        pts=[]
        for x in range(0,W,8):
            sway=14*math.sin(x/210+i*1.7)+8*math.sin(x/97+i)
            pts.append((x,ys[x]+i*step+sway))
        a=max(8,int(alpha*(1-i/(n+4))))
        d.line(pts,fill=color+(a,),width=width)
    ov=ov.filter(ImageFilter.GaussianBlur(3))
    # klip ke alpha lapisan dasar
    m=base_img.split()[3]
    ov.putalpha(Image.composite(ov.split()[3],Image.new('L',(W,H),0),m))
    return Image.alpha_composite(base_img,ov)

def pines(base_img,ys,n,cols,ymax=3050,size=(7,16)):
    ov=Image.new('RGBA',(W,H),(0,0,0,0)); d=ImageDraw.Draw(ov)
    for _ in range(n):
        x=rng.uniform(0,W); top=ys[int(min(W-1,x))]
        y=rng.uniform(top+30,ymax)
        if y<top+24: continue
        s=rng.uniform(*size)*(0.6+(y-top)/1400)
        c=rng.choice(cols); a=rng.randint(70,170)
        d.polygon([(x,y-s*2.2),(x-s,y),(x+s,y)],fill=c+(a,))
        d.line([(x,y),(x,y+s*0.5)],fill=c+(a,),width=2)
    m=base_img.split()[3]
    ov.putalpha(Image.composite(ov.split()[3],Image.new('L',(W,H),0),m))
    return Image.alpha_composite(base_img,ov)

# --- Bukhansan jauh: kubah granit + gelombang strata biru ---
far,ys_far=layer(0.615,
    [(0.30,0.105,0.13),(0.52,0.075,0.10),(0.72,0.09,0.11),(0.90,0.05,0.09)],
    [(0.012,0.55,0.4),(0.007,0.23,2.1)],
    (86,116,146),(38,66,96))
far=strata(far,ys_far,(170,205,230),n=30,step=30,alpha=52,width=6)
far=strata(far,ys_far,(24,44,74),n=22,step=44,alpha=40,width=9)
# faset granit lembut di kubah
ov=Image.new('RGBA',(W,H),(0,0,0,0)); d=ImageDraw.Draw(ov)
for cx,cy,rx,ry,col in [(430,1660,300,210,(190,215,235,54)),
                        (760,1760,240,170,(160,195,220,44)),
                        (1040,1700,260,190,(200,225,240,40)),
                        (560,1880,340,220,(30,55,85,50)),
                        (950,1920,320,210,(26,50,80,46))]:
    d.ellipse([cx-rx,cy-ry,cx+rx,cy+ry],fill=col)
ov=ov.filter(ImageFilter.GaussianBlur(46))
ov.putalpha(Image.composite(ov.split()[3],Image.new('L',(W,H),0),far.split()[3]))
far=Image.alpha_composite(far,ov)
canvas=far

# --- Punggungan tengah pinus + benteng Seoul ---
mid,ys_mid=layer(0.705,
    [(0.18,0.055,0.16),(0.55,0.045,0.18),(0.86,0.06,0.14)],
    [(0.010,0.48,1.2),(0.006,0.21,0.3)],
    (52,92,96),(24,54,58))
mid=strata(mid,ys_mid,(140,190,180),n=18,step=36,alpha=34,width=5)
mid=pines(mid,ys_mid,5200,[(18,48,44),(28,66,56),(40,84,66)],ymax=2820)
canvas=Image.alpha_composite(canvas,mid)
# benteng mengikuti punggungan tengah + lampu benteng
d=ImageDraw.Draw(canvas)
pts=[(x,ys_mid[x]+26+10*math.sin(x/180)) for x in range(0,W,10)]
d.line(pts,fill=(150,160,158,190),width=7)
for x in range(60,W,180):
    y=ys_mid[x]+26+10*math.sin(x/180)
    d.rectangle([x-16,y-30,x+16,y+4],fill=(70,84,88,235))
    d.polygon([(x-22,y-30),(x,y-52),(x+22,y-30)],fill=(44,58,64,255))
    lamps.append((x,y-34,7,(255,205,130)))
for x in range(30,W,64):
    y=ys_mid[x]+20+10*math.sin(x/180)
    lamps.append((x,y,4,(255,214,150)))

# jalur pendakian meliuk + lampu jalur + kuil kecil
trail=[]
for t in np.linspace(0,1,90):
    x=180+980*t+150*math.sin(t*9.0)
    y=2050+760*t
    trail.append((x,y))
d.line(trail,fill=(196,186,160,150),width=9)
for i,(x,y) in enumerate(trail[::6]):
    lamps.append((x,y-8,5,(255,208,140)))
tx,ty=1010,2260
d.rectangle([tx-52,ty,tx+52,ty+54],fill=(96,74,58,255))
d.polygon([(tx-72,ty),(tx,ty-44),(tx+72,ty)],fill=(52,44,48,255))
for dx in (-30,0,30): lamps.append((tx+dx,ty+26,7,(255,196,116)))

# --- Bukit dekat gelap ---
near,ys_near=layer(0.845,
    [(0.10,0.035,0.18),(0.92,0.045,0.16)],
    [(0.008,0.42,2.6)],
    (34,70,62),(14,38,36))
near=pines(near,ys_near,6200,[(10,36,32),(16,50,42),(24,64,50)],ymax=3180,size=(9,20))
canvas=Image.alpha_composite(canvas,near)

# --- Apartemen Seoul depan ---
d=ImageDraw.Draw(canvas)
buildings=[(28,2380,224,3200,(74,88,104)),(238,2290,448,3200,(84,98,114)),
           (462,2420,640,3200,(68,82,100)),(654,2330,858,3200,(90,104,118)),
           (872,2440,1044,3200,(72,86,102)),(1058,2360,1254,3200,(82,96,112)),
           (1268,2460,1428,3200,(66,80,98))]
for bi,(x0,y0,x1,y1,col) in enumerate(buildings):
    side=tuple(max(0,c-18) for c in col)
    d.rectangle([x0,y0,x1,y1],fill=col+(255,))
    d.polygon([(x1,y0),(x1+26,y0-20),(x1+26,y1),(x1,y1)],fill=side+(255,))
    d.rectangle([x0-6,y0-16,x1+32,y0],fill=tuple(max(0,c-26) for c in col)+(255,))
    d.rectangle([x0+18,y0-44,x0+64,y0-16],fill=side+(255,))  # kotak atap
    cols=max(3,(x1-x0)//34); rows=max(6,(y1-y0)//62)
    for r in range(rows):
        for cix in range(cols):
            wx=x0+16+cix*((x1-x0-24)/cols); wy=y0+34+r*((y1-y0-60)/rows)
            lit=rng.random()<0.46
            d.rectangle([wx,wy,wx+17,wy+24],
                        fill=(214,226,232,235) if not lit else (246,222,168,255))
            if lit:
                warm=rng.random()<0.78
                lamps.append((wx+8,wy+12,9,(255,206,128) if warm else (198,226,255)))
    lamps.append(((x0+x1)//2,y0-52,6,(255,90,80)))  # beacon atap
# pohon depan + jalan + lampu jalan
for _ in range(420):
    x=rng.uniform(0,W); y=rng.uniform(2920,3190); s=rng.uniform(16,42)
    d.ellipse([x-s,y-s,x+s,y+s*0.7],fill=rng.choice(
        [(12,40,36,235),(18,54,44,235),(24,66,50,225)]))
d.rectangle([0,3136,W,3200],fill=(26,34,42,255))
for x in range(70,W,150):
    d.line([(x,3136),(x,3066)],fill=(90,100,108,255),width=5)
    lamps.append((x,3060,10,(255,214,150)))


# --- v4.0.95 DETAIL: granit, benteng, fasad, jalan, pohon ---
d=ImageDraw.Draw(canvas,'RGBA')
# retakan + slab granit Bukhansan (garis pendek mengikuti lereng)
for _ in range(650):
    x=rng.uniform(0,W); top=ys_far[int(min(W-1,x))]; y=rng.uniform(top+20,2380)
    if y<top+16: continue
    ln=rng.uniform(18,86); ang=rng.uniform(-0.45,0.45)
    col=rng.choice([(165,195,218,26),(28,52,82,42),(125,165,192,22)])
    d.line([(x,y),(x+ln*math.cos(ang),y+ln*math.sin(ang)+ln*0.22)],fill=col,width=rng.randint(2,4))
# batu benteng: blok + celah + lumut
for x in range(8,W,26):
    y=ys_mid[x]+26+10*math.sin(x/180)
    d.rectangle([x,y-3,x+22,y+7],outline=(52,66,70,120),width=1)
    if rng.random()<0.4: d.ellipse([x+3,y+1,x+10,y+6],fill=(72,112,76,120))
# detail fasad tiap apartemen: balkon, railing, AC, tirai, pipa, panel
for bi,(x0,y0,x1,y1,col) in enumerate(buildings):
    # garis lantai + kolom vertikal
    for yy in range(y0+28,y1,62): d.line([(x0+4,yy),(x1-4,yy)],fill=(30,42,54,90),width=2)
    for xx in range(x0+28,x1,68): d.line([(xx,y0+8),(xx,y1-6)],fill=(34,48,60,70),width=2)
    # balkon berurutan sebagian lantai
    for r in range(1,14):
        by=y0+62*r+18
        if by>y1-40: break
        for bx in range(x0+12,x1-44,68):
            if rng.random()<0.28: continue
            d.rectangle([bx,by,bx+46,by+10],fill=(52,66,80,235))
            for rx in range(bx+3,bx+46,7): d.line([(rx,by-14),(rx,by)],fill=(150,166,176,170),width=2)
            d.line([(bx,by-14),(bx+46,by-14)],fill=(170,186,196,190),width=2)
            if rng.random()<0.55: # unit AC + kipas
                ax=bx+rng.randint(2,24); d.rectangle([ax,by-34,ax+20,by-16],fill=(178,188,194,245),outline=(90,104,114,255))
                d.ellipse([ax+4,by-31,ax+16,by-19],outline=(96,110,120,255),width=2)
            if rng.random()<0.35: # tanaman balkon
                for _ in range(7):
                    px=bx+rng.uniform(2,34); d.ellipse([px,by-rng.uniform(12,20),px+rng.uniform(7,13),by-2],fill=(34,86,58,210))
    # tirai/gorden acak di jendela + bingkai
    for _ in range(90):
        wx=rng.uniform(x0+12,x1-30); wy=rng.uniform(y0+30,y1-50)
        d.rectangle([wx,wy,wx+17,wy+24],outline=(38,52,64,150),width=1)
        if rng.random()<0.5: d.rectangle([wx+1,wy+1,wx+rng.uniform(5,10),wy+23],fill=rng.choice([(226,214,196,190),(170,196,214,180),(214,190,190,170)]))
    # atap: parapet, tangki air, antena, pipa, panel surya
    d.rectangle([x0-6,y0-16,x1+32,y0-8],fill=(188,198,204,90))
    tx=x0+rng.randint(70,max(80,x1-x0-70))
    d.rectangle([tx,y0-58,tx+42,y0-16],fill=(96,112,124,255)); d.ellipse([tx,y0-66,tx+42,y0-50],fill=(126,144,156,255))
    ax=x1-rng.randint(24,60); d.line([(ax,y0-16),(ax,y0-92)],fill=(60,72,82,255),width=3)
    for dy in (30,52,74): d.line([(ax-16,y0-dy),(ax+16,y0-dy)],fill=(60,72,82,220),width=2)
    lamps.append((ax,y0-96,5,(255,92,82)))
    for px in range(x0+18,x1-30,54): d.rectangle([px,y0-30,px+34,y0-17],fill=(42,76,108,235),outline=(120,170,205,180))
# jalan detail: marka, zebra cross, trotoar, mobil kecil, rambu
d.rectangle([0,3108,W,3138],fill=(96,104,108,255))
for x in range(0,W,34): d.rectangle([x,3108,x+18,3138],fill=(120,128,130,120))
for x in range(30,W,120): d.rectangle([x,3162,x+62,3170],fill=(232,226,196,220))
for zx in (210,760,1180):
    for i in range(6): d.rectangle([zx+i*26,3144,zx+i*26+15,3196],fill=(226,232,234,190))
for _ in range(16):
    x=rng.uniform(20,W-110); y=rng.choice([3148,3178]); c=rng.choice([(150,64,58),(64,96,140),(190,196,200),(52,60,70),(196,150,64)])
    d.rounded_rectangle([x,y,x+74,y+24],radius=8,fill=c+(255,)); d.rounded_rectangle([x+14,y-13,x+56,y+4],radius=7,fill=tuple(max(0,v-24) for v in c)+(255,))
    d.rectangle([x+19,y-9,x+34,y+1],fill=(190,220,235,255)); d.rectangle([x+39,y-9,x+52,y+1],fill=(190,220,235,255))
    for wx in (x+13,x+56): d.ellipse([wx,y+16,wx+15,y+31],fill=(18,22,28,255))
    lamps.append((x+72,y+10,5,(255,226,160))); lamps.append((x+2,y+10,4,(255,96,84)))
# pohon jalan detail: batang + kanopi berlapis + semak/batu foreground
for _ in range(150):
    x=rng.uniform(0,W); y=rng.uniform(2960,3120); s=rng.uniform(20,52)
    d.line([(x,y),(x+rng.uniform(-5,5),y-s)],fill=(44,36,30,255),width=5)
    for _ in range(9):
        cx=x+rng.uniform(-s,s); cy=y-s+rng.uniform(-s*0.5,s*0.35); r=rng.uniform(s*0.32,s*0.62)
        d.ellipse([cx-r,cy-r,cx+r,cy+r*0.78],fill=rng.choice([(16,54,44,232),(24,72,52,228),(34,90,60,220),(48,104,66,205)]))
for _ in range(500):
    x=rng.uniform(0,W); y=rng.uniform(3000,3196); s=rng.uniform(4,18)
    d.ellipse([x-s,y-s*0.5,x+s,y+s*0.5],fill=rng.choice([(24,66,50,220),(18,52,42,230),(110,118,116,190)]))
# jalur taman + bangku + lampu taman
path=[(x,3060+54*math.sin(x/190)+x*0.018) for x in range(0,W,12)]
d.line(path,fill=(172,158,132,210),width=16); d.line(path,fill=(202,190,162,190),width=7)
for x in range(80,W,170):
    y=3060+54*math.sin(x/190)+x*0.018
    d.line([(x,y-8),(x,y-58)],fill=(54,64,72,255),width=4); lamps.append((x,y-64,8,(255,216,152)))
    d.rectangle([x+24,y+8,x+74,y+16],fill=(104,78,56,255)); d.rectangle([x+24,y-6,x+74,y+2],fill=(122,92,64,255))

# grain halus hanya di lanskap
arr=np.array(canvas).astype(np.int16)
noise=np.random.default_rng(495).normal(0,4.5,(H,W,1))
m=(arr[...,3:4]>0)
arr[...,:3]=np.clip(arr[...,:3]+noise*m,0,255)
arr[arr[...,3]==0]=0
canvas=Image.fromarray(arr.astype(np.uint8),'RGBA')
canvas.save('KR.png')

# --- KR-lamps 2160x4800 pixel-aligned (skala 1.5) ---
LW,LH=2160,4800; k=LW/W
lamp=Image.new('RGBA',(LW,LH),(0,0,0,0)); dl=ImageDraw.Draw(lamp)
for x,y,r,col in lamps:
    cx,cy,rr=x*k,y*k,r*k
    for rad,a in [(rr*3.2,26),(rr*2.0,52),(rr*1.15,150),(rr*0.55,255)]:
        dl.ellipse([cx-rad,cy-rad,cx+rad,cy+rad],fill=col+(a,))
lamp=lamp.filter(ImageFilter.GaussianBlur(1.2))
la=np.array(lamp); la[la[...,3]==0]=0
Image.fromarray(la,'RGBA').save('KR-lamps.png')
print('lamps',len(lamps))
