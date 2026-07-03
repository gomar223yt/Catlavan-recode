package sg;

import org.apache.commons.lang3.ArrayUtils;
import sg.пЯ.西;

public class Му extends Пр implements Шс {
   пЯ[] entries;
   Шс field_216139_a;

   public Ия func_230420_a_() {
      return йы.ALTERNATIVE;
   }

   public static хв builder(西... var0) {
      return new хв(var0);
   }

   Му(пЯ[] var1, _Ъ[] var2) {
      super(var1, var2);
   }

   @Override
   public void func_225579_a_(ъЫ var1) {
      super.func_225579_a_(var1);

      for (int var2 = 0; var2 < this.entries.length - 1; var2++) {
         if (ArrayUtils.isEmpty(this.entries[var2].conditions)) {
            var1.addProblem("Unreachable entry!");
         }
      }
   }

   @Override
   protected Шс combineChildren(Шс[] var1) {
      switch (var1.length) {
         case 0:
            return field_216139_a;
         case 1:
            return var1[0];
         case 2:
            return var1[0].alternate(var1[1]);
         default:
            return (var1x, var2) -> {
               for (Шс var6 : var1) {
                  if (var6.expand(var1x, var2)) {
                     return true;
                  }
               }

               return false;
            };
      }
   }
}
