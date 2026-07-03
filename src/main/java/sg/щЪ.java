package sg;

import java.lang.constant.Constable;
import java.util.Arrays;
import java.util.Optional;

public enum щЪ implements Constable, Comparable, НO {
   static щЪ[] $VALUES = new щЪ[]{щЪ.ROLLABLE, щЪ.ALIGNED};
   String field_235672_c_;
   щЪ ROLLABLE;
   щЪ ALIGNED;

   private щЪ(String var3) {
      this.field_235672_c_ = var3;
   }

   @Override
   public String getString() {
      return this.field_235672_c_;
   }

   public static Optional func_235673_a_(String var0) {
      return Arrays.stream(values()).filter(var1 -> var1.getString().equals(var0)).findFirst();
   }

   public static void Ы9() {
      ROLLABLE = new щЪ("rollable");
      ALIGNED = new щЪ("aligned");
      $VALUES = $values();
   }
}
