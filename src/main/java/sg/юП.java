package sg;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import java.util.Map;
import java.util.Set;

public class юП extends хР implements Ж弟 {
   static Set EFFECTIVE_ON;
   Map SHOVEL_LOOKUP;

   public static void РФ() {
      EFFECTIVE_ON = Sets.newHashSet(
         new Лм[]{
            Рщ.CLAY,
            Рщ.DIRT,
            Рщ.COARSE_DIRT,
            Рщ.PODZOL,
            Рщ.FARMLAND,
            Рщ.GRASS_BLOCK,
            Рщ.GRAVEL,
            Рщ.MYCELIUM,
            Рщ.SAND,
            Рщ.RED_SAND,
            Рщ.SNOW_BLOCK,
            Рщ.SNOW,
            Рщ.SOUL_SAND,
            Рщ.GRASS_PATH,
            Рщ.WHITE_CONCRETE_POWDER,
            Рщ.ORANGE_CONCRETE_POWDER,
            Рщ.MAGENTA_CONCRETE_POWDER,
            Рщ.LIGHT_BLUE_CONCRETE_POWDER,
            Рщ.YELLOW_CONCRETE_POWDER,
            Рщ.LIME_CONCRETE_POWDER,
            Рщ.PINK_CONCRETE_POWDER,
            Рщ.GRAY_CONCRETE_POWDER,
            Рщ.LIGHT_GRAY_CONCRETE_POWDER,
            Рщ.CYAN_CONCRETE_POWDER,
            Рщ.PURPLE_CONCRETE_POWDER,
            Рщ.BLUE_CONCRETE_POWDER,
            Рщ.BROWN_CONCRETE_POWDER,
            Рщ.GREEN_CONCRETE_POWDER,
            Рщ.RED_CONCRETE_POWDER,
            Рщ.BLACK_CONCRETE_POWDER,
            Рщ.SOUL_SOIL
         }
      );
      SHOVEL_LOOKUP = Maps.newHashMap(ImmutableMap.of(Рщ.GRASS_BLOCK, Рщ.GRASS_PATH.getDefaultState()));
   }

   public юП(кЪ var1, float var2, float var3, ф9$西 var4) {
      super(var2, var3, var1, EFFECTIVE_ON, var4);
   }

   @Override
   public _8 onItemUse(西П var1) {
      Вг var2 = var1.getWorld();
      цМ var3 = var1.getPos();
      йщ var4 = var2.getBlockState(var3);
      if (var1.getFace() == 弟l.DOWN) {
         return _8.PASS;
      } else {
         М3 var5 = var1.getPlayer();
         йщ var6 = (йщ)SHOVEL_LOOKUP.get(var4.getBlock());
         йщ var7 = null;
         if (var6 != null && var2.getBlockState(var3.up()).isAir()) {
            var2.playSound(var5, var3, фы.ITEM_SHOVEL_FLATTEN, А衣.BLOCKS, 1.0F, 1.0F);
            var7 = var6;
         } else if (var4.getBlock() instanceof НВ && (Boolean)var4.get(НВ.LIT)) {
            if (!var2.isRemote()) {
               var2.playEvent((М3)null, 1009, var3, 0);
            }

            НВ.extinguish(var2, var3, var4);
            var7 = (йщ)var4.with(НВ.LIT, Boolean.valueOf(false));
         }

         if (var7 != null) {
            if (!var2.isRemote) {
               var2.setBlockState(var3, var7, 11);
               if (var5 != null) {
                  var1.getItem().damageItem(1, var5, var1x -> var1x.sendBreakAnimation(var1.getHand()));
               }
            }

            return _8.func_233537_a_(var2.isRemote);
         } else {
            return _8.PASS;
         }
      }
   }

   @Override
   public boolean canHarvestBlock(йщ var1) {
      return var1.isIn(Рщ.SNOW) || var1.isIn(Рщ.SNOW_BLOCK);
   }
}
