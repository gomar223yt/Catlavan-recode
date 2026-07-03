package sg;

import com.google.common.collect.ImmutableSet;
import java.util.function.Function;

public final class ез implements Function {
   Й诶 GRASS_PATCH_CONFIG;
   Й诶 TAIGA_GRASS_CONFIG;
   Й诶 JUNGLE_VEGETATION_CONFIG;
   Й诶 NORMAL_FLOWER_CONFIG;
   Й诶 DEAD_BUSH_CONFIG;
   Й诶 BERRY_BUSH_PATCH_CONFIG;
   Й诶 TALL_GRASS_CONFIG;
   Й诶 SUGAR_CANE_PATCH_CONFIG;
   2Ь LAVA_SPRING_CONFIG;
   2Ь CLOSED_SPRING_CONFIG;
   ьх CRIMSON_FOREST_VEGETATION_CONFIG;
   ьх WARPED_FOREST_VEGETATION_CONFIG;
   ьх NETHER_SPROUTS_CONFIG;

   public static void _5б/* $VF was: 55б*/() {
      GRASS_PATCH_CONFIG = new Ьы(new 80(хй.GRASS), 6С.PLACER).tries(32).build();
      TAIGA_GRASS_CONFIG = new Ьы(new эС().addWeightedBlockstate(хй.GRASS, 1).addWeightedBlockstate(хй.FERN, 4), 6С.PLACER).tries(32).build();
      JUNGLE_VEGETATION_CONFIG = new Ьы(new эС().addWeightedBlockstate(хй.GRASS, 3).addWeightedBlockstate(хй.FERN, 1), 6С.PLACER)
         .blacklist(ImmutableSet.of(хй.PODZOL))
         .tries(32)
         .build();
      NORMAL_FLOWER_CONFIG = new Ьы(new эС().addWeightedBlockstate(хй.POPPY, 2).addWeightedBlockstate(хй.DANDELION, 1), 6С.PLACER).tries(64).build();
      DEAD_BUSH_CONFIG = new Ьы(new 80(хй.DEAD_BUSH), 6С.PLACER).tries(4).build();
      BERRY_BUSH_PATCH_CONFIG = new Ьы(new 80(хй.SWEET_BERRY_BUSH), 6С.PLACER)
         .tries(64)
         .whitelist(ImmutableSet.of(хй.GRASS_BLOCK.getBlock()))
         .func_227317_b_()
         .build();
      TALL_GRASS_CONFIG = new Ьы(new 80(хй.TALL_GRASS), new Зы()).tries(64).func_227317_b_().build();
      SUGAR_CANE_PATCH_CONFIG = new Ьы(new 80(хй.SUGAR_CANE), new б衣(2, 2)).tries(20).xSpread(4).ySpread(0).zSpread(4).func_227317_b_().requiresWater().build();
      LAVA_SPRING_CONFIG = new 2Ь(хй.LAVA, true, 4, 1, ImmutableSet.of(Рщ.STONE, Рщ.GRANITE, Рщ.DIORITE, Рщ.ANDESITE));
      CLOSED_SPRING_CONFIG = new 2Ь(хй.LAVA, false, 5, 0, ImmutableSet.of(Рщ.NETHERRACK));
      CRIMSON_FOREST_VEGETATION_CONFIG = new ьх(
         new эС().addWeightedBlockstate(хй.CRIMSON_ROOTS, 87).addWeightedBlockstate(хй.CRIMSON_FUNGUS, 11).addWeightedBlockstate(хй.WARPED_FUNGUS, 1)
      );
      WARPED_FOREST_VEGETATION_CONFIG = new ьх(
         new эС()
            .addWeightedBlockstate(хй.WARPED_ROOTS, 85)
            .addWeightedBlockstate(хй.CRIMSON_ROOTS, 1)
            .addWeightedBlockstate(хй.WARPED_FUNGUS, 13)
            .addWeightedBlockstate(хй.CRIMSON_FUNGUS, 1)
      );
      NETHER_SPROUTS_CONFIG = new ьх(new 80(хй.NETHER_SPROUTS));
   }
}
