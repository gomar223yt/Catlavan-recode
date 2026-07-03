package sg;

import com.google.common.collect.ImmutableList;
import it.unimi.dsi.fastutil.ints.Int2IntFunction;
import java.util.List;

public interface и诶 extends Comparable {
   и诶 field_242232_a;

   static и诶 fromString(String var0, 衣8 var1) {
      return var0.isEmpty() ? field_242232_a : var2 -> Я.func_238341_a_(var0, var1, var2);
   }

   boolean accept(хА var1);

   static и诶 func_242247_b(List var0) {
      return var1 -> {
         for (и诶 var3 : var0) {
            if (!var3.accept(var1)) {
               return false;
            }
         }

         return true;
      };
   }

   static и诶 func_242234_a(и诶 var0, и诶 var1) {
      return func_242244_b(var0, var1);
   }

   static и诶 func_242241_a(List var0) {
      int var1 = var0.size();
      switch (var1) {
         case 0:
            return field_242232_a;
         case 1:
            return (и诶)var0.get(0);
         case 2:
            return func_242244_b((и诶)var0.get(0), (и诶)var0.get(1));
         default:
            return func_242247_b(ImmutableList.copyOf(var0));
      }
   }

   static и诶 func_242246_b(String var0, 衣8 var1, Int2IntFunction var2) {
      return var0.isEmpty() ? field_242232_a : var3 -> Я.func_238345_b_(var0, var1, func_242237_a(var3, var2));
   }

   static void сИ() {
      field_242232_a = var0 -> true;
   }

   static и诶 fromCodePoint(int var0, 衣8 var1) {
      return var2 -> var2.accept(0, var1, var0);
   }

   static хА func_242237_a(хА var0, Int2IntFunction var1) {
      return (var2, var3, var4) -> var0.accept(var2, var3, (Integer)var1.apply(var4));
   }

   static и诶 func_242244_b(и诶 var0, и诶 var1) {
      return var2 -> var0.accept(var2) && var1.accept(var2);
   }
}
