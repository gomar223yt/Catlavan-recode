package sg;

import java.util.Map;
import java.util.Map.Entry;

public class ь6 implements AutoCloseable, Ж诶 {
   Map mapResourceValues;
   до location;

   boolean matchesOverride(мЕ var1, Э诶 var2, ск var3) {
      ф9 var4 = var1.getItem();

      for (Entry var6 : this.mapResourceValues.entrySet()) {
         фЧ var7 = чЭ.func_239417_a_(var4, (до)var6.getKey());
         if (var7 == null || var7.call(var1, var2, var3) < (Float)var6.getValue()) {
            return false;
         }
      }

      return true;
   }

   public ь6(до var1, Map var2) {
      this.location = var1;
      this.mapResourceValues = var2;
   }

   public до getLocation() {
      return this.location;
   }
}
