package sg;

import java.lang.constant.Constable;
import java.util.EnumSet;
import java.util.Set;

public enum а0 implements Constable, Comparable {
   а0[] $VALUES;
   int bit;
   а0 X;
   а0 Y;
   а0 Z;
   а0 Y_ROT;
   а0 X_ROT;

   private а0(int var3) {
      this.bit = var3;
   }

   private int getMask() {
      return 1 << this.bit;
   }

   private boolean isSet(int var1) {
      return (var1 & this.getMask()) == this.getMask();
   }

   public static Set unpack(int var0) {
      EnumSet var1 = EnumSet.noneOf(а0.class);

      for (а0 var5 : values()) {
         if (var5.isSet(var0)) {
            var1.add(var5);
         }
      }

      return var1;
   }

   public static int pack(Set var0) {
      int var1 = 0;

      for (а0 var3 : var0) {
         var1 |= var3.getMask();
      }

      return var1;
   }

   public static void Ы0() {
      X = new а0(0);
      Y = new а0(1);
      Z = new а0(2);
      Y_ROT = new а0(3);
      X_ROT = new а0(4);
      $VALUES = $values();
   }
}
