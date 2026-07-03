package sg;

import com.google.common.collect.ImmutableSet;
import com.mojang.serialization.Codec;
import java.util.BitSet;
import java.util.Random;
import java.util.Set;
import java.util.function.Function;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class оЬ extends Дl implements Function {
   Сй WATER;
   Set carvableBlocks = ImmutableSet.of(
      Рщ.STONE,
      Рщ.GRANITE,
      Рщ.DIORITE,
      Рщ.ANDESITE,
      Рщ.DIRT,
      Рщ.COARSE_DIRT,
      new Лм[]{
         Рщ.PODZOL,
         Рщ.GRASS_BLOCK,
         Рщ.TERRACOTTA,
         Рщ.WHITE_TERRACOTTA,
         Рщ.ORANGE_TERRACOTTA,
         Рщ.MAGENTA_TERRACOTTA,
         Рщ.LIGHT_BLUE_TERRACOTTA,
         Рщ.YELLOW_TERRACOTTA,
         Рщ.LIME_TERRACOTTA,
         Рщ.PINK_TERRACOTTA,
         Рщ.GRAY_TERRACOTTA,
         Рщ.LIGHT_GRAY_TERRACOTTA,
         Рщ.CYAN_TERRACOTTA,
         Рщ.PURPLE_TERRACOTTA,
         Рщ.BLUE_TERRACOTTA,
         Рщ.BROWN_TERRACOTTA,
         Рщ.GREEN_TERRACOTTA,
         Рщ.RED_TERRACOTTA,
         Рщ.BLACK_TERRACOTTA,
         Рщ.SANDSTONE,
         Рщ.RED_SANDSTONE,
         Рщ.MYCELIUM,
         Рщ.SNOW,
         Рщ.SAND,
         Рщ.GRAVEL,
         Рщ.WATER,
         Рщ.LAVA,
         Рщ.OBSIDIAN,
         Рщ.AIR,
         Рщ.CAVE_AIR,
         Рщ.PACKED_ICE
      }
   );

   protected static boolean func_222728_a(
      ТЦ var0, чы var1, BitSet var2, Random var3, цМ$Л var4, int var5, int var6, int var7, int var8, int var9, int var10, int var11, int var12
   ) {
      if (var11 >= var5) {
         return false;
      } else {
         int var13 = var10 | var12 << 4 | var11 << 8;
         if (var2.get(var13)) {
            return false;
         } else {
            var2.set(var13);
            var4.setPos(var8, var11, var9);
            йщ var14 = var1.getBlockState(var4);
            if (!var0.isCarvable(var14)) {
               return false;
            } else if (var11 == 10) {
               float var20 = var3.nextFloat();
               if ((double)var20 < 0.25) {
                  var1.setBlockState(var4, Рщ.MAGMA_BLOCK.getDefaultState(), false);
                  var1.getBlocksToBeTicked().scheduleTick(var4, Рщ.MAGMA_BLOCK, 0);
               } else {
                  var1.setBlockState(var4, Рщ.OBSIDIAN.getDefaultState(), false);
               }

               return true;
            } else if (var11 < 10) {
               var1.setBlockState(var4, Рщ.LAVA.getDefaultState(), false);
               return false;
            } else {
               boolean var15 = false;

               for (弟l var17 : 弟l$Б.HORIZONTAL) {
                  int var18 = var8 + var17.getXOffset();
                  int var19 = var9 + var17.getZOffset();
                  if (var18 >> 4 != var6 || var19 >> 4 != var7 || var1.getBlockState(var4.setPos(var18, var11, var19)).isAir()) {
                     var1.setBlockState(var4, WATER.getBlockState(), false);
                     var1.getFluidsToBeTicked().scheduleTick(var4, WATER.getFluid(), 0);
                     var15 = true;
                     break;
                  }
               }

               var4.setPos(var8, var11, var9);
               if (!var15) {
                  var1.setBlockState(var4, WATER.getBlockState(), false);
                  return true;
               } else {
                  return true;
               }
            }
         }
      }
   }

   public оЬ(Codec var1) {
      super(var1, 256);
   }

   @Override
   protected boolean func_230358_a_(
      чы var1,
      Function var2,
      BitSet var3,
      Random var4,
      цМ$Л var5,
      цМ$Л var6,
      цМ$Л var7,
      int var8,
      int var9,
      int var10,
      int var11,
      int var12,
      int var13,
      int var14,
      int var15,
      MutableBoolean var16
   ) {
      return func_222728_a(this, var1, var3, var4, var5, var8, var9, var10, var11, var12, var13, var14, var15);
   }

   @Override
   protected boolean func_222700_a(чы var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
      return false;
   }
}
