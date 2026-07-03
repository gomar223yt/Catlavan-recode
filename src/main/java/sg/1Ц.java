package sg;

import com.google.common.collect.ImmutableList;
import java.lang.constant.Constable;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;

public enum 1Ц implements Constable, Comparable {
   1Ц[] $VALUES;
   float field_226514_f_;
   static List field_226513_e_;
   static 1Ц NONE = new 1Ц(1.0F);
   1Ц LOW;
   1Ц MEDIUM;
   1Ц HIGH;

   private _Ц/* $VF was: 1Ц*/(float var3) {
      this.field_226514_f_ = var3;
   }

   public static 1Ц func_226515_a_(float var0) {
      for (1Ц var2 : field_226513_e_) {
         if (var0 < var2.field_226514_f_) {
            return var2;
         }
      }

      return NONE;
   }

   public static void ГЛ() {
      NONE = new 1Ц(1.0F);
      LOW = new 1Ц(0.75F);
      MEDIUM = new 1Ц(0.5F);
      HIGH = new 1Ц(0.25F);
      $VALUES = $values();
      field_226513_e_ = Stream.of(values()).sorted(Comparator.comparingDouble(var0 -> (double)var0.field_226514_f_)).collect(ImmutableList.toImmutableList());
   }
}
