package sg;

import java.util.Collections;
import java.util.Enumeration;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Properties;
import java.util.Set;

public class 诶ы extends Properties implements Map {
   Set O = new LinkedHashSet();

   @Override
   public synchronized Enumeration keys() {
      return Collections.enumeration(this.keySet());
   }

   @Override
   public synchronized Object put(Object var1, Object var2) {
      if (var1 instanceof String) {
         var1 = ((String)var1).trim();
      }

      if (var2 instanceof String) {
         var2 = ((String)var2).trim();
      }

      this.O.add(var1);
      return super.put(var1, var2);
   }

   @Override
   public Set keySet() {
      Set var1 = super.keySet();
      this.O.retainAll(var1);
      return Collections.unmodifiableSet(this.O);
   }
}
