package sg;

import java.util.Arrays;
import java.util.HashSet;

public class _и {
   public static void _/* $VF was: 4*/(иЖ[] var0, иЖ[] var1) {
      HashSet var2 = new HashSet();

      for (int var3 = 0; var3 < var1.length; var3++) {
         иЖ var4 = var1[var3];
         var2.add(var4.getTranslationKey());
      }

      HashSet var7 = new HashSet<>(Arrays.asList(var0));
      var7.removeAll(Arrays.asList(var1));

      for (иЖ var5 : var7) {
         String var6 = var5.getTranslationKey();
         if (var2.contains(var6)) {
            var5.bind(Я4.INPUT_INVALID);
         }
      }
   }
}
