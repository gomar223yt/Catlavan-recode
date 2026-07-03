package sg;

import java.util.function.Predicate;

public class кф implements Predicate {
   static double[] field_240806_a_;

   public static void тМ() {
      field_240806_a_ = new double[]{0.0, 1.0, 4.0, 6.0, 4.0, 1.0, 0.0};
   }

   public static Ды func_240807_a_(Ды var0, а_ var1) {
      int var2 = УХ.floor(var0.getX());
      int var3 = УХ.floor(var0.getY());
      int var4 = УХ.floor(var0.getZ());
      double var5 = var0.getX() - (double)var2;
      double var7 = var0.getY() - (double)var3;
      double var9 = var0.getZ() - (double)var4;
      double var11 = 0.0;
      Ды var13 = Ды.ZERO;

      for (int var14 = 0; var14 < 6; var14++) {
         double var15 = УХ.lerp(var5, field_240806_a_[var14 + 1], field_240806_a_[var14]);
         int var17 = var2 - 2 + var14;

         for (int var18 = 0; var18 < 6; var18++) {
            double var19 = УХ.lerp(var7, field_240806_a_[var18 + 1], field_240806_a_[var18]);
            int var21 = var3 - 2 + var18;

            for (int var22 = 0; var22 < 6; var22++) {
               double var23 = УХ.lerp(var9, field_240806_a_[var22 + 1], field_240806_a_[var22]);
               int var25 = var4 - 2 + var22;
               double var26 = var15 * var19 * var23;
               var11 += var26;
               var13 = var13.add(var1.fetch(var17, var21, var25).scale(var26));
            }
         }
      }

      return var13.scale(1.0 / var11);
   }
}
