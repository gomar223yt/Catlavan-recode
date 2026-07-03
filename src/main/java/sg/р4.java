package sg;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Supplier;

interface р4 extends BiFunction, щй, Р西 {
   衣弟 createEmptyElement();

   default List func_218056_a(List var1) {
      return this.func_218057_a(var1, this::addMatchingElements);
   }

   void func_218054_a(衣弟 var1, Supplier var2, List var3);

   int func_218053_a(衣弟 var1);

   default List func_218052_a(List var1, Supplier var2) {
      return this.func_218057_a(var1, (var2x, var3) -> this.func_218054_a(var2x, var2, var3));
   }

   int func_218051_a(衣弟 var1, Supplier var2);

   default List func_218057_a(List var1, BiConsumer var2) {
      ArrayList var3 = Lists.newArrayList();

      for (衣弟 var5 : var1) {
         var2.accept(var5, var3);
      }

      return var3;
   }

   void addMatchingElements(衣弟 var1, List var2);
}
