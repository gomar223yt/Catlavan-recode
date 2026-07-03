package sg;

import java.util.Random;
import java.util.function.Predicate;
import java.util.function.ToDoubleFunction;

public class е7 implements Predicate {
   public static Ды findRandomTargetBlockAwayFrom(Гл var0, int var1, int var2, Ды var3) {
      Ды var4 = var0.getPositionVec().subtract(var3);
      return func_226339_a_(var0, var1, var2, 0, var4, true, (float) (Math.PI / 2), var0::getBlockPathWeight, false, 0, 0, true);
   }

   public static Ды func_226344_b_(Гл var0, int var1, int var2, int var3, Ды var4, double var5) {
      Ды var7 = var4.subtract(var0.getPosX(), var0.getPosY(), var0.getPosZ());
      return func_226339_a_(var0, var1, var2, var3, var7, false, var5, var0::getBlockPathWeight, true, 0, 0, false);
   }

   public static Ды func_223548_b(Гл var0, int var1, int var2, Ды var3) {
      Ды var4 = var0.getPositionVec().subtract(var3);
      return func_226339_a_(var0, var1, var2, 0, var4, false, (float) (Math.PI / 2), var0::getBlockPathWeight, true, 0, 0, true);
   }

   private static цМ func_226343_a_(Random var0, int var1, int var2, int var3, Ды var4, double var5) {
      if (var4 != null && !(var5 >= Math.PI)) {
         double var18 = УХ.atan2(var4.z, var4.x) - (float) (Math.PI / 2);
         double var19 = var18 + (double)(2.0F * var0.nextFloat() - 1.0F) * var5;
         double var11 = Math.sqrt(var0.nextDouble()) * (double)УХ.SQRT_2 * (double)var1;
         double var13 = -var11 * Math.sin(var19);
         double var15 = var11 * Math.cos(var19);
         if (!(Math.abs(var13) > (double)var1) && !(Math.abs(var15) > (double)var1)) {
            int var17 = var0.nextInt(2 * var2 + 1) - var2 + var3;
            return new цМ(var13, (double)var17, var15);
         } else {
            return null;
         }
      } else {
         int var7 = var0.nextInt(2 * var1 + 1) - var1;
         int var8 = var0.nextInt(2 * var2 + 1) - var2 + var3;
         int var9 = var0.nextInt(2 * var1 + 1) - var1;
         return new цМ(var7, var8, var9);
      }
   }

   public static Ды getLandPos(Гл var0, int var1, int var2) {
      return func_221024_a(var0, var1, var2, var0::getBlockPathWeight);
   }

   static цМ func_226342_a_(цМ var0, int var1, int var2, Predicate var3) {
      if (var1 < 0) {
         throw new IllegalArgumentException("aboveSolidAmount was " + var1 + ", expected >= 0");
      } else if (!var3.test(var0)) {
         return var0;
      } else {
         цМ var4 = var0.up();

         while (var4.getY() < var2 && var3.test(var4)) {
            var4 = var4.up();
         }

         цМ var5 = var4;

         while (var5.getY() < var2 && var5.getY() - var4.getY() < var1) {
            цМ var6 = var5.up();
            if (var3.test(var6)) {
               break;
            }

            var5 = var6;
         }

         return var5;
      }
   }

   public static Ды func_234133_a_(Гл var0, int var1, int var2, Ды var3) {
      Ды var4 = var3.subtract(var0.getPosX(), var0.getPosY(), var0.getPosZ());
      return func_226339_a_(var0, var1, var2, 0, var4, false, (float) (Math.PI / 2), var0::getBlockPathWeight, true, 0, 0, true);
   }

   public static Ды findAirTarget(Гл var0, int var1, int var2, Ды var3, float var4, int var5, int var6) {
      return func_226339_a_(var0, var1, var2, 0, var3, false, (double)var4, var0::getBlockPathWeight, true, var5, var6, true);
   }

   public static Ды func_221024_a(Гл var0, int var1, int var2, ToDoubleFunction var3) {
      return func_226339_a_(var0, var1, var2, 0, (Ды)null, false, 0.0, var3, true, 0, 0, true);
   }

   public static Ды findGroundTarget(Гл var0, int var1, int var2, int var3, Ды var4, double var5) {
      return func_226339_a_(var0, var1, var2, var3, var4, true, var5, var0::getBlockPathWeight, true, 0, 0, false);
   }

   private static Ды func_226339_a_(
      Гл var0, int var1, int var2, int var3, Ды var4, boolean var5, double var6, ToDoubleFunction var8, boolean var9, int var10, int var11, boolean var12
   ) {
      诶М var13 = var0.getNavigator();
      Random var14 = var0.getRNG();
      boolean var15;
      if (var0.detachHome()) {
         var15 = var0.getHomePosition().withinDistance(var0.getPositionVec(), (double)(var0.getMaximumHomeDistance() + (float)var1) + 1.0);
      } else {
         var15 = false;
      }

      boolean var16 = false;
      double var17 = Double.NEGATIVE_INFINITY;
      цМ var19 = var0.getPosition();

      for (int var20 = 0; var20 < 10; var20++) {
         цМ var21 = func_226343_a_(var14, var1, var2, var3, var4, var6);
         if (var21 != null) {
            int var22 = var21.getX();
            int var23 = var21.getY();
            int var24 = var21.getZ();
            if (var0.detachHome() && var1 > 1) {
               цМ var25 = var0.getHomePosition();
               if (var0.getPosX() > (double)var25.getX()) {
                  var22 -= var14.nextInt(var1 / 2);
               } else {
                  var22 += var14.nextInt(var1 / 2);
               }

               if (var0.getPosZ() > (double)var25.getZ()) {
                  var24 -= var14.nextInt(var1 / 2);
               } else {
                  var24 += var14.nextInt(var1 / 2);
               }
            }

            цМ var29 = new цМ((double)var22 + var0.getPosX(), (double)var23 + var0.getPosY(), (double)var24 + var0.getPosZ());
            if (var29.getY() >= 0
               && var29.getY() <= var0.world.getHeight()
               && (!var15 || var0.isWithinHomeDistanceFromPosition(var29))
               && (!var12 || var13.canEntityStandOnPos(var29))) {
               if (var9) {
                  var29 = func_226342_a_(
                     var29, var14.nextInt(var10 + 1) + var11, var0.world.getHeight(), var1x -> var0.world.getBlockState(var1x).getMaterial().isSolid()
                  );
               }

               if (var5 || !var0.world.getFluidState(var29).isTagged(оI.WATER)) {
                  lМ var26 = эЧ.func_237231_a_(var0.world, var29.toMutable());
                  if (var0.getPathPriority(var26) == 0.0F) {
                     double var27 = var8.applyAsDouble(var29);
                     if (var27 > var17) {
                        var17 = var27;
                        var19 = var29;
                        var16 = true;
                     }
                  }
               }
            }
         }
      }

      return var16 ? Ды.copyCenteredHorizontally(var19) : null;
   }

   public static Ды findRandomTarget(Гл var0, int var1, int var2) {
      return func_226339_a_(var0, var1, var2, 0, (Ды)null, true, (float) (Math.PI / 2), var0::getBlockPathWeight, false, 0, 0, true);
   }

   public static Ды findRandomTargetBlockTowards(Гл var0, int var1, int var2, Ды var3) {
      Ды var4 = var3.subtract(var0.getPosX(), var0.getPosY(), var0.getPosZ());
      return func_226339_a_(var0, var1, var2, 0, var4, true, (float) (Math.PI / 2), var0::getBlockPathWeight, false, 0, 0, true);
   }

   public static Ды findRandomTargetTowardsScaled(Гл var0, int var1, int var2, Ды var3, double var4) {
      Ды var6 = var3.subtract(var0.getPosX(), var0.getPosY(), var0.getPosZ());
      return func_226339_a_(var0, var1, var2, 0, var6, true, var4, var0::getBlockPathWeight, false, 0, 0, true);
   }
}
