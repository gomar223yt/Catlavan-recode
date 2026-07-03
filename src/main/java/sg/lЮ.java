package sg;

import java.util.function.Supplier;

public final class lЮ implements Supplier {
   public static boolean hasMiningSpeedup(ск var0) {
      return var0.isPotionActive(кЕ.HASTE) || var0.isPotionActive(кЕ.CONDUIT_POWER);
   }

   public static String getPotionDurationString(хЛ var0, float var1) {
      if (var0.getIsPotionDurationMax()) {
         return "**:**";
      } else {
         int var2 = УХ.floor((float)var0.getDuration() * var1);
         return ЕУ.ticksToElapsedTime(var2);
      }
   }

   public static boolean canBreatheUnderwater(ск var0) {
      return var0.isPotionActive(кЕ.WATER_BREATHING) || var0.isPotionActive(кЕ.CONDUIT_POWER);
   }

   public static int getMiningSpeedup(ск var0) {
      int var1 = 0;
      int var2 = 0;
      if (var0.isPotionActive(кЕ.HASTE)) {
         var1 = var0.getActivePotionEffect(кЕ.HASTE).getAmplifier();
      }

      if (var0.isPotionActive(кЕ.CONDUIT_POWER)) {
         var2 = var0.getActivePotionEffect(кЕ.CONDUIT_POWER).getAmplifier();
      }

      return Math.max(var1, var2);
   }
}
