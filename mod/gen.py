import re,random,math
from PIL import Image,ImageDraw
random.seed(3)
# boxes per part: (x,y,z,w,h,d,kind), y up, nose toward -z
P={'body':[],'tail1':[],'tail2':[],'tail3':[]}
piv={'body':0,'tail1':8,'tail2':20,'tail3':30}
par={'body':None,'tail1':'body','tail2':'tail1','tail3':'tail2'}
def c(p,*a):P[p].append(a)
c('body',-2,1,-19,4,2,8,'skin');c('body',-3,1,-11,6,3,8,'skin');c('body',-4,1,-3,8,4,11,'skin')
c('body',-12,2,-25,24,.1,31,'disc');c('body',-8,1.6,5,16,.1,9,'pelvic')
c('tail1',-3,1,8,6,3.5,12,'skin');c('tail2',-2,1.25,20,4,3,10,'skin');c('tail3',-1,1.5,30,2,2,7,'skin')
c('tail1',-.05,4.5,10,.1,7,9,'dorsal');c('tail2',-.05,4.25,21,.1,6,8,'dorsal')
c('tail3',-.05,-1,32,.1,11,13,'caudal')
def inside(pt,poly):
    x,y=pt;r=False
    for (a,b),(cx,d) in zip(poly,poly[1:]+poly[:1]):
        if (b>y)!=(d>y) and x<(cx-a)*(y-b)/(d-b)+a:r=not r
    return r
# outlines: disc and pelvics as (|x|,z), fins as (z along,height up) fractions of the plate
DISC=[(0,-25),(1.5,-24),(4,-15),(12,-4),(12,-1),(10,2),(5,4),(3,6),(0,6)]
PELV=[(0,5),(5,6),(8,11),(7,13),(4,11),(0,14)]
FIN=[(0,0),(.45,.9),(.62,1),(.85,.95),(.72,.55),(.95,0)]
CAUD=[(0,.28),(.55,.7),(.82,1),(1,.95),(.82,.5),(.78,.1),(.55,.05),(0,.12)]
def jit(col,a=5):
    j=random.randint(-a,a);return tuple(max(0,min(255,v+j)) for v in col)+(255,)
spots=[(random.uniform(1.5,8),random.uniform(-14,28)) for _ in range(20)]
def top(x,z):
    ax=abs(x)
    for sx,sz in spots:
        if (ax-sx)**2+(z-sz)**2<1.3:return (88,72,52)
    if ax<1.2:return (100,84,60)
    if ax>7 or (z<-13 and ax>1.5):return (176,154,114)
    return (128,108,76) if math.sin(x*1.3+z*.5)+math.sin(z*.8-x)>.3 else (142,121,86)
BELLY=(222,214,192)
def side(y,z):
    if y<2.2+.5*math.sin(z*.9):return BELLY
    return (108,90,62) if y>3.2 else (134,113,80)
TW=TH=128;tex=Image.new('RGBA',(TW,TH));u=v=row=0;boxes=[]
ceil=lambda q:max(1,math.ceil(q-.11))
for n,cs in P.items():
    for x,y,z,w,h,d,k in cs:
        W,H,D=ceil(w) if w>.5 else .1,ceil(h) if h>.5 else .1,ceil(d)
        fw=math.ceil(2*(D+W));fh=math.ceil(D+H)
        if u+fw>TW:u=0;v+=row;row=0
        faces={}
        def paint(name,x0,y0,cols,rows,fn):
            g=[]
            for i in range(cols):
                for j in range(rows):
                    col=fn(i+.5,j+.5)
                    if col:
                        col=jit(col);tex.putpixel((u+x0+i,v+y0+j),col);g.append((i,j,col))
            faces[name]=g
        wi,hi,di=ceil(W),ceil(H),D
        if k in('disc','pelvic'):
            poly=DISC if k=='disc' else PELV
            for nm,x0,under in (('top',D,False),('bot',D+wi,True)):
                def f(i,j,under=under):
                    X,Z=x+i,z+d-j
                    if not inside((abs(X),Z),poly):return None
                    if under:return (130,100,88) if 2<abs(X)<5 and -8<Z<0 and int(Z)%2 else BELLY
                    return top(X,Z)
                paint(nm,int(x0),0,wi,di,f)
        elif k in('dorsal','caudal'):
            poly=FIN if k=='dorsal' else CAUD
            for nm,x0,flip in (('left',0,True),('right',int(D+W) if W>=1 else D+1,False)):
                x0=0 if flip else math.floor(D+W)
                def f(i,j,flip=flip,x0=x0):
                    a=(d-i if flip else i)/d;b=1-j/h
                    if not inside((a,b),poly):return None
                    return (92,76,54) if b>.7 else (132,111,78)
                paint(nm,x0,D,di,hi,f)
        elif k=='eye':
            for nm,x0,y0,cols,rows in (('top',D,0,wi,di),('left',0,D,di,hi),('right',D+wi,D,di,hi),('front',D,D,wi,hi)):
                paint(nm,x0,y0,cols,rows,lambda i,j,nm=nm:(20,16,12) if (nm!='top' or j<=1) else (170,146,104))
        else:
            def eye(Z,j,col):
                if z==-11 and -9<Z<-7 and j<2:return (112,104,92) if (Z<-8 and j<1) else (14,11,9)
                return col
            paint('top',D,0,wi,di,lambda i,j:top(x+i,z+d-j))
            paint('bot',D+wi,0,wi,di,lambda i,j:BELLY)
            paint('left',0,D,di,hi,lambda i,j:eye(z+d-i,j,side(y+h-j,z+d-i)))
            paint('right',D+wi,D,di,hi,lambda i,j:eye(z+i,j,side(y+h-j,z+i)))
            paint('front',D,D,wi,hi,lambda i,j:side(y+h-j,z))
            paint('back',2*D+wi,D,wi,hi,lambda i,j:side(y+h-j,z+d))
        boxes.append((n,x,y,z,w,h,d,k,u,v,faces));u+=fw;row=max(row,fh)
assert v+row<=TH
tex.save('src/main/resources/assets/guitarfish/textures/entity/guitarfish.png')
# model class
m='src/main/java/com/example/guitarfish/GuitarfishModel.java';s=open(m).read()
code=''
for n in P:
    pz=piv[n];off=(0,22 if n=='body' else 0,pz-(piv[par[n]] if par[n] else 0))
    py=2
    b=''.join(f'.texOffs({U}, {V}).addBox({x}F, {py-y-h:.2f}F, {z-pz}F, {w}F, {h}F, {d}F)' for p,x,y,z,w,h,d,k,U,V,_ in boxes if p==n)
    code+=f'        PartDefinition {n} = {par[n] or "root"}.addOrReplaceChild("{n}", CubeListBuilder.create(){b}, PartPose.offset(0F, {off[1]}F, {off[2]}F));\n'
s=re.sub(r'(PartDefinition root = mesh.getRoot\(\);\n).*?(        return LayerDefinition)',lambda g:g[1]+code+g[2],s,flags=re.S)
s=s.replace('mesh, 256, 256','mesh, 128, 128');open(m,'w').write(s)
# textured preview
S=11;quads=[]
ca,sa,ce,se=math.cos(.75),math.sin(.75),math.cos(.55),math.sin(.55)
def pr(x,y,z):
    a=z*ca+x*sa;b=x*ca-z*sa
    return (560+a*S-90,370-(y*ce+b*se)*S), b*ce-y*se
for n,x,y,z,w,h,d,k,U,V,faces in boxes:
    for nm,g in faces.items():
        if nm in('bot','front') and nm=='bot':continue
        if nm=='right':continue
        for i,j,col in g:
            def pt(a,b):
                if nm=='back':return (min(x+a,x+w),max(y+h-b,y),z+d)
                if nm=='top':return (min(x+a,x+w),y+h,max(z+d-b,z))
                if nm=='front':return (min(x+a,x+w),max(y+h-b,y),z)
                X=x if nm=='left' else x+w
                Z=max(z+d-a,z) if nm=='left' else min(z+a,z+d)
                return (X,max(y+h-b,y),Z)
            q=[pr(*pt(*e)) for e in ((i,j),(i+1,j),(i+1,j+1),(i,j+1))]
            sh={'top':1,'left':.82,'right':.82,'front':.68,'back':.68}[nm]
            quads.append((sum(e[1] for e in q)/4,[e[0] for e in q],tuple(int(a*sh) for a in col[:3])))
im=Image.new('RGB',(1000,700),(216,213,204));dr=ImageDraw.Draw(im)
for _,pts,col in sorted(quads,key=lambda q:-q[0]):dr.polygon(pts,fill=col,outline=col)
im.save('preview.png')
