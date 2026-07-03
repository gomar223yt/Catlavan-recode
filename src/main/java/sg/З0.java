package sg;

import java.lang.constant.Constable;

public enum З0 implements Constable, Comparable, аы, ЭТ, ът, ри {
   З0[] $VALUES;
   З0 INSTANCE;

   @Override
   public int apply(弟Ы var1, int var2, int var3, int var4, int var5, int var6) {
      if (ХЛ.isShallowOcean(var6)) {
         int var7 = 0;
         if (ХЛ.isShallowOcean(var2)) {
            var7++;
         }

         if (ХЛ.isShallowOcean(var3)) {
            var7++;
         }

         if (ХЛ.isShallowOcean(var5)) {
            var7++;
         }

         if (ХЛ.isShallowOcean(var4)) {
            var7++;
         }

         if (var7 > 3) {
            if (var6 == 44) {
               return 47;
            }

            if (var6 == 45) {
               return 48;
            }

            if (var6 == 0) {
               return 24;
            }

            if (var6 == 46) {
               return 49;
            }

            if (var6 == 10) {
               return 50;
            }

            return 24;
         }
      }

      return var6;
   }

   public static void _Л() {
      INSTANCE = new З0();
      $VALUES = $values();
   }
}
