package sg;

import java.util.List;
import java.util.function.Supplier;

class Щн implements р4 {
   String field_218058_a;

   @Override
   public int func_218051_a(衣弟 var1, Supplier var2) {
      if (var1 instanceof ЛЛ) {
         ЛЛ var3 = (ЛЛ)var1;
         衣弟 var4 = (衣弟)var2.get();
         衣弟 var5 = var3.put(this.field_218058_a, var4);
         if (!var4.equals(var5)) {
            return 1;
         }
      }

      return 0;
   }

   public Щн(String var1) {
      this.field_218058_a = var1;
   }

   @Override
   public void addMatchingElements(衣弟 var1, List var2) {
      if (var1 instanceof ЛЛ) {
         衣弟 var3 = ((ЛЛ)var1).get(this.field_218058_a);
         if (var3 != null) {
            var2.add(var3);
         }
      }
   }

   @Override
   public void func_218054_a(衣弟 var1, Supplier var2, List var3) {
      if (var1 instanceof ЛЛ) {
         ЛЛ var4 = (ЛЛ)var1;
         衣弟 var5;
         if (var4.contains(this.field_218058_a)) {
            var5 = var4.get(this.field_218058_a);
         } else {
            var5 = (衣弟)var2.get();
            var4.put(this.field_218058_a, var5);
         }

         var3.add(var5);
      }
   }

   @Override
   public 衣弟 createEmptyElement() {
      return new ЛЛ();
   }

   @Override
   public int func_218053_a(衣弟 var1) {
      if (var1 instanceof ЛЛ) {
         ЛЛ var2 = (ЛЛ)var1;
         if (var2.contains(this.field_218058_a)) {
            var2.remove(this.field_218058_a);
            return 1;
         }
      }

      return 0;
   }
}
