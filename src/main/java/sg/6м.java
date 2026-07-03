package sg;

import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import com.mojang.serialization.Codec;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.OptionalInt;
import java.util.Random;
import java.util.Set;

public class 6м extends нЧ implements МЖ {
   public final boolean func_241855_a(Яу var1, Га var2, Random var3, цМ var4, 6Г var5) {
      HashSet var6 = Sets.newHashSet();
      HashSet var7 = Sets.newHashSet();
      HashSet var8 = Sets.newHashSet();
      сЮ var9 = сЮ.getNewBoundingBox();
      boolean var10 = this.place(var1, var3, var4, var6, var7, var9, var5);
      if (var9.minX <= var9.maxX && var10 && !var6.isEmpty()) {
         if (!var5.decorators.isEmpty()) {
            ArrayList var11 = Lists.newArrayList(var6);
            ArrayList var12 = Lists.newArrayList(var7);
            var11.sort(Comparator.comparingInt(3й::getY));
            var12.sort(Comparator.comparingInt(3й::getY));
            var5.decorators.forEach(var6x -> var6x.func_225576_a_(var1, var3, var11, var12, var8, var9));
         }

         Ц4 var13 = this.func_236403_a_(var1, var9, var6, var8);
         9П.func_222857_a(var1, 3, var13, var9.minX, var9.minY, var9.minZ);
         return true;
      } else {
         return false;
      }
   }

   public static boolean isAirOrLeavesAt(Вр var0, цМ var1) {
      return var0.hasBlockState(var1, var0x -> var0x.isAir() || var0x.isIn(Еи.LEAVES));
   }

   public static void func_236408_b_(ЩЧ var0, цМ var1, йщ var2) {
      var0.setBlockState(var1, var2, 19);
   }

   private Ц4 func_236403_a_(西Б var1, сЮ var2, Set var3, Set var4) {
      ArrayList var5 = Lists.newArrayList();
      с0 var6 = new с0(var2.getXSize(), var2.getYSize(), var2.getZSize());
      byte var7 = 6;

      for (int var8 = 0; var8 < 6; var8++) {
         var5.add(Sets.newHashSet());
      }

      цМ$Л var21 = new цМ$Л();

      for (цМ var10 : Lists.newArrayList(var4)) {
         if (var2.isVecInside(var10)) {
            var6.setFilled(var10.getX() - var2.minX, var10.getY() - var2.minY, var10.getZ() - var2.minZ, true, true);
         }
      }

      for (цМ var24 : Lists.newArrayList(var3)) {
         if (var2.isVecInside(var24)) {
            var6.setFilled(var24.getX() - var2.minX, var24.getY() - var2.minY, var24.getZ() - var2.minZ, true, true);
         }

         for (弟l var14 : 弟l.values()) {
            var21.setAndMove(var24, var14);
            if (!var3.contains(var21)) {
               йщ var15 = var1.getBlockState(var21);
               if (var15.hasProperty(Бм.DISTANCE_1_7)) {
                  ((Set)var5.get(0)).add(var21.toImmutable());
                  func_236408_b_(var1, var21, (йщ)var15.with(Бм.DISTANCE_1_7, Integer.valueOf(1)));
                  if (var2.isVecInside(var21)) {
                     var6.setFilled(var21.getX() - var2.minX, var21.getY() - var2.minY, var21.getZ() - var2.minZ, true, true);
                  }
               }
            }
         }
      }

      for (int var23 = 1; var23 < 6; var23++) {
         Set var25 = (Set)var5.get(var23 - 1);
         Set var26 = (Set)var5.get(var23);

         for (цМ var28 : var25) {
            if (var2.isVecInside(var28)) {
               var6.setFilled(var28.getX() - var2.minX, var28.getY() - var2.minY, var28.getZ() - var2.minZ, true, true);
            }

            for (弟l var17 : 弟l.values()) {
               var21.setAndMove(var28, var17);
               if (!var25.contains(var21) && !var26.contains(var21)) {
                  йщ var18 = var1.getBlockState(var21);
                  if (var18.hasProperty(Бм.DISTANCE_1_7)) {
                     int var19 = (Integer)var18.get(Бм.DISTANCE_1_7);
                     if (var19 > var23 + 1) {
                        йщ var20 = (йщ)var18.with(Бм.DISTANCE_1_7, Integer.valueOf(var23 + 1));
                        func_236408_b_(var1, var21, var20);
                        if (var2.isVecInside(var21)) {
                           var6.setFilled(var21.getX() - var2.minX, var21.getY() - var2.minY, var21.getZ() - var2.minZ, true, true);
                        }

                        var26.add(var21.toImmutable());
                     }
                  }
               }
            }
         }
      }

      return var6;
   }

   @Override
   protected void setBlockState(ЩЧ var1, цМ var2, йщ var3) {
      func_236408_b_(var1, var2, var3);
   }

   private boolean place(щ弟 var1, Random var2, цМ var3, Set var4, Set var5, сЮ var6, 6Г var7) {
      int var8 = var7.field_236678_g_.func_236917_a_(var2);
      int var9 = var7.field_236677_f_.func_230374_a_(var2, var8, var7);
      int var10 = var8 - var9;
      int var11 = var7.field_236677_f_.func_230376_a_(var2, var10);
      цМ var12;
      if (!var7.forcePlacement) {
         int var13 = var1.getHeight(必Ч$西.OCEAN_FLOOR, var3).getY();
         int var14 = var1.getHeight(必Ч$西.WORLD_SURFACE, var3).getY();
         if (var14 - var13 > var7.field_236680_i_) {
            return false;
         }

         int var15;
         if (var7.field_236682_l_ == 必Ч$西.OCEAN_FLOOR) {
            var15 = var13;
         } else if (var7.field_236682_l_ == 必Ч$西.WORLD_SURFACE) {
            var15 = var14;
         } else {
            var15 = var1.getHeight(var7.field_236682_l_, var3).getY();
         }

         var12 = new цМ(var3.getX(), var15, var3.getZ());
      } else {
         var12 = var3;
      }

      if (var12.getY() < 1 || var12.getY() + var8 + 1 > 256) {
         return false;
      } else if (!isDirtOrFarmlandAt(var1, var12.down())) {
         return false;
      } else {
         OptionalInt var16 = var7.field_236679_h_.func_236710_c_();
         int var17 = this.func_241521_a_(var1, var8, var12, var7);
         if (var17 < var8 && (!var16.isPresent() || var17 < var16.getAsInt())) {
            return false;
         } else {
            List var18 = var7.field_236678_g_.func_230382_a_(var1, var2, var17, var12, var4, var6, var7);
            var18.forEach(var8x -> var7.field_236677_f_.func_236752_a_(var1, var2, var7, var17, var8x, var9, var11, var5, var6));
            return true;
         }
      }
   }

   private int func_241521_a_(Вр var1, int var2, цМ var3, 6Г var4) {
      цМ$Л var5 = new цМ$Л();

      for (int var6 = 0; var6 <= var2 + 1; var6++) {
         int var7 = var4.field_236679_h_.func_230369_a_(var2, var6);

         for (int var8 = -var7; var8 <= var7; var8++) {
            for (int var9 = -var7; var9 <= var7; var9++) {
               var5.setAndOffset(var3, var8, var6, var9);
               if (!func_236410_c_(var1, var5) || !var4.field_236681_j_ && func_236414_e_(var1, var5)) {
                  return var6 - 2;
               }
            }
         }
      }

      return var2;
   }

   private static boolean isWaterAt(Вр var0, цМ var1) {
      return var0.hasBlockState(var1, var0x -> var0x.isIn(Рщ.WATER));
   }

   private static boolean isTallPlantAt(Вр var0, цМ var1) {
      return var0.hasBlockState(var1, var0x -> {
         щЩ var1x = var0x.getMaterial();
         return var1x == щЩ.TALL_PLANTS;
      });
   }

   private static boolean isDirtOrFarmlandAt(Вр var0, цМ var1) {
      return var0.hasBlockState(var1, var0x -> {
         Лм var1x = var0x.getBlock();
         return isDirt(var1x) || var1x == Рщ.FARMLAND;
      });
   }

   public static boolean func_236410_c_(Вр var0, цМ var1) {
      return isReplaceableAt(var0, var1) || var0.hasBlockState(var1, var0x -> var0x.isIn(Еи.LOGS));
   }

   private static boolean func_236414_e_(Вр var0, цМ var1) {
      return var0.hasBlockState(var1, var0x -> var0x.isIn(Рщ.VINE));
   }

   public static boolean isReplaceableAt(Вр var0, цМ var1) {
      return isAirOrLeavesAt(var0, var1) || isTallPlantAt(var0, var1) || isWaterAt(var0, var1);
   }

   public _м/* $VF was: 6м*/(Codec var1) {
      super(var1);
   }
}
