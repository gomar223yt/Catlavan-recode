package catlavan.render;

import catlavan.lib.optifine.Config;
import catlavan.util.Either;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import sg.04;
import sg.1Х;
import sg.З3;
import sg.Фэ;
import sg.ЭЩ;
import sg.ЮЮ;
import sg.Юя;
import sg.зб;
import sg.п_;
import sg.я1;
import sg.诶Ь;

public class EntityModelAdapterRegistry implements Function {
   static Map adapterMap;

   public static String[] getEntityNames() {
      Set var0 = adapterMap.keySet();
      return var0.toArray(new String[var0.size()]);
   }

   public static EntityModelFactory getAdapter(String var0) {
      return (EntityModelFactory)adapterMap.get(var0);
   }

   private static void registerAdapterById(Map var0, EntityModelFactory var1, String var2) {
      if (var0.containsKey(var2)) {
         String var3 = "?";
         Either var4 = var1.getEntityType();
         if (var4.getLeft().isPresent()) {
            var3 = ((1Х)var4.getLeft().get()).getTranslationKey();
         }

         if (var4.getRight().isPresent()) {
            var3 = ЮЮ.getId((ЮЮ)var4.getRight().get()) + "";
         }

         Config.warn("Model adapter already registered for id: " + var2 + ", type: " + var3);
      }

      var0.put(var2, var1);
   }

   private static Map getAdapterMap() {
      LinkedHashMap var0 = new LinkedHashMap();
      registerAdapter(var0, new ArmorStandEntityModel());
      registerAdapter(var0, new BatEntityModelProvider());
      registerAdapter(var0, new BeeEntityModelProvider());
      registerAdapter(var0, new BlazeModelProvider());
      registerAdapter(var0, new BoatModelProvider());
      registerAdapter(var0, new CaveSpiderEntityRendererProvider());
      registerAdapter(var0, new ChickenEntityModelProvider());
      registerAdapter(var0, new CatEntityRendererProvider());
      registerAdapter(var0, new CowRendererFactory());
      registerAdapter(var0, new CodModelHandler());
      registerAdapter(var0, new CreeperModelHandler());
      registerAdapter(var0, new EnderDragonModelFactory());
      registerAdapter(var0, new DonkeyEntityRendererLayer());
      registerAdapter(var0, new DolphinEntityModelProvider());
      registerAdapter(var0, new DrownedEntityRenderer());
      registerAdapter(var0, new ElderGuardianRendererFactory());
      registerAdapter(var0, new EndCrystalEntityModelProvider());
      registerAdapter(var0, new EndermanRendererFactory());
      registerAdapter(var0, new EndermiteModelProvider());
      registerAdapter(var0, new EvokerEntityRenderer());
      registerAdapter(var0, new EvokerFangsEntityModel());
      registerAdapter(var0, new FoxEntityModel());
      registerAdapter(var0, new GhastModelProvider());
      registerAdapter(var0, new GiantRendererFactory());
      registerAdapter(var0, new GuardianModelRenderer());
      registerAdapter(var0, new HoglinEntityModelProvider());
      registerAdapter(var0, new HorseModelAccessor());
      registerAdapter(var0, new HuskRendererFactory());
      registerAdapter(var0, new IllusionerEntityRenderer());
      registerAdapter(var0, new IronGolemEntityModel());
      registerAdapter(var0, new LeashKnotEntityRendererProvider());
      registerAdapter(var0, new LlamaEntityModelProvider());
      registerAdapter(var0, new LlamaSpitEntityRendererProvider());
      registerAdapter(var0, new MagmaCubeModelProvider());
      registerAdapter(var0, new MinecartEntityModelProvider());
      registerAdapter(var0, new 04());
      registerAdapter(var0, new п_());
      registerAdapter(var0, new Фэ());
      registerAdapter(var0, new я1());
      registerAdapter(var0, new TntMinecartRendererFactory());
      registerAdapter(var0, new зб());
      registerAdapter(var0, new MooshroomEntityRendererFactory());
      registerAdapter(var0, new MuleEntityLayerFactory());
      registerAdapter(var0, new OcelotEntityModelProvider());
      registerAdapter(var0, new PandaEntityRendererFactory());
      registerAdapter(var0, new ParrotEntityModelProvider());
      registerAdapter(var0, new PhantomEntityModelFactory());
      registerAdapter(var0, new PigEntityRendererProvider());
      registerAdapter(var0, new PiglinEntityRendererLayer());
      registerAdapter(var0, new Юя());
      registerAdapter(var0, new PolarBearEntityRendererFactory());
      registerAdapter(var0, new PillagerEntityRenderer());
      registerAdapter(var0, new PufferfishModelAccessor());
      registerAdapter(var0, new PufferfishModelResolver());
      registerAdapter(var0, new PufferfishSmallModelProvider());
      registerAdapter(var0, new RabbitEntityModelProvider());
      registerAdapter(var0, new RavagerModelHandler());
      registerAdapter(var0, new SalmonEntityModelFactory());
      registerAdapter(var0, new SheepRendererFactory());
      registerAdapter(var0, new ShulkerEntityLayerFactory());
      registerAdapter(var0, new ShulkerBulletEntityRendererFactory());
      registerAdapter(var0, new SilverfishEntityModelProvider());
      registerAdapter(var0, new SkeletonRendererFactory());
      registerAdapter(var0, new SkeletonHorseRendererFactory());
      registerAdapter(var0, new SlimeModelProvider());
      registerAdapter(var0, new SnowGolemModelProvider());
      registerAdapter(var0, new SpiderModelProvider());
      registerAdapter(var0, new SquidEntityModel());
      registerAdapter(var0, new StrayEntityRendererFactory());
      registerAdapter(var0, new StriderModelHandler());
      registerAdapter(var0, new 诶Ь());
      registerAdapter(var0, new TridentEntityLayerFactory());
      registerAdapter(var0, new TropicalFishAModelProvider());
      registerAdapter(var0, new TropicalFishBModelProvider());
      registerAdapter(var0, new TurtleEntityRendererFactory());
      registerAdapter(var0, new VexModelProvider());
      registerAdapter(var0, new VillagerEntityModelProvider());
      registerAdapter(var0, new VindicatorEntityRenderer());
      registerAdapter(var0, new WanderingTraderRendererFactory());
      registerAdapter(var0, new WitchEntityRendererProvider());
      registerAdapter(var0, new WitherEntityModelProvider());
      registerAdapter(var0, new WitherSkeletonRendererFactory());
      registerAdapter(var0, new WitherSkullEntityRendererProvider());
      registerAdapter(var0, new WolfModelProvider());
      registerAdapter(var0, new ZoglinEntityRendererProvider());
      registerAdapter(var0, new ZombieEntityRenderer());
      registerAdapter(var0, new ZombieHorseEntityRendererFactory());
      registerAdapter(var0, new ZombieVillagerRendererFactory());
      registerAdapter(var0, new ZombifiedPiglinRendererFactory());
      registerAdapter(var0, new SheepWoolEntityModelProvider());
      registerAdapter(var0, new LlamaDecorModelHandler());
      registerAdapter(var0, new BannerEntityModel());
      registerAdapter(var0, new BedEntityModelFactory());
      registerAdapter(var0, new BellModelProvider());
      registerAdapter(var0, new EnchantingTableBookModelProvider());
      registerAdapter(var0, new LecternBookModelProvider());
      registerAdapter(var0, new ChestModelProvider());
      registerAdapter(var0, new LargeChestEntityModelProvider());
      registerAdapter(var0, new ConduitModelHandler());
      registerAdapter(var0, new EnderChestEntityModel());
      registerAdapter(var0, new CreeperHeadModel());
      registerAdapter(var0, new DragonHeadEntityModel());
      registerAdapter(var0, new PlayerHeadModel());
      registerAdapter(var0, new SkeletonHeadModel());
      registerAdapter(var0, new WitherSkeletonSkullModelProvider());
      registerAdapter(var0, new ZombieHeadModel());
      registerAdapter(var0, new ShulkerBoxModelProvider());
      registerAdapter(var0, new SignModelProvider());
      registerAdapter(var0, new TrappedChestEntityModel());
      registerAdapter(var0, new LargeTrappedChestEntityModelProvider());
      return var0;
   }

   private static void registerAdapter(Map var0, EntityModelFactory var1) {
      registerAdapterById(var0, var1, var1.method6364());
      String[] var2 = var1.getTextures();
      if (var2 != null) {
         for (int var3 = 0; var3 < var2.length; var3++) {
            String var4 = var2[var3];
            registerAdapterById(var0, var1, var4);
         }
      }

      З3 var8 = var1.createModel();
      String[] var9 = var1.getPartNames();

      for (int var5 = 0; var5 < var9.length; var5++) {
         String var6 = var9[var5];
         ЭЩ var7 = var1.getModelPart(var8, var6);
         if (var7 == null) {
            Config.warn("Model renderer not found, model: " + var1.method6364() + ", name: " + var6);
         }
      }
   }

   public static void init() {
      adapterMap = getAdapterMap();
   }
}
