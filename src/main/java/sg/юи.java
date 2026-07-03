package sg;

import java.util.function.Function;
import java.util.function.Supplier;

public class юи implements Supplier {
   public static Ды func_242381_a(ю3 var0, double var1, double var3, double var5, ск var7, 衣й var8) {
      if (func_234630_a_(var3)) {
         Ды var9 = new Ды(var1, var3, var5);
         if (func_234631_a_(var0, var7, var7.getPoseAABB(var8).offset(var9))) {
            return var9;
         }
      }

      return null;
   }

   public static double func_242383_a(цМ var0, int var1, Function var2) {
      цМ$Л var3 = var0.toMutable();
      int var4 = 0;

      while (var4 < var1) {
         9Ы var5 = (9Ы)var2.apply(var3);
         if (!var5.isEmpty()) {
            return (double)(var0.getY() + var4) + var5.getStart(弟l$ы.Y);
         }

         var4++;
         var3.move(弟l.UP);
      }

      return Double.POSITIVE_INFINITY;
   }

   public static boolean func_234630_a_(double var0) {
      return !Double.isInfinite(var0) && var0 < 1.0;
   }

   public static boolean func_234631_a_(ю3 var0, ск var1, эл var2) {
      return var0.getCollisionShapes(var1, var2).allMatch(9Ы::isEmpty);
   }

   public static Ды func_242379_a(1Х var0, ю3 var1, цМ var2, boolean var3) {
      if (var3 && var0.func_233597_a_(var1.getBlockState(var2))) {
         return null;
      } else {
         double var4 = var1.func_242402_a(func_242380_a(var1, var2), () -> func_242380_a(var1, var2.down()));
         if (!func_234630_a_(var4)) {
            return null;
         } else if (var3 && var4 <= 0.0 && var0.func_233597_a_(var1.getBlockState(var2.down()))) {
            return null;
         } else {
            Ды var6 = Ды.copyCenteredWithVerticalOffset(var2, var4);
            return var1.getCollisionShapes((ЪЮ)null, var0.getSize().func_242286_a(var6)).allMatch(9Ы::isEmpty) ? var6 : null;
         }
      }
   }

   public static 9Ы func_242380_a(O0 var0, цМ var1) {
      йщ var2 = var0.getBlockState(var1);
      return var2.isIn(Еи.CLIMBABLE) || var2.getBlock() instanceof 诶l && var2.get(诶l.OPEN) ? OЯ.empty() : var2.getCollisionShape(var0, var1);
   }

   public static int[][] func_234632_a_(弟l var0) {
      弟l var1 = var0.rotateY();
      弟l var2 = var1.getOpposite();
      弟l var3 = var0.getOpposite();
      return new int[][]{
         {var1.getXOffset(), var1.getZOffset()},
         {var2.getXOffset(), var2.getZOffset()},
         {var3.getXOffset() + var1.getXOffset(), var3.getZOffset() + var1.getZOffset()},
         {var3.getXOffset() + var2.getXOffset(), var3.getZOffset() + var2.getZOffset()},
         {var0.getXOffset() + var1.getXOffset(), var0.getZOffset() + var1.getZOffset()},
         {var0.getXOffset() + var2.getXOffset(), var0.getZOffset() + var2.getZOffset()},
         {var3.getXOffset(), var3.getZOffset()},
         {var0.getXOffset(), var0.getZOffset()}
      };
   }
}
