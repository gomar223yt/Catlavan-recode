package sg;

import java.lang.constant.Constable;
import java.util.Arrays;
import java.util.Comparator;

public enum ЫЛ implements Constable, Comparable {
   static ЫЛ[] $VALUES;
   int field_238160_e_;
   String field_238161_f_;
   ЫЛ[] field_238159_d_;
   ЫЛ FAST;
   ЫЛ FANCY;
   ЫЛ FABULOUS;

   private ЫЛ(int var3, String var4) {
      this.field_238160_e_ = var3;
      this.field_238161_f_ = var4;
   }

   public int func_238162_a_() {
      return this.field_238160_e_;
   }

   public String func_238164_b_() {
      return this.field_238161_f_;
   }

   public ЫЛ func_238166_c_() {
      return func_238163_a_(this.func_238162_a_() + 1);
   }

   @Override
   public String toString() {
      switch (кн.$SwitchMap$net$minecraft$client$settings$GraphicsFanciness[this.ordinal()]) {
         case 1:
            return "fast";
         case 2:
            return "fancy";
         case 3:
            return "fabulous";
         default:
            throw new IllegalArgumentException();
      }
   }

   public static ЫЛ func_238163_a_(int var0) {
      return field_238159_d_[УХ.normalizeAngle(var0, field_238159_d_.length)];
   }

   public static void lа() {
      FAST = new ЫЛ(0, "options.graphics.fast");
      FANCY = new ЫЛ(1, "options.graphics.fancy");
      FABULOUS = new ЫЛ(2, "options.graphics.fabulous");
      $VALUES = $values();
      field_238159_d_ = Arrays.stream(values()).sorted(Comparator.comparingInt(ЫЛ::func_238162_a_)).toArray(ЫЛ[]::new);
   }
}
