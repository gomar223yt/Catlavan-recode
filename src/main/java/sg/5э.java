package sg;

import com.google.common.collect.ImmutableSet;
import java.util.Set;

public class 5э extends хР implements Ж弟 {
   float efficiency;
   static Set EFFECTIVE_ON;

   @Override
   public float getDestroySpeed(мЕ var1, йщ var2) {
      щЩ var3 = var2.getMaterial();
      return var3 != щЩ.IRON && var3 != щЩ.ANVIL && var3 != щЩ.ROCK ? super.getDestroySpeed(var1, var2) : this.efficiency;
   }

   protected _э/* $VF was: 5э*/(кЪ var1, int var2, float var3, ф9$西 var4) {
      super((float)var2, var3, var1, EFFECTIVE_ON, var4);
   }

   public static void эШ() {
      EFFECTIVE_ON = ImmutableSet.of(
         Рщ.ACTIVATOR_RAIL,
         Рщ.COAL_ORE,
         Рщ.COBBLESTONE,
         Рщ.DETECTOR_RAIL,
         Рщ.DIAMOND_BLOCK,
         Рщ.DIAMOND_ORE,
         new Лм[]{
            Рщ.POWERED_RAIL,
            Рщ.GOLD_BLOCK,
            Рщ.GOLD_ORE,
            Рщ.NETHER_GOLD_ORE,
            Рщ.ICE,
            Рщ.IRON_BLOCK,
            Рщ.IRON_ORE,
            Рщ.LAPIS_BLOCK,
            Рщ.LAPIS_ORE,
            Рщ.MOSSY_COBBLESTONE,
            Рщ.NETHERRACK,
            Рщ.PACKED_ICE,
            Рщ.BLUE_ICE,
            Рщ.RAIL,
            Рщ.REDSTONE_ORE,
            Рщ.SANDSTONE,
            Рщ.CHISELED_SANDSTONE,
            Рщ.CUT_SANDSTONE,
            Рщ.CHISELED_RED_SANDSTONE,
            Рщ.CUT_RED_SANDSTONE,
            Рщ.RED_SANDSTONE,
            Рщ.STONE,
            Рщ.GRANITE,
            Рщ.POLISHED_GRANITE,
            Рщ.DIORITE,
            Рщ.POLISHED_DIORITE,
            Рщ.ANDESITE,
            Рщ.POLISHED_ANDESITE,
            Рщ.STONE_SLAB,
            Рщ.SMOOTH_STONE_SLAB,
            Рщ.SANDSTONE_SLAB,
            Рщ.PETRIFIED_OAK_SLAB,
            Рщ.COBBLESTONE_SLAB,
            Рщ.BRICK_SLAB,
            Рщ.STONE_BRICK_SLAB,
            Рщ.NETHER_BRICK_SLAB,
            Рщ.QUARTZ_SLAB,
            Рщ.RED_SANDSTONE_SLAB,
            Рщ.PURPUR_SLAB,
            Рщ.SMOOTH_QUARTZ,
            Рщ.SMOOTH_RED_SANDSTONE,
            Рщ.SMOOTH_SANDSTONE,
            Рщ.SMOOTH_STONE,
            Рщ.STONE_BUTTON,
            Рщ.STONE_PRESSURE_PLATE,
            Рщ.POLISHED_GRANITE_SLAB,
            Рщ.SMOOTH_RED_SANDSTONE_SLAB,
            Рщ.MOSSY_STONE_BRICK_SLAB,
            Рщ.POLISHED_DIORITE_SLAB,
            Рщ.MOSSY_COBBLESTONE_SLAB,
            Рщ.END_STONE_BRICK_SLAB,
            Рщ.SMOOTH_SANDSTONE_SLAB,
            Рщ.SMOOTH_QUARTZ_SLAB,
            Рщ.GRANITE_SLAB,
            Рщ.ANDESITE_SLAB,
            Рщ.RED_NETHER_BRICK_SLAB,
            Рщ.POLISHED_ANDESITE_SLAB,
            Рщ.DIORITE_SLAB,
            Рщ.SHULKER_BOX,
            Рщ.BLACK_SHULKER_BOX,
            Рщ.BLUE_SHULKER_BOX,
            Рщ.BROWN_SHULKER_BOX,
            Рщ.CYAN_SHULKER_BOX,
            Рщ.GRAY_SHULKER_BOX,
            Рщ.GREEN_SHULKER_BOX,
            Рщ.LIGHT_BLUE_SHULKER_BOX,
            Рщ.LIGHT_GRAY_SHULKER_BOX,
            Рщ.LIME_SHULKER_BOX,
            Рщ.MAGENTA_SHULKER_BOX,
            Рщ.ORANGE_SHULKER_BOX,
            Рщ.PINK_SHULKER_BOX,
            Рщ.PURPLE_SHULKER_BOX,
            Рщ.RED_SHULKER_BOX,
            Рщ.WHITE_SHULKER_BOX,
            Рщ.YELLOW_SHULKER_BOX,
            Рщ.PISTON,
            Рщ.STICKY_PISTON,
            Рщ.PISTON_HEAD
         }
      );
   }

   @Override
   public boolean canHarvestBlock(йщ var1) {
      int var2 = this.getTier().getHarvestLevel();
      if (var1.isIn(Рщ.OBSIDIAN)
         || var1.isIn(Рщ.CRYING_OBSIDIAN)
         || var1.isIn(Рщ.NETHERITE_BLOCK)
         || var1.isIn(Рщ.RESPAWN_ANCHOR)
         || var1.isIn(Рщ.ANCIENT_DEBRIS)) {
         return var2 >= 3;
      } else if (var1.isIn(Рщ.DIAMOND_BLOCK)
         || var1.isIn(Рщ.DIAMOND_ORE)
         || var1.isIn(Рщ.EMERALD_ORE)
         || var1.isIn(Рщ.EMERALD_BLOCK)
         || var1.isIn(Рщ.GOLD_BLOCK)
         || var1.isIn(Рщ.GOLD_ORE)
         || var1.isIn(Рщ.REDSTONE_ORE)) {
         return var2 >= 2;
      } else if (!var1.isIn(Рщ.IRON_BLOCK) && !var1.isIn(Рщ.IRON_ORE) && !var1.isIn(Рщ.LAPIS_BLOCK) && !var1.isIn(Рщ.LAPIS_ORE)) {
         щЩ var3 = var1.getMaterial();
         return var3 == щЩ.ROCK || var3 == щЩ.IRON || var3 == щЩ.ANVIL || var1.isIn(Рщ.NETHER_GOLD_ORE);
      } else {
         return var2 >= 1;
      }
   }
}
