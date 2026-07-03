package sg;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Maps;
import java.util.Map;
import java.util.Set;

public class еэ extends хР implements Ж弟 {
   static Set EFFECTIVE_ON_BLOCKS;
   Map HOE_LOOKUP;

   public static void рА() {
      EFFECTIVE_ON_BLOCKS = ImmutableSet.of(
         Рщ.NETHER_WART_BLOCK,
         Рщ.WARPED_WART_BLOCK,
         Рщ.HAY_BLOCK,
         Рщ.DRIED_KELP_BLOCK,
         Рщ.TARGET,
         Рщ.SHROOMLIGHT,
         new Лм[]{Рщ.SPONGE, Рщ.WET_SPONGE, Рщ.JUNGLE_LEAVES, Рщ.OAK_LEAVES, Рщ.SPRUCE_LEAVES, Рщ.DARK_OAK_LEAVES, Рщ.ACACIA_LEAVES, Рщ.BIRCH_LEAVES}
      );
      HOE_LOOKUP = Maps.newHashMap(
         ImmutableMap.of(
            Рщ.GRASS_BLOCK,
            Рщ.FARMLAND.getDefaultState(),
            Рщ.GRASS_PATH,
            Рщ.FARMLAND.getDefaultState(),
            Рщ.DIRT,
            Рщ.FARMLAND.getDefaultState(),
            Рщ.COARSE_DIRT,
            Рщ.DIRT.getDefaultState()
         )
      );
   }

   protected еэ(кЪ var1, int var2, float var3, ф9$西 var4) {
      super((float)var2, var3, var1, EFFECTIVE_ON_BLOCKS, var4);
   }

   @Override
   public _8 onItemUse(西П var1) {
      Вг var2 = var1.getWorld();
      цМ var3 = var1.getPos();
      if (var1.getFace() != 弟l.DOWN && var2.getBlockState(var3.up()).isAir()) {
         йщ var4 = (йщ)HOE_LOOKUP.get(var2.getBlockState(var3).getBlock());
         if (var4 != null) {
            М3 var5 = var1.getPlayer();
            var2.playSound(var5, var3, фы.ITEM_HOE_TILL, А衣.BLOCKS, 1.0F, 1.0F);
            if (!var2.isRemote) {
               var2.setBlockState(var3, var4, 11);
               if (var5 != null) {
                  var1.getItem().damageItem(1, var5, var1x -> var1x.sendBreakAnimation(var1.getHand()));
               }
            }

            return _8.func_233537_a_(var2.isRemote);
         }
      }

      return _8.PASS;
   }
}
