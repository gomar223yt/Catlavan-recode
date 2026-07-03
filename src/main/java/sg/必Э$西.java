package sg;

import java.util.Map.Entry;
import java.util.function.Function;

class 必Э$西 implements Function {
   private String func_235905_a_(ЩФ var1, Comparable var2) {
      return var1.getName(var2);
   }

   public String apply(Entry var1) {
      if (var1 == null) {
         return "<NULL>";
      } else {
         ЩФ var2 = (ЩФ)var1.getKey();
         return var2.getName() + "=" + this.func_235905_a_(var2, (Comparable)var1.getValue());
      }
   }
}
