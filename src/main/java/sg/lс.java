package sg;

import java.lang.constant.Constable;
import java.util.List;

enum lс implements Constable, Comparable {
   private lс(String var3) {
   }

   @Override
   public void runAction(衣弟 var1, й2 var2, List var3) {
      List var4 = var2.func_218073_a(var1, ЛЛ::new);
      var4.forEach(var1x -> {
         if (var1x instanceof ЛЛ) {
            var3.forEach(var1xx -> {
               if (var1xx instanceof ЛЛ) {
                  ((ЛЛ)var1x).merge((ЛЛ)var1xx);
               }
            });
         }
      });
   }
}
