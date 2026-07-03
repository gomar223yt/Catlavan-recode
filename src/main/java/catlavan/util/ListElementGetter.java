package catlavan.util;

import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.function.Function;
import sg.ЭЩ;

public class ListElementGetter implements Function {
   public static ЭЩ getAt(ImmutableList var0, int var1) {
      if (var0 == null) {
         return null;
      } else if (var1 < 0) {
         return null;
      } else {
         return var1 >= var0.size() ? null : (ЭЩ)var0.get(var1);
      }
   }

   public static ЭЩ getAt(Iterator var0, int var1) {
      if (var0 == null) {
         return null;
      } else if (var1 < 0) {
         return null;
      } else {
         for (int var2 = 0; var2 < var1; var2++) {
            if (!var0.hasNext()) {
               return null;
            }

            ЭЩ var3 = (ЭЩ)var0.next();
         }

         return !var0.hasNext() ? null : (ЭЩ)var0.next();
      }
   }
}
