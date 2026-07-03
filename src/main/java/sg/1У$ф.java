package sg;

import java.lang.constant.Constable;

enum 1У$ф implements Constable, Comparable, НO {
   private _У$ф/* $VF was: 1У$ф*/(String var3) {
   }

   @Override
   public float getTemperatureAtPosition(цМ var1, float var2) {
      double var3 = 1У.FROZEN_TEMPERATURE_NOISE.noiseAt((double)var1.getX() * 0.05, (double)var1.getZ() * 0.05, false) * 7.0;
      double var5 = 1У.INFO_NOISE.noiseAt((double)var1.getX() * 0.2, (double)var1.getZ() * 0.2, false);
      double var7 = var3 + var5;
      if (var7 < 0.3) {
         double var9 = 1У.INFO_NOISE.noiseAt((double)var1.getX() * 0.09, (double)var1.getZ() * 0.09, false);
         if (var9 < 0.8) {
            return 0.2F;
         }
      }

      return var2;
   }
}
