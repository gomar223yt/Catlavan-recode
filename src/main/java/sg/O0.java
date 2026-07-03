package sg;

import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Stream;

public interface O0 {
   default double func_242402_a(9Ы var1, Supplier var2) {
      if (!var1.isEmpty()) {
         return var1.getEnd(弟l$ы.Y);
      } else {
         double var3 = ((9Ы)var2.get()).getEnd(弟l$ы.Y);
         return var3 >= 1.0 ? var3 - 1.0 : Double.NEGATIVE_INFINITY;
      }
   }

   default double func_242403_h(цМ var1) {
      return this.func_242402_a(this.getBlockState(var1).getCollisionShape(this, var1), () -> {
         цМ var2 = var1.down();
         return this.getBlockState(var2).getCollisionShape(this, var2);
      });
   }

   default 8衣 rayTraceBlocks(жФ var1) {
      return (8衣)doRayTrace(var1, (var1x, var2) -> {
         йщ var3 = this.getBlockState(var2);
         Сй var4 = this.getFluidState(var2);
         Ды var5 = var1x.getStartVec();
         Ды var6 = var1x.getEndVec();
         9Ы var7 = var1x.getBlockShape(var3, this, var2);
         8衣 var8 = this.rayTraceBlocks(var5, var6, var2, var7, var3);
         9Ы var9 = var1x.getFluidShape(var4, this, var2);
         8衣 var10 = var9.rayTrace(var5, var6, var2);
         double var11 = var8 == null ? Double.MAX_VALUE : var1x.getStartVec().squareDistanceTo(var8.getHitVec());
         double var13 = var10 == null ? Double.MAX_VALUE : var1x.getStartVec().squareDistanceTo(var10.getHitVec());
         return var11 <= var13 ? var8 : var10;
      }, var0 -> {
         Ды var1x = var0.getStartVec().subtract(var0.getEndVec());
         return 8衣.createMiss(var0.getEndVec(), 弟l.getFacingFromVector(var1x.x, var1x.y, var1x.z), new цМ(var0.getEndVec()));
      });
   }

   default int getLightValue(цМ var1) {
      return this.getBlockState(var1).getLightValue();
   }

   default 8衣 rayTraceBlocks(Ды var1, Ды var2, цМ var3, 9Ы var4, йщ var5) {
      8衣 var6 = var4.rayTrace(var1, var2, var3);
      if (var6 != null) {
         8衣 var7 = var5.getRayTraceShape(this, var3).rayTrace(var1, var2, var3);
         if (var7 != null && var7.getHitVec().subtract(var1).lengthSquared() < var6.getHitVec().subtract(var1).lengthSquared()) {
            return var6.withFace(var7.getFace());
         }
      }

      return var6;
   }

   default Stream func_234853_a_(эл var1) {
      return цМ.getAllInBox(var1).map(this::getBlockState);
   }

   йщ getBlockState(цМ var1);

   Сй getFluidState(цМ var1);

   static Object doRayTrace(жФ var0, BiFunction var1, Function var2) {
      Ды var3 = var0.getStartVec();
      Ды var4 = var0.getEndVec();
      if (var3.equals(var4)) {
         return var2.apply(var0);
      } else {
         double var5 = УХ.lerp(-1.0E-7, var4.x, var3.x);
         double var7 = УХ.lerp(-1.0E-7, var4.y, var3.y);
         double var9 = УХ.lerp(-1.0E-7, var4.z, var3.z);
         double var11 = УХ.lerp(-1.0E-7, var3.x, var4.x);
         double var13 = УХ.lerp(-1.0E-7, var3.y, var4.y);
         double var15 = УХ.lerp(-1.0E-7, var3.z, var4.z);
         int var17 = УХ.floor(var11);
         int var18 = УХ.floor(var13);
         int var19 = УХ.floor(var15);
         цМ$Л var20 = new цМ$Л(var17, var18, var19);
         Object var21 = var1.apply(var0, var20);
         if (var21 != null) {
            return var21;
         } else {
            double var22 = var5 - var11;
            double var24 = var7 - var13;
            double var26 = var9 - var15;
            int var28 = УХ.signum(var22);
            int var29 = УХ.signum(var24);
            int var30 = УХ.signum(var26);
            double var31 = var28 == 0 ? Double.MAX_VALUE : (double)var28 / var22;
            double var33 = var29 == 0 ? Double.MAX_VALUE : (double)var29 / var24;
            double var35 = var30 == 0 ? Double.MAX_VALUE : (double)var30 / var26;
            double var37 = var31 * (var28 > 0 ? 1.0 - УХ.frac(var11) : УХ.frac(var11));
            double var39 = var33 * (var29 > 0 ? 1.0 - УХ.frac(var13) : УХ.frac(var13));
            double var41 = var35 * (var30 > 0 ? 1.0 - УХ.frac(var15) : УХ.frac(var15));

            while (var37 <= 1.0 || var39 <= 1.0 || var41 <= 1.0) {
               if (var37 < var39) {
                  if (var37 < var41) {
                     var17 += var28;
                     var37 += var31;
                  } else {
                     var19 += var30;
                     var41 += var35;
                  }
               } else if (var39 < var41) {
                  var18 += var29;
                  var39 += var33;
               } else {
                  var19 += var30;
                  var41 += var35;
               }

               Object var43 = var1.apply(var0, var20.setPos(var17, var18, var19));
               if (var43 != null) {
                  return var43;
               }
            }

            return var2.apply(var0);
         }
      }
   }

   ев getTileEntity(цМ var1);

   default int getHeight() {
      return 256;
   }

   default int getMaxLightLevel() {
      return 15;
   }
}
