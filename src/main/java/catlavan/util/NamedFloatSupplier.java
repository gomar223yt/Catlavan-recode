package catlavan.util;

import java.util.function.Supplier;

final class NamedFloatSupplier implements Supplier {
   String name;
   float value;
   NamedFloatSupplier[] siblings;

   private NamedFloatSupplier(String var1, float var2) {
      this.name = var1;
      this.value = var2;
   }

   public static void reset() {
      siblings = new NamedFloatSupplier[0];
   }
}
