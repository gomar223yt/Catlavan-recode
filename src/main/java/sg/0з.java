package sg;

import java.util.function.Supplier;

public class 0з implements Supplier {
   Supplier supplier;
   Object value;

   public _з/* $VF was: 0з*/(Supplier var1) {
      this.supplier = var1;
   }

   public Object getValue() {
      Supplier var1 = this.supplier;
      if (var1 != null) {
         this.value = var1.get();
         this.supplier = null;
      }

      return this.value;
   }
}
