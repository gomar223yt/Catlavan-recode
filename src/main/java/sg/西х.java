package sg;

import com.google.common.collect.Maps;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.Predicate;

public class 西х implements Predicate {
   Map propertyPredicates = Maps.newHashMap();
   4ч blockstate;
   Predicate ANY;

   private 西х(4ч var1) {
      this.blockstate = var1;
   }

   public static 西х forBlock(Лм var0) {
      return new 西х(var0.getStateContainer());
   }

   public 西х where(ЩФ var1, Predicate var2) {
      if (!this.blockstate.getProperties().contains(var1)) {
         throw new IllegalArgumentException(this.blockstate + " cannot support property " + var1);
      } else {
         this.propertyPredicates.put(var1, var2);
         return this;
      }
   }

   protected boolean matches(йщ var1, ЩФ var2, Predicate var3) {
      Comparable var4 = var1.get(var2);
      return var3.test(var4);
   }

   public boolean test(йщ var1) {
      if (var1 != null && var1.getBlock().equals(this.blockstate.getOwner())) {
         if (this.propertyPredicates.isEmpty()) {
            return true;
         } else {
            for (Entry var3 : this.propertyPredicates.entrySet()) {
               if (!this.matches(var1, (ЩФ)var3.getKey(), (Predicate)var3.getValue())) {
                  return false;
               }
            }

            return true;
         }
      } else {
         return false;
      }
   }

   public static void ЪЦ() {
      ANY = var0 -> true;
   }
}
