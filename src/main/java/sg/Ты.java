package sg;

import catlavan.util.CITProperties;
import java.util.Comparator;

class Ты implements Comparator {
   @Override
   public int compare(Object var1, Object var2) {
      CITProperties var3 = (CITProperties)var1;
      CITProperties var4 = (CITProperties)var2;
      if (var3.ЖЖ != var4.ЖЖ) {
         return var3.ЖЖ - var4.ЖЖ;
      } else if (var3.ЖК != var4.ЖК) {
         return var4.ЖК - var3.ЖК;
      } else {
         return !var3.ы1.equals(var4.ы1) ? var3.ы1.compareTo(var4.ы1) : var3.ыl.compareTo(var4.ыl);
      }
   }
}
