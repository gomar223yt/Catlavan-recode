package sg;

import java.util.function.Predicate;

public class Щр implements Predicate {
   Лм block;

   public boolean test(йщ var1) {
      return var1 != null && var1.isIn(this.block);
   }

   public static Щр forBlock(Лм var0) {
      return new Щр(var0);
   }

   public Щр(Лм var1) {
      this.block = var1;
   }
}
