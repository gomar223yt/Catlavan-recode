package sg;

import com.google.common.collect.Maps;
import java.lang.constant.Constable;
import java.util.Map;
import java.util.Random;

public class 必5 implements Constable, Comparable {
   static Map REGISTRY;

   public static void ЧЧЬ() {
      REGISTRY = Maps.newHashMap();
      register(1Х.COD, щO.IN_WATER, 必Ч$西.MOTION_BLOCKING_NO_LEAVES, яЮ::func_223363_b);
      register(1Х.DOLPHIN, щO.IN_WATER, 必Ч$西.MOTION_BLOCKING_NO_LEAVES, п衣::func_223364_b);
      register(1Х.DROWNED, щO.IN_WATER, 必Ч$西.MOTION_BLOCKING_NO_LEAVES, Бш::func_223332_b);
      register(1Х.GUARDIAN, щO.IN_WATER, 必Ч$西.MOTION_BLOCKING_NO_LEAVES, пм::func_223329_b);
      register(1Х.PUFFERFISH, щO.IN_WATER, 必Ч$西.MOTION_BLOCKING_NO_LEAVES, яЮ::func_223363_b);
      register(1Х.SALMON, щO.IN_WATER, 必Ч$西.MOTION_BLOCKING_NO_LEAVES, яЮ::func_223363_b);
      register(1Х.SQUID, щO.IN_WATER, 必Ч$西.MOTION_BLOCKING_NO_LEAVES, СЙ::func_223365_b);
      register(1Х.TROPICAL_FISH, щO.IN_WATER, 必Ч$西.MOTION_BLOCKING_NO_LEAVES, яЮ::func_223363_b);
      register(1Х.BAT, щO.ON_GROUND, 必Ч$西.MOTION_BLOCKING_NO_LEAVES, чх::canSpawn);
      register(1Х.BLAZE, щO.ON_GROUND, 必Ч$西.MOTION_BLOCKING_NO_LEAVES, ЗO::canMonsterSpawn);
      register(1Х.CAVE_SPIDER, щO.ON_GROUND, 必Ч$西.MOTION_BLOCKING_NO_LEAVES, ЗO::canMonsterSpawnInLight);
      register(1Х.CHICKEN, щO.ON_GROUND, 必Ч$西.MOTION_BLOCKING_NO_LEAVES, Е_::canAnimalSpawn);
      register(1Х.COW, щO.ON_GROUND, 必Ч$西.MOTION_BLOCKING_NO_LEAVES, Е_::canAnimalSpawn);
      register(1Х.CREEPER, щO.ON_GROUND, 必Ч$西.MOTION_BLOCKING_NO_LEAVES, ЗO::canMonsterSpawnInLight);
      register(1Х.DONKEY, щO.ON_GROUND, 必Ч$西.MOTION_BLOCKING_NO_LEAVES, Е_::canAnimalSpawn);
      register(1Х.ENDERMAN, щO.ON_GROUND, 必Ч$西.MOTION_BLOCKING_NO_LEAVES, ЗO::canMonsterSpawnInLight);
      register(1Х.ENDERMITE, щO.ON_GROUND, 必Ч$西.MOTION_BLOCKING_NO_LEAVES, ыА::func_223328_b);
      register(1Х.ENDER_DRAGON, щO.ON_GROUND, 必Ч$西.MOTION_BLOCKING_NO_LEAVES, 0Ф::canSpawnOn);
      register(1Х.GHAST, щO.ON_GROUND, 必Ч$西.MOTION_BLOCKING_NO_LEAVES, Рф::func_223368_b);
      register(1Х.GIANT, щO.ON_GROUND, 必Ч$西.MOTION_BLOCKING_NO_LEAVES, ЗO::canMonsterSpawnInLight);
      register(1Х.HORSE, щO.ON_GROUND, 必Ч$西.MOTION_BLOCKING_NO_LEAVES, Е_::canAnimalSpawn);
      register(1Х.HUSK, щO.ON_GROUND, 必Ч$西.MOTION_BLOCKING_NO_LEAVES, 2Ц::func_223334_b);
      register(1Х.IRON_GOLEM, щO.ON_GROUND, 必Ч$西.MOTION_BLOCKING_NO_LEAVES, 0Ф::canSpawnOn);
      register(1Х.LLAMA, щO.ON_GROUND, 必Ч$西.MOTION_BLOCKING_NO_LEAVES, Е_::canAnimalSpawn);
      register(1Х.MAGMA_CUBE, щO.ON_GROUND, 必Ч$西.MOTION_BLOCKING_NO_LEAVES, сЖ::func_223367_b);
      register(1Х.MOOSHROOM, щO.ON_GROUND, 必Ч$西.MOTION_BLOCKING_NO_LEAVES, ЛШ::func_223318_c);
      register(1Х.MULE, щO.ON_GROUND, 必Ч$西.MOTION_BLOCKING_NO_LEAVES, Е_::canAnimalSpawn);
      register(1Х.OCELOT, щO.ON_GROUND, 必Ч$西.MOTION_BLOCKING, Пк::func_223319_c);
      register(1Х.PARROT, щO.ON_GROUND, 必Ч$西.MOTION_BLOCKING, юБ::func_223317_c);
      register(1Х.PIG, щO.ON_GROUND, 必Ч$西.MOTION_BLOCKING_NO_LEAVES, Е_::canAnimalSpawn);
      register(1Х.HOGLIN, щO.ON_GROUND, 必Ч$西.MOTION_BLOCKING_NO_LEAVES, р5::func_234361_c_);
      register(1Х.PIGLIN, щO.ON_GROUND, 必Ч$西.MOTION_BLOCKING_NO_LEAVES, пф::func_234418_b_);
      register(1Х.PILLAGER, щO.ON_GROUND, 必Ч$西.MOTION_BLOCKING_NO_LEAVES, ЮИ::func_223330_b);
      register(1Х.POLAR_BEAR, щO.ON_GROUND, 必Ч$西.MOTION_BLOCKING_NO_LEAVES, lх::func_223320_c);
      register(1Х.RABBIT, щO.ON_GROUND, 必Ч$西.MOTION_BLOCKING_NO_LEAVES, ох::func_223321_c);
      register(1Х.SHEEP, щO.ON_GROUND, 必Ч$西.MOTION_BLOCKING_NO_LEAVES, Е_::canAnimalSpawn);
      register(1Х.SILVERFISH, щO.ON_GROUND, 必Ч$西.MOTION_BLOCKING_NO_LEAVES, 必ж::func_223331_b);
      register(1Х.SKELETON, щO.ON_GROUND, 必Ч$西.MOTION_BLOCKING_NO_LEAVES, ЗO::canMonsterSpawnInLight);
      register(1Х.SKELETON_HORSE, щO.ON_GROUND, 必Ч$西.MOTION_BLOCKING_NO_LEAVES, Е_::canAnimalSpawn);
      register(1Х.SLIME, щO.ON_GROUND, 必Ч$西.MOTION_BLOCKING_NO_LEAVES, 05::func_223366_c);
      register(1Х.SNOW_GOLEM, щO.ON_GROUND, 必Ч$西.MOTION_BLOCKING_NO_LEAVES, 0Ф::canSpawnOn);
      register(1Х.SPIDER, щO.ON_GROUND, 必Ч$西.MOTION_BLOCKING_NO_LEAVES, ЗO::canMonsterSpawnInLight);
      register(1Х.STRAY, щO.ON_GROUND, 必Ч$西.MOTION_BLOCKING_NO_LEAVES, 6必::func_223327_b);
      register(1Х.STRIDER, щO.IN_LAVA, 必Ч$西.MOTION_BLOCKING_NO_LEAVES, ЬИ::func_234314_c_);
      register(1Х.TURTLE, щO.ON_GROUND, 必Ч$西.MOTION_BLOCKING_NO_LEAVES, ФИ::func_223322_c);
      register(1Х.VILLAGER, щO.ON_GROUND, 必Ч$西.MOTION_BLOCKING_NO_LEAVES, 0Ф::canSpawnOn);
      register(1Х.WITCH, щO.ON_GROUND, 必Ч$西.MOTION_BLOCKING_NO_LEAVES, ЗO::canMonsterSpawnInLight);
      register(1Х.WITHER, щO.ON_GROUND, 必Ч$西.MOTION_BLOCKING_NO_LEAVES, ЗO::canMonsterSpawnInLight);
      register(1Х.WITHER_SKELETON, щO.ON_GROUND, 必Ч$西.MOTION_BLOCKING_NO_LEAVES, ЗO::canMonsterSpawnInLight);
      register(1Х.WOLF, щO.ON_GROUND, 必Ч$西.MOTION_BLOCKING_NO_LEAVES, Е_::canAnimalSpawn);
      register(1Х.ZOMBIE, щO.ON_GROUND, 必Ч$西.MOTION_BLOCKING_NO_LEAVES, ЗO::canMonsterSpawnInLight);
      register(1Х.ZOMBIE_HORSE, щO.ON_GROUND, 必Ч$西.MOTION_BLOCKING_NO_LEAVES, Е_::canAnimalSpawn);
      register(1Х.ZOMBIFIED_PIGLIN, щO.ON_GROUND, 必Ч$西.MOTION_BLOCKING_NO_LEAVES, Т2::func_234351_b_);
      register(1Х.ZOMBIE_VILLAGER, щO.ON_GROUND, 必Ч$西.MOTION_BLOCKING_NO_LEAVES, ЗO::canMonsterSpawnInLight);
      register(1Х.CAT, щO.ON_GROUND, 必Ч$西.MOTION_BLOCKING_NO_LEAVES, Е_::canAnimalSpawn);
      register(1Х.ELDER_GUARDIAN, щO.IN_WATER, 必Ч$西.MOTION_BLOCKING_NO_LEAVES, пм::func_223329_b);
      register(1Х.EVOKER, щO.NO_RESTRICTIONS, 必Ч$西.MOTION_BLOCKING_NO_LEAVES, ЗO::canMonsterSpawnInLight);
      register(1Х.FOX, щO.NO_RESTRICTIONS, 必Ч$西.MOTION_BLOCKING_NO_LEAVES, Е_::canAnimalSpawn);
      register(1Х.ILLUSIONER, щO.NO_RESTRICTIONS, 必Ч$西.MOTION_BLOCKING_NO_LEAVES, ЗO::canMonsterSpawnInLight);
      register(1Х.PANDA, щO.NO_RESTRICTIONS, 必Ч$西.MOTION_BLOCKING_NO_LEAVES, Е_::canAnimalSpawn);
      register(1Х.PHANTOM, щO.NO_RESTRICTIONS, 必Ч$西.MOTION_BLOCKING_NO_LEAVES, 0Ф::canSpawnOn);
      register(1Х.RAVAGER, щO.NO_RESTRICTIONS, 必Ч$西.MOTION_BLOCKING_NO_LEAVES, ЗO::canMonsterSpawnInLight);
      register(1Х.SHULKER, щO.NO_RESTRICTIONS, 必Ч$西.MOTION_BLOCKING_NO_LEAVES, 0Ф::canSpawnOn);
      register(1Х.TRADER_LLAMA, щO.NO_RESTRICTIONS, 必Ч$西.MOTION_BLOCKING_NO_LEAVES, Е_::canAnimalSpawn);
      register(1Х.VEX, щO.NO_RESTRICTIONS, 必Ч$西.MOTION_BLOCKING_NO_LEAVES, ЗO::canMonsterSpawnInLight);
      register(1Х.VINDICATOR, щO.NO_RESTRICTIONS, 必Ч$西.MOTION_BLOCKING_NO_LEAVES, ЗO::canMonsterSpawnInLight);
      register(1Х.WANDERING_TRADER, щO.NO_RESTRICTIONS, 必Ч$西.MOTION_BLOCKING_NO_LEAVES, 0Ф::canSpawnOn);
   }

   public static boolean canSpawnEntity(1Х var0, э必 var1, Ар var2, цМ var3, Random var4) {
      诶к var5 = (诶к)REGISTRY.get(var0);
      return var5 == null || var5.placementPredicate.test(var0, var1, var2, var3, var4);
   }

   public static 必Ч$西 func_209342_b(1Х var0) {
      诶к var1 = (诶к)REGISTRY.get(var0);
      return var1 == null ? 必Ч$西.MOTION_BLOCKING_NO_LEAVES : var1.type;
   }

   private static void register(1Х var0, щO var1, 必Ч$西 var2, сч var3) {
      诶к var4 = REGISTRY.put(var0, new 诶к(var2, var1, var3));
      if (var4 != null) {
         throw new IllegalStateException("Duplicate registration for type " + 2У.ENTITY_TYPE.getKey(var0));
      }
   }

   public static щO getPlacementType(1Х var0) {
      诶к var1 = (诶к)REGISTRY.get(var0);
      return var1 == null ? щO.NO_RESTRICTIONS : var1.placementType;
   }
}
