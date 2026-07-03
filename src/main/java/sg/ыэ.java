package sg;

import java.util.function.Consumer;

public class ыэ extends l4 implements Шс {
   до table;

   public static Ям builder(до var0) {
      return builder((var1, var2, var3, var4) -> new ыэ(var0, var1, var2, var3, var4));
   }

   public Ия func_230420_a_() {
      return йы.LOOT_TABLE;
   }

   @Override
   public void func_216154_a(Consumer var1, 9O var2) {
      ЬО var3 = var2.getLootTable(this.table);
      var3.recursiveGenerate(var2, var1);
   }

   @Override
   public void func_225579_a_(ъЫ var1) {
      if (var1.func_227532_a_(this.table)) {
         var1.addProblem("Table " + this.table + " is recursively called");
      } else {
         super.func_225579_a_(var1);
         ЬО var2 = var1.func_227539_c_(this.table);
         if (var2 == null) {
            var1.addProblem("Unknown loot table called " + this.table);
         } else {
            var2.validate(var1.func_227531_a_("->{" + this.table + "}", this.table));
         }
      }
   }

   private ыэ(до var1, int var2, int var3, _Ъ[] var4, Р西[] var5) {
      super(var2, var3, var4, var5);
      this.table = var1;
   }
}
