package sg;

import com.google.common.collect.ImmutableSet;
import com.mojang.serialization.Codec;
import java.util.BitSet;
import java.util.Random;
import java.util.Set;
import java.util.function.Function;
import java.util.function.Supplier;
import org.apache.commons.lang3.mutable.MutableBoolean;

public abstract class ТЦ implements Supplier {
   Сй LAVA;
   йщ CAVE_AIR;
   ТЦ CAVE;
   ТЦ field_236240_b_;
   ТЦ CANYON;
   ТЦ UNDERWATER_CANYON;
   ТЦ UNDERWATER_CAVE;
   йщ AIR;
   Сй WATER;
   Set carvableFluids;
   int maxHeight;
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
         Рщ.PACKED_ICE
      }
   );
   Codec field_236241_m_;

   public int func_222704_c() {
      return 4;
   }

   public 0Л func_242761_a(Ъб var1) {
      return new 0Л(this, var1);
   }

   public abstract boolean carveRegion(чы var1, Function var2, Random var3, int var4, int var5, int var6, int var7, int var8, BitSet var9, Ъб var10);

   protected abstract boolean func_222708_a(double var1, double var3, double var5, int var7);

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
      int var17 = var13 | var15 << 4 | var14 << 8;
      if (var3.get(var17)) {
         return false;
      } else {
         var3.set(var17);
         var5.setPos(var11, var14, var12);
         йщ var18 = var1.getBlockState(var5);
         йщ var19 = var1.getBlockState(var6.setAndMove(var5, 弟l.UP));
         if (var18.isIn(Рщ.GRASS_BLOCK) || var18.isIn(Рщ.MYCELIUM)) {
            var16.setTrue();
         }

         if (!this.canCarveBlock(var18, var19)) {
            return false;
         } else {
            if (var14 < 11) {
               var1.setBlockState(var5, LAVA.getBlockState(), false);
            } else {
               var1.setBlockState(var5, CAVE_AIR, false);
               if (var16.isTrue()) {
                  var7.setAndMove(var5, 弟l.DOWN);
                  if (var1.getBlockState(var7).isIn(Рщ.DIRT)) {
                     var1.setBlockState(var7, ((1У)var2.apply(var5)).getGenerationSettings().getSurfaceBuilderConfig().getTop(), false);
                  }
               }
            }

            return true;
         }
      }
   }

   protected boolean func_222702_a(int var1, int var2, double var3, double var5, int var7, int var8, float var9) {
      double var10 = (double)(var1 * 16 + 8);
      double var12 = (double)(var2 * 16 + 8);
      double var14 = var3 - var10;
      double var16 = var5 - var12;
      double var18 = (double)(var8 - var7);
      double var20 = (double)(var9 + 2.0F + 16.0F);
      return var14 * var14 + var16 * var16 - var18 * var18 <= var20 * var20;
   }

   public static void еЩ() {
      CAVE = register("cave", new Дl(фО.field_236576_b_, 256));
      field_236240_b_ = register("nether_cave", new вЛ(фО.field_236576_b_));
      CANYON = register("canyon", new Я必(фО.field_236576_b_));
      UNDERWATER_CANYON = register("underwater_canyon", new ю8(фО.field_236576_b_));
      UNDERWATER_CAVE = register("underwater_cave", new оЬ(фО.field_236576_b_));
      AIR = Рщ.AIR.getDefaultState();
      CAVE_AIR = Рщ.CAVE_AIR.getDefaultState();
      WATER = яЙ.WATER.getDefaultState();
      LAVA = яЙ.LAVA.getDefaultState();
   }

   protected boolean func_222700_a(чы var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
      цМ$Л var10 = new цМ$Л();

      for (int var11 = var4; var11 < var5; var11++) {
         for (int var12 = var8; var12 < var9; var12++) {
            for (int var13 = var6 - 1; var13 <= var7 + 1; var13++) {
               if (this.carvableFluids.contains(var1.getFluidState(var10.setPos(var11 + var2 * 16, var13, var12 + var3 * 16)).getFluid())) {
                  return true;
               }

               if (var13 != var7 + 1 && !this.isOnEdge(var4, var5, var8, var9, var11, var12)) {
                  var13 = var7;
               }
            }
         }
      }

      return false;
   }

   private boolean isOnEdge(int var1, int var2, int var3, int var4, int var5, int var6) {
      return var5 == var1 || var5 == var2 - 1 || var6 == var3 || var6 == var4 - 1;
   }

   private static ТЦ register(String var0, ТЦ var1) {
      return (ТЦ)2У.register(2У.CARVER, var0, var1);
   }

   protected boolean func_227208_a_(
      чы var1, Function var2, long var3, int var5, int var6, int var7, double var8, double var10, double var12, double var14, double var16, BitSet var18
   ) {
      Random var19 = new Random(var3 + (long)var6 + (long)var7);
      double var20 = (double)(var6 * 16 + 8);
      double var22 = (double)(var7 * 16 + 8);
      if (!(var8 < var20 - 16.0 - var14 * 2.0)
         && !(var12 < var22 - 16.0 - var14 * 2.0)
         && !(var8 > var20 + 16.0 + var14 * 2.0)
         && !(var12 > var22 + 16.0 + var14 * 2.0)) {
         int var24 = Math.max(УХ.floor(var8 - var14) - var6 * 16 - 1, 0);
         int var25 = Math.min(УХ.floor(var8 + var14) - var6 * 16 + 1, 16);
         int var26 = Math.max(УХ.floor(var10 - var16) - 1, 1);
         int var27 = Math.min(УХ.floor(var10 + var16) + 1, this.maxHeight - 8);
         int var28 = Math.max(УХ.floor(var12 - var14) - var7 * 16 - 1, 0);
         int var29 = Math.min(УХ.floor(var12 + var14) - var7 * 16 + 1, 16);
         if (this.func_222700_a(var1, var6, var7, var24, var25, var26, var27, var28, var29)) {
            return false;
         } else {
            boolean var30 = false;
            цМ$Л var31 = new цМ$Л();
            цМ$Л var32 = new цМ$Л();
            цМ$Л var33 = new цМ$Л();

            for (int var34 = var24; var34 < var25; var34++) {
               int var35 = var34 + var6 * 16;
               double var36 = ((double)var35 + 0.5 - var8) / var14;

               for (int var38 = var28; var38 < var29; var38++) {
                  int var39 = var38 + var7 * 16;
                  double var40 = ((double)var39 + 0.5 - var12) / var14;
                  if (!(var36 * var36 + var40 * var40 >= 1.0)) {
                     MutableBoolean var42 = new MutableBoolean(false);

                     for (int var43 = var27; var43 > var26; var43--) {
                        double var44 = ((double)var43 - 0.5 - var10) / var16;
                        if (!this.func_222708_a(var36, var44, var40, var43)) {
                           var30 |= this.func_230358_a_(
                              var1, var2, var18, var19, var31, var32, var33, var5, var6, var7, var35, var39, var34, var43, var38, var42
                           );
                        }
                     }
                  }
               }
            }

            return var30;
         }
      } else {
         return false;
      }
   }

   public abstract boolean shouldCarve(Random var1, int var2, int var3, Ъб var4);

   protected boolean canCarveBlock(йщ var1, йщ var2) {
      return this.isCarvable(var1) || (var1.isIn(Рщ.SAND) || var1.isIn(Рщ.GRAVEL)) && !var2.getFluidState().isTagged(оI.WATER);
   }

   protected boolean isCarvable(йщ var1) {
      return this.carvableBlocks.contains(var1.getBlock());
   }

   public ТЦ(Codec var1, int var2) {
      this.carvableFluids = ImmutableSet.of(яЙ.WATER);
      this.maxHeight = var2;
      this.field_236241_m_ = var1.fieldOf("config").xmap(this::func_242761_a, 0Л::func_242760_a).codec();
   }

   public Codec func_236244_c_() {
      return this.field_236241_m_;
   }
}
