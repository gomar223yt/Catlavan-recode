package sg;

import java.util.List;
import java.util.function.Supplier;

public class ао implements Supplier {
   List field_242918_a;

   public List func_242919_a() {
      return this.field_242918_a;
   }

   public ао(List var1) {
      this.field_242918_a = var1;
   }

   @Override
   public String toString() {
      return "ProcessorList[" + this.field_242918_a + "]";
   }
}
