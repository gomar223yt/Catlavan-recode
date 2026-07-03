package sg;

import java.lang.constant.Constable;

public enum МЧ implements Constable, Comparable, аы, 5Н, рт {
   МЧ[] $VALUES;
   МЧ INSTANCE;

   @Override
   public int apply(弟Ы var1, 9ч var2, 9ч var3, int var4, int var5) {
      int var6 = var2.getValue(this.getOffsetX(var4), this.getOffsetZ(var5));
      int var7 = var3.getValue(this.getOffsetX(var4), this.getOffsetZ(var5));
      if (!ХЛ.isOcean(var6)) {
         return var6;
      } else {
         byte var8 = 8;
         byte var9 = 4;

         for (byte var10 = -8; var10 <= 8; var10 += 4) {
            for (byte var11 = -8; var11 <= 8; var11 += 4) {
               int var12 = var2.getValue(this.getOffsetX(var4 + var10), this.getOffsetZ(var5 + var11));
               if (!ХЛ.isOcean(var12)) {
                  if (var7 == 44) {
                     return 45;
                  }

                  if (var7 == 10) {
                     return 46;
                  }
               }
            }
         }

         if (var6 == 24) {
            if (var7 == 45) {
               return 48;
            }

            if (var7 == 0) {
               return 24;
            }

            if (var7 == 46) {
               return 49;
            }

            if (var7 == 10) {
               return 50;
            }
         }

         return var7;
      }
   }

   public static void рС() {
      INSTANCE = new МЧ();
      $VALUES = $values();
   }
}
