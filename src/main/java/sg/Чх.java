package sg;

import com.google.common.collect.Sets;
import com.google.common.collect.ImmutableMap.Builder;
import java.util.Map;
import java.util.Set;

public class Чх extends хР implements Ж弟 {
   Set EFFECTIVE_ON_MATERIALS;
   static Set EFFECTIVE_ON_BLOCKS;
   Map BLOCK_STRIPPING_MAP;
   float efficiency;

   public static void ние() {
      EFFECTIVE_ON_MATERIALS = Sets.newHashSet(new щЩ[]{щЩ.WOOD, щЩ.NETHER_WOOD, щЩ.PLANTS, щЩ.TALL_PLANTS, щЩ.BAMBOO, щЩ.GOURD});
      EFFECTIVE_ON_BLOCKS = Sets.newHashSet(
         new Лм[]{
            Рщ.LADDER,
            Рщ.SCAFFOLDING,
            Рщ.OAK_BUTTON,
            Рщ.SPRUCE_BUTTON,
            Рщ.BIRCH_BUTTON,
            Рщ.JUNGLE_BUTTON,
            Рщ.DARK_OAK_BUTTON,
            Рщ.ACACIA_BUTTON,
            Рщ.CRIMSON_BUTTON,
            Рщ.WARPED_BUTTON
         }
      );
      BLOCK_STRIPPING_MAP = new Builder()
         .put(Рщ.OAK_WOOD, Рщ.STRIPPED_OAK_WOOD)
         .put(Рщ.OAK_LOG, Рщ.STRIPPED_OAK_LOG)
         .put(Рщ.DARK_OAK_WOOD, Рщ.STRIPPED_DARK_OAK_WOOD)
         .put(Рщ.DARK_OAK_LOG, Рщ.STRIPPED_DARK_OAK_LOG)
         .put(Рщ.ACACIA_WOOD, Рщ.STRIPPED_ACACIA_WOOD)
         .put(Рщ.ACACIA_LOG, Рщ.STRIPPED_ACACIA_LOG)
         .put(Рщ.BIRCH_WOOD, Рщ.STRIPPED_BIRCH_WOOD)
         .put(Рщ.BIRCH_LOG, Рщ.STRIPPED_BIRCH_LOG)
         .put(Рщ.JUNGLE_WOOD, Рщ.STRIPPED_JUNGLE_WOOD)
         .put(Рщ.JUNGLE_LOG, Рщ.STRIPPED_JUNGLE_LOG)
         .put(Рщ.SPRUCE_WOOD, Рщ.STRIPPED_SPRUCE_WOOD)
         .put(Рщ.SPRUCE_LOG, Рщ.STRIPPED_SPRUCE_LOG)
         .put(Рщ.WARPED_STEM, Рщ.STRIPPED_WARPED_STEM)
         .put(Рщ.WARPED_HYPHAE, Рщ.STRIPPED_WARPED_HYPHAE)
         .put(Рщ.CRIMSON_STEM, Рщ.STRIPPED_CRIMSON_STEM)
         .put(Рщ.CRIMSON_HYPHAE, Рщ.STRIPPED_CRIMSON_HYPHAE)
         .build();
   }

   protected Чх(кЪ var1, float var2, float var3, ф9$西 var4) {
      super(var2, var3, var1, EFFECTIVE_ON_BLOCKS, var4);
   }

   @Override
   public float getDestroySpeed(мЕ var1, йщ var2) {
      щЩ var3 = var2.getMaterial();
      return EFFECTIVE_ON_MATERIALS.contains(var3) ? this.efficiency : super.getDestroySpeed(var1, var2);
   }

   @Override
   public _8 onItemUse(西П var1) {
      Вг var2 = var1.getWorld();
      цМ var3 = var1.getPos();
      йщ var4 = var2.getBlockState(var3);
      Лм var5 = (Лм)BLOCK_STRIPPING_MAP.get(var4.getBlock());
      if (var5 != null) {
         М3 var6 = var1.getPlayer();
         var2.playSound(var6, var3, фы.ITEM_AXE_STRIP, А衣.BLOCKS, 1.0F, 1.0F);
         if (!var2.isRemote) {
            var2.setBlockState(var3, (йщ)var5.getDefaultState().with(ЬВ.AXIS, (弟l$ы)var4.get(ЬВ.AXIS)), 11);
            if (var6 != null) {
               var1.getItem().damageItem(1, var6, var1x -> var1x.sendBreakAnimation(var1.getHand()));
            }
         }

         return _8.func_233537_a_(var2.isRemote);
      } else {
         return _8.PASS;
      }
   }
}
