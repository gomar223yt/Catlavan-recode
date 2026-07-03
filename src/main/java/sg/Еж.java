package sg;

import java.util.Map;
import java.util.function.Supplier;

class Еж extends ЖЦ implements Supplier {
   Map val$map;

   Еж(Map var1) {
      this.val$map = var1;
      super();
   }

   @Override
   public boolean func_230505_b_() {
      return false;
   }

   @Override
   public String func_230503_a_(String var1) {
      return this.val$map.getOrDefault(var1, var1);
   }

   @Override
   public и诶 func_241870_a(эГ var1) {
      return var1x -> var1.getComponentWithStyle((var1xx, var2) -> // $VF: Couldn't be decompiled, 衣8.EMPTY).isPresent();
   }

   @Override
   public boolean func_230506_b_(String var1) {
      return this.val$map.containsKey(var1);
   }
}
