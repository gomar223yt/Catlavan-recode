package sg;

import java.lang.constant.Constable;

public enum фД implements Constable, Comparable, аы, 5Н, рт {
   фД[] $VALUES;
   фД INSTANCE;

   @Override
   public int apply(弟Ы var1, 9ч var2, 9ч var3, int var4, int var5) {
      int var6 = var2.getValue(this.getOffsetX(var4), this.getOffsetZ(var5));
      int var7 = var3.getValue(this.getOffsetX(var4), this.getOffsetZ(var5));
      if (ХЛ.isOcean(var6)) {
         return var6;
      } else if (var7 == 7) {
         if (var6 == 12) {
            return 11;
         } else {
            return var6 != 14 && var6 != 15 ? var7 & 0xFF : 15;
         }
      } else {
         return var6;
      }
   }

   public static void _9/* $VF was: 19*/() {
      INSTANCE = new фД();
      $VALUES = $values();
   }
}
