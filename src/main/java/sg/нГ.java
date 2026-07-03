package sg;

import java.lang.constant.Constable;
import java.util.List;

enum нГ implements Constable, Comparable {
   private нГ(String var3) {
   }

   @Override
   public void runAction(衣弟 var1, й2 var2, List var3) {
      List var4 = var2.func_218073_a(var1, Мк::new);
      var4.forEach(var1x -> {
         if (var1x instanceof Мк) {
            var3.forEach(var1xx -> ((Мк)var1x).add(var1xx.copy()));
         }
      });
   }
}
