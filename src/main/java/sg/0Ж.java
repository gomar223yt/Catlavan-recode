package sg;

import java.lang.constant.Constable;
import java.util.Collection;

public interface 0Ж extends Constable, Comparable {
   0Ж AND;
   0Ж OR;

   static void _诶/* $VF was: 1诶*/() {
      AND = var0 -> {
         String[][] var1 = new String[var0.size()][];
         int var2 = 0;

         for (String var4 : var0) {
            var1[var2++] = new String[]{var4};
         }

         return var1;
      };
      OR = var0 -> new String[][]{var0.toArray(new String[0])};
   }

   String[][] createRequirements(Collection var1);
}
