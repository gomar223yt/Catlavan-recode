package sg;

import java.util.Objects;
import java.util.function.Consumer;

interface Шс {
   Шс field_216139_a;
   Шс field_216140_b;

   boolean expand(9O var1, Consumer var2);

   default Шс sequence(Шс var1) {
      Objects.requireNonNull(var1);
      return (var2, var3) -> this.expand(var2, var3) && var1.expand(var2, var3);
   }

   static void СЖ() {
      field_216139_a = (var0, var1) -> false;
      field_216140_b = (var0, var1) -> true;
   }

   default Шс alternate(Шс var1) {
      Objects.requireNonNull(var1);
      return (var2, var3) -> this.expand(var2, var3) || var1.expand(var2, var3);
   }
}
