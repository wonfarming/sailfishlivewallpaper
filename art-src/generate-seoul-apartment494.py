#!/usr/bin/env python3
# v4.0.94 background apartemen Seoul + Bukhansan lebih bagus:
# siluet granit bergelombang berlapis atmosfer, strata kontur
# mengalir, lereng pinus, benteng Seoul, apartemen Seoul di
# depan, Namsan kanan (vektor renderer). KR 1440x3200 langit
# transparan; KR-lamps 2160x4800 pixel-aligned jendela/lampu.
import math, random
import numpy as np
from PIL import Image, ImageDraw, ImageFilter

W,H=1440,3200; S=2; w,h=W*S,H*S
rng=random.Random(494)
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
mid=pines(mid,ys_mid,2600,[(18,48,44),(28,66,56),(40,84,66)],ymax=2820)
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
near=pines(near,ys_near,3200,[(10,36,32),(16,50,42),(24,64,50)],ymax=3180,size=(9,20))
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

# grain halus hanya di lanskap
arr=np.array(canvas).astype(np.int16)
noise=np.random.default_rng(494).normal(0,4.5,(H,W,1))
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
