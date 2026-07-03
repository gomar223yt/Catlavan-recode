package sg;

import com.mojang.datafixers.DSL.TypeReference;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import com.mojang.datafixers.types.templates.Const.PrimitiveType;
import com.mojang.serialization.codecs.PrimitiveCodec;
import java.util.function.BiFunction;

public class СГ extends Schema implements BiFunction {
   static Type field_233456_b_;
   PrimitiveCodec field_233455_a_;

   public static String ensureNamespaced(String var0) {
      до var1 = до.tryCreate(var0);
      return var1 != null ? var1.toString() : var0;
   }

   public static Type func_233457_a_() {
      return field_233456_b_;
   }

   public Type getChoiceType(TypeReference var1, String var2) {
      return super.getChoiceType(var1, ensureNamespaced(var2));
   }

   public СГ(int var1, Schema var2) {
      super(var1, var2);
   }

   public static void Гц() {
      field_233455_a_ = new 07();
      field_233456_b_ = new PrimitiveType(field_233455_a_);
   }
}
