package sg;

import com.google.common.collect.Maps;
import java.util.Collection;
import java.util.Map;
import java.util.function.Function;

public class 4ч$ф implements Function {
   Object owner;
   Map properties = Maps.newHashMap();

   private void validateProperty(ЩФ var1) {
      String var2 = var1.getName();
      if (!4ч.NAME_PATTERN.matcher(var2).matches()) {
         throw new IllegalArgumentException(this.owner + " has invalidly named property: " + var2);
      } else {
         Collection var3 = var1.getAllowedValues();
         if (var3.size() <= 1) {
            throw new IllegalArgumentException(this.owner + " attempted use property " + var2 + " with <= 1 possible values");
         } else {
            for (Comparable var5 : var3) {
               String var6 = var1.getName(var5);
               if (!4ч.NAME_PATTERN.matcher(var6).matches()) {
                  throw new IllegalArgumentException(this.owner + " has property: " + var2 + " with invalidly named value: " + var6);
               }
            }

            if (this.properties.containsKey(var2)) {
               throw new IllegalArgumentException(this.owner + " has duplicate property: " + var2);
            }
         }
      }
   }

   public 4ч$ф add(ЩФ... var1) {
      for (ЩФ var5 : var1) {
         this.validateProperty(var5);
         this.properties.put(var5.getName(), var5);
      }

      return this;
   }

   public 4ч func_235882_a_(Function var1, 4ч$西 var2) {
      return new 4ч(var1, this.owner, var2, this.properties);
   }

   public _ч$ф/* $VF was: 4ч$ф*/(Object var1) {
      this.owner = var1;
   }
}
