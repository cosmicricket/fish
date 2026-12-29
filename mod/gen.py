import json,os,random,re
from PIL import Image,ImageDraw
random.seed(7)
def w(p,s):
    os.makedirs(os.path.dirname(p),exist_ok=True);open(p,'w').write(s)
# part: parent, pivot(x,y,z), cubes(x,y,z,w,h,d,kind) in absolute coords, y up
P={'body':(None,(0,2,0),[]),'tail1':('body',(0,2,6),[]),'tail2':('tail1',(0,2,12),[]),'tail3':('tail2',(0,2,18),[])}
def c(p,x,y,z,wd,h,d,k='skin'):P[p][2].append((x,y,z,wd,h,d,k))
lo,hi=-22,42
for n,z0 in (('tail1',6),('tail2',17),('tail3',28)): P[n]=(P[n][0],(0,2,z0),[])
z=-22
# wedge disc: long pointed snout, straight edges, rounded outer corners
for half in (1,1.5,2,3,4,5,6.5,8,9.5,10.5,11,10,7.5):
    core=min(half,3.5)
    c('body',-core,1,z,core*2,2.5,2)
    if half>core:
        for side in (-half,core): c('body',side,1.4,z,half-core,1.3,2)
    z+=2
c('body',-2.5,3.5,-10,5,.7,16)
for s_ in (-1,1):
    c('body',s_*2.2-.75,3.5,-12,1.5,1,2,'dark')
    c('body',s_*2.2-.5,3.5,-9.5,1,.4,1,'dark')
    for i,(x0,wd) in enumerate(((3,3),(3,4),(3,3))):
        c('body',x0 if s_>0 else -x0-wd,1.2,4+i*2,wd,.8,2)
# thick tail that tapers gradually
c('tail1',-3.5,.8,4,7,3.2,7);c('tail1',-3,1,11,6,3,6)
c('tail2',-2.5,1,17,5,2.8,6);c('tail2',-2,1.2,23,4,2.5,5)
c('tail3',-1.5,1.3,28,3,2.2,8)
# two equal swept-back dorsal fins
for p,z0,base in (('tail1',11,4),('tail2',22,3.6)):
    for i,(zz,d) in enumerate(((0,5),(1.5,3.5),(3,2.5),(4,1.5))):
        c(p,-.5,base+i,z0+zz,1,1,d)
# caudal fin: raised upper lobe, no real lower lobe
for zz,y,h,d in ((33,1,3.5,3),(36,1.5,4.5,3),(39,3,4,3)):
    c('tail3',-.5,y,zz,1,h,d)
TW=TH=256
tex=Image.new('RGBA',(TW,TH));u=v=row=0;uv={}
def col(base):
    j=random.randint(-6,6);return tuple(max(0,min(255,a+j)) for a in base)+(255,)
spots=[(random.uniform(2,9),random.uniform(lo,hi),random.uniform(.8,1.3)) for _ in range(16)]
def skin(x,z):
    for sx,sz,r in spots:
        d=((abs(x)-sx)**2+(z-sz)**2)**.5
        if d<r*.6:return (84,68,48)
        if d<r*1.2:return (182,160,116)
    if abs(x)<1:return (104,86,58)
    if abs(x)>8:return (172,148,108)
    return (132,110,74) if abs(x)<3.5 else (148,124,84)
for n,(_,_,cs) in P.items():
    for i,(x,y,z,a,h,d,k) in enumerate(cs):
        a_,h_,d_=(int(-(-q//1)) for q in (a,h,d));fw,fh=2*(a_+d_),d_+h_
        if u+fw>TW:u=0;v+=row;row=0
        uv[n,i]=(u,v)
        def paint(x0,y0,ww,hh,f):
            for px in range(ww):
                for py in range(hh):tex.putpixel((u+x0+px,v+y0+py),col(f(px,py)))
        dark=k=='dark'
        top=lambda px,py:(22,18,14) if dark else (92,74,50) if k=='patch' else skin(x+px,z+py)
        paint(d_,0,a_,d_,top)
        paint(d_+a_,0,a_,d_,lambda px,py:(226,218,196))
        paint(0,d_,fw,h_,lambda px,py:(20,16,12) if dark else ((120,100,68) if py<(h_+1)//2 else (196,180,142)))
        u+=fw;row=max(row,fh)
assert v+row<=TH
A='src/main/resources/assets/guitarfish/'
os.makedirs(A+'textures/entity',exist_ok=True);tex.save(A+'textures/entity/guitarfish.png')
J='src/main/java/com/example/guitarfish/'
code=''
for n,(par,(px,py,pz),cs) in P.items():
    ox,oy,oz=P[par][1] if par else (0,24,0)
    off=(px-ox,(oy-py) if par else 24-py,pz-oz)
    b=''.join(f'.texOffs({uv[n,i][0]}, {uv[n,i][1]}).addBox({x-px}F, {py-y-h}F, {z-pz}F, {a}F, {h}F, {d}F)' for i,(x,y,z,a,h,d,k) in enumerate(cs))
    code+=f'        PartDefinition {n} = {par or "root"}.addOrReplaceChild("{n}", CubeListBuilder.create(){b}, PartPose.offset({off[0]}F, {off[1]}F, {off[2]}F));\n'
H='package com.example.guitarfish;\n\n'
w(J+'GuitarfishModel.java',H+'''import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class GuitarfishModel extends HierarchicalModel<Guitarfish> {
    private final ModelPart root, tail1, tail2, tail3;

    public GuitarfishModel(ModelPart root) {
        this.root = root;
        this.tail1 = root.getChild("body").getChild("tail1");
        this.tail2 = tail1.getChild("tail2");
        this.tail3 = tail2.getChild("tail3");
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
'''+code+'''        return LayerDefinition.create(mesh, 256, 256);
    }

    @Override
    public ModelPart root() { return root; }

    @Override
    public void setupAnim(Guitarfish e, float swing, float amount, float age, float yaw, float pitch) {
        float speed = e.isInWater() ? 0.25F : 0.9F;
        tail1.yRot = Mth.sin(age * speed) * 0.12F;
        tail2.yRot = Mth.sin(age * speed - 0.8F) * 0.18F;
        tail3.yRot = Mth.sin(age * speed - 1.6F) * 0.25F;
    }
}
''')
w(J+'Guitarfish.java',H+'''import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.animal.AbstractFish;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

public class Guitarfish extends AbstractFish {
    public Guitarfish(EntityType<? extends Guitarfish> type, Level level) { super(type, level); }

    @Override
    protected SoundEvent getFlopSound() { return SoundEvents.COD_FLOP; }

    @Override
    public ItemStack getBucketItemStack() { return new ItemStack(Items.WATER_BUCKET); }

    @Override
    protected InteractionResult mobInteract(Player player, InteractionHand hand) { return InteractionResult.PASS; }
}
''')
w(J+'GuitarfishMod.java',H+'''import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.animal.WaterAnimal;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.levelgen.Heightmap;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.DeferredSpawnEggItem;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.event.entity.RegisterSpawnPlacementsEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

@Mod(GuitarfishMod.ID)
public class GuitarfishMod {
    public static final String ID = "guitarfish";
    static final DeferredRegister<EntityType<?>> ENTITIES = DeferredRegister.create(Registries.ENTITY_TYPE, ID);
    static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(ID);

    public static final DeferredHolder<EntityType<?>, EntityType<Guitarfish>> GUITARFISH = ENTITIES.register("guitarfish",
        () -> EntityType.Builder.of(Guitarfish::new, MobCategory.WATER_AMBIENT).sized(1.1F, 0.4F).build("guitarfish"));
    static final var EGG = ITEMS.register("guitarfish_spawn_egg",
        () -> new DeferredSpawnEggItem(GUITARFISH, 0xA68A5E, 0x645034, new Item.Properties()));

    public GuitarfishMod(IEventBus bus) {
        ENTITIES.register(bus);
        ITEMS.register(bus);
        bus.addListener((EntityAttributeCreationEvent e) -> e.put(GUITARFISH.get(), Guitarfish.createAttributes().build()));
        bus.addListener((RegisterSpawnPlacementsEvent e) -> e.register(GUITARFISH.get(), SpawnPlacementTypes.IN_WATER,
            Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, WaterAnimal::checkSurfaceWaterAnimalSpawnRules,
            RegisterSpawnPlacementsEvent.Operation.REPLACE));
        bus.addListener((BuildCreativeModeTabContentsEvent e) -> {
            if (e.getTabKey() == CreativeModeTabs.SPAWN_EGGS) e.accept(EGG.get());
        });
    }
}
''')
w(J+'GuitarfishClient.java',H+'''import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

@EventBusSubscriber(modid = GuitarfishMod.ID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class GuitarfishClient {
    static final ModelLayerLocation LAYER = new ModelLayerLocation(
        ResourceLocation.fromNamespaceAndPath(GuitarfishMod.ID, "guitarfish"), "main");

    @SubscribeEvent
    static void layers(EntityRenderersEvent.RegisterLayerDefinitions e) {
        e.registerLayerDefinition(LAYER, GuitarfishModel::createLayer);
    }

    @SubscribeEvent
    static void renderers(EntityRenderersEvent.RegisterRenderers e) {
        e.registerEntityRenderer(GuitarfishMod.GUITARFISH.get(), Renderer::new);
    }

    static class Renderer extends MobRenderer<Guitarfish, GuitarfishModel> {
        private static final ResourceLocation TEXTURE =
            ResourceLocation.fromNamespaceAndPath(GuitarfishMod.ID, "textures/entity/guitarfish.png");

        Renderer(EntityRendererProvider.Context ctx) {
            super(ctx, new GuitarfishModel(ctx.bakeLayer(LAYER)), 0.5F);
        }

        @Override
        protected void scale(Guitarfish e, PoseStack pose, float partial) { pose.scale(0.6F, 0.6F, 0.6F); }

        @Override
        public ResourceLocation getTextureLocation(Guitarfish e) { return TEXTURE; }

        @Override
        protected void setupRotations(Guitarfish e, PoseStack pose, float bob, float yaw, float partial, float scale) {
            super.setupRotations(e, pose, bob, yaw, partial, scale);
            if (!e.isInWater()) pose.mulPose(Axis.ZP.rotationDegrees(8F * (float) Math.sin(bob * 0.6F)));
        }
    }
}
''')
w(A+'lang/en_us.json',json.dumps({"entity.guitarfish.guitarfish":"Guitarfish","item.guitarfish.guitarfish_spawn_egg":"Guitarfish Spawn Egg"}))
w(A+'models/item/guitarfish_spawn_egg.json','{"parent":"minecraft:item/template_spawn_egg"}')
w('src/main/resources/data/guitarfish/neoforge/biome_modifier/spawns.json',json.dumps({"type":"neoforge:add_spawns","biomes":["minecraft:warm_ocean","minecraft:lukewarm_ocean","minecraft:ocean","minecraft:beach"],"spawners":{"type":"guitarfish:guitarfish","weight":6,"minCount":1,"maxCount":2}},indent=2))
# preview
S=9;im=Image.new('RGB',(900,650),(216,213,204));dr=ImageDraw.Draw(im)
pr=lambda x,y,z:(390+(z*.85+x*.75)*S*.95,330+(z*.3-x*.5-y*.95)*S*.95)
def face(p,f,s):dr.polygon([pr(*q) for q in p],fill=tuple(int(v_*s) for v_ in f))
for x,y,z,a,h,d,k in sorted([q for p in P.values() for q in p[2]],key=lambda q:(q[1]+q[4],q[2]*.3-(q[0]+q[3]/2)*.6)):
    X,Y,Z=x+a,y+h,z+d;dark=(22,18,14)
    face([(x,y,z),(x,Y,z),(x,Y,Z),(x,y,Z)],dark if k=='dark' else (120,100,68),.75)
    face([(x,y,Z),(X,y,Z),(X,Y,Z),(x,Y,Z)],dark if k=='dark' else (120,100,68),.9)
    i=x
    while i<X:
        j=z
        while j<Z:
            I,J_=min(i+1,X),min(j+1,Z)
            face([(i,Y,j),(I,Y,j),(I,Y,J_),(i,Y,J_)],dark if k=='dark' else (92,74,50) if k=='patch' else skin(i+.5,j+.5),1);j+=1
        i+=1
im.save('preview.png')
