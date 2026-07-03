package sg;

import com.google.common.collect.Lists;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Random;
import java.util.Set;
import java.util.function.Function;

public class ЙВ extends Ol implements Function {
   Codec field_236884_a_;

   @Override
   public List func_230382_a_(щ弟 var1, Random var2, int var3, цМ var4, Set var5, сЮ var6, 6Г var7) {
      byte var8 = 5;
      int var9 = var3 + 2;
      int var10 = УХ.floor((double)var9 * 0.618);
      if (!var7.forcePlacement) {
         func_236909_a_(var1, var4.down());
      }

      double var11 = 1.0;
      int var13 = Math.min(1, УХ.floor(1.382 + Math.pow(1.0 * (double)var9 / 13.0, 2.0)));
      int var14 = var4.getY() + var10;
      int var15 = var9 - 5;
      ArrayList var16 = Lists.newArrayList();
      var16.add(new Х(var4.up(var15), var14));

      for (; var15 >= 0; var15--) {
         float var17 = this.func_236890_b_(var9, var15);
         if (!(var17 < 0.0F)) {
            for (int var18 = 0; var18 < var13; var18++) {
               double var19 = 1.0;
               double var21 = 1.0 * (double)var17 * ((double)var2.nextFloat() + 0.328);
               double var23 = (double)(var2.nextFloat() * 2.0F) * Math.PI;
               double var25 = var21 * Math.sin(var23) + 0.5;
               double var27 = var21 * Math.cos(var23) + 0.5;
               цМ var29 = var4.add(var25, (double)(var15 - 1), var27);
               цМ var30 = var29.up(5);
               if (this.func_236887_a_(var1, var2, var29, var30, false, var5, var6, var7)) {
                  int var31 = var4.getX() - var29.getX();
                  int var32 = var4.getZ() - var29.getZ();
                  double var33 = (double)var29.getY() - Math.sqrt((double)(var31 * var31 + var32 * var32)) * 0.381;
                  int var35 = var33 > (double)var14 ? var14 : (int)var33;
                  цМ var36 = new цМ(var4.getX(), var35, var4.getZ());
                  if (this.func_236887_a_(var1, var2, var36, var29, false, var5, var6, var7)) {
                     var16.add(new Х(var29, var36.getY()));
                  }
               }
            }
         }
      }

      this.func_236887_a_(var1, var2, var4, var4.up(var10), true, var5, var6, var7);
      this.func_236886_a_(var1, var2, var9, var4, var16, var5, var6, var7);
      ArrayList var37 = Lists.newArrayList();

      for (Х var39 : var16) {
         if (this.func_236885_a_(var9, var39.func_236894_a_() - var4.getY())) {
            var37.add(var39.field_236892_a_);
         }
      }

      return var37;
   }

   private boolean func_236885_a_(int var1, int var2) {
      return (double)var2 >= (double)var1 * 0.2;
   }

   private boolean func_236887_a_(щ弟 var1, Random var2, цМ var3, цМ var4, boolean var5, Set var6, сЮ var7, 6Г var8) {
      if (!var5 && Objects.equals(var3, var4)) {
         return true;
      } else {
         цМ var9 = var4.add(-var3.getX(), -var3.getY(), -var3.getZ());
         int var10 = this.func_236888_a_(var9);
         float var11 = (float)var9.getX() / (float)var10;
         float var12 = (float)var9.getY() / (float)var10;
         float var13 = (float)var9.getZ() / (float)var10;

         for (int var14 = 0; var14 <= var10; var14++) {
            цМ var15 = var3.add((double)(0.5F + (float)var14 * var11), (double)(0.5F + (float)var14 * var12), (double)(0.5F + (float)var14 * var13));
            if (var5) {
               func_236913_a_(var1, var15, (йщ)var8.trunkProvider.getBlockState(var2, var15).with(ЬВ.AXIS, this.func_236889_a_(var3, var15)), var7);
               var6.add(var15.toImmutable());
            } else if (!6м.func_236410_c_(var1, var15)) {
               return false;
            }
         }

         return true;
      }
   }

   public static void К弟() {
      field_236884_a_ = RecordCodecBuilder.create(var0 -> func_236915_a_(var0).apply(var0, ЙВ::new));
   }

   private float func_236890_b_(int var1, int var2) {
      if ((float)var2 < (float)var1 * 0.3F) {
         return -1.0F;
      } else {
         float var3 = (float)var1 / 2.0F;
         float var4 = var3 - (float)var2;
         float var5 = УХ.sqrt(var3 * var3 - var4 * var4);
         if (var4 == 0.0F) {
            var5 = var3;
         } else if (Math.abs(var4) >= var3) {
            return 0.0F;
         }

         return var5 * 0.5F;
      }
   }

   private void func_236886_a_(щ弟 var1, Random var2, int var3, цМ var4, List var5, Set var6, сЮ var7, 6Г var8) {
      for (Х var10 : var5) {
         int var11 = var10.func_236894_a_();
         цМ var12 = new цМ(var4.getX(), var11, var4.getZ());
         if (!var12.equals(var10.field_236892_a_.func_236763_a_()) && this.func_236885_a_(var3, var11 - var4.getY())) {
            this.func_236887_a_(var1, var2, var12, var10.field_236892_a_.func_236763_a_(), true, var6, var7, var8);
         }
      }
   }

   public ЙВ(int var1, int var2, int var3) {
      super(var1, var2, var3);
   }

   private int func_236888_a_(цМ var1) {
      int var2 = УХ.abs(var1.getX());
      int var3 = УХ.abs(var1.getY());
      int var4 = УХ.abs(var1.getZ());
      return Math.max(var2, Math.max(var3, var4));
   }

   private 弟l$ы func_236889_a_(цМ var1, цМ var2) {
      弟l$ы var3 = 弟l$ы.Y;
      int var4 = Math.abs(var2.getX() - var1.getX());
      int var5 = Math.abs(var2.getZ() - var1.getZ());
      int var6 = Math.max(var4, var5);
      if (var6 > 0) {
         if (var4 == var6) {
            var3 = 弟l$ы.X;
         } else {
            var3 = 弟l$ы.Z;
         }
      }

      return var3;
   }

   @Override
   protected М西 func_230381_a_() {
      return М西.FANCY_TRUNK_PLACER;
   }
}
