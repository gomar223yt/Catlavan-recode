package sg;

import com.google.common.collect.Maps;
import java.util.Map;
import java.util.Objects;
import java.util.OptionalInt;
import java.util.function.Supplier;

public final class ЭП implements Supplier {
   String name;
   必я type;
   int keyCode;
   0з field_237518_d_;
   static Map REGISTRY;

   private ЭП(String var1, 必я var2, int var3) {
      this.name = var1;
      this.type = var2;
      this.keyCode = var3;
      this.field_237518_d_ = new 0з(() -> (щЖ)var2.field_237522_f_.apply(var3, var1));
      REGISTRY.put(var1, this);
   }

   public String getTranslationKey() {
      return this.name;
   }

   public int getKeyCode() {
      return this.keyCode;
   }

   @Override
   public String toString() {
      return this.name;
   }

   @Override
   public int hashCode() {
      return Objects.hash(this.type, this.keyCode);
   }

   public 必я getType() {
      return this.type;
   }

   public щЖ func_237520_d_() {
      return (щЖ)this.field_237518_d_.getValue();
   }

   public static void А必() {
      REGISTRY = Maps.newHashMap();
   }

   public int getValue() {
      return this.keyCode;
   }

   public OptionalInt func_241552_e_() {
      if (this.keyCode >= 48 && this.keyCode <= 57) {
         return OptionalInt.of(this.keyCode - 48);
      } else {
         return this.keyCode >= 320 && this.keyCode <= 329 ? OptionalInt.of(this.keyCode - 320) : OptionalInt.empty();
      }
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         ЭП var2 = (ЭП)var1;
         return this.keyCode == var2.keyCode && this.type == var2.type;
      } else {
         return false;
      }
   }
}
