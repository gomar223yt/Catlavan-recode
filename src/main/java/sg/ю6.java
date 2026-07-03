package sg;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import java.util.function.Function;
import java.util.function.Predicate;

public class ю6 implements Predicate {
   Float max;
   SimpleCommandExceptionType ERROR_INTS_ONLY;
   Float min;
   ю6 UNBOUNDED;

   public Float getMax() {
      return this.max;
   }

   private static boolean isValidNumber(StringReader var0, boolean var1) {
      char var2 = var0.peek();
      if ((var2 < '0' || var2 > '9') && var2 != '-') {
         return var1 && var2 == '.' ? !var0.canRead(2) || var0.peek(1) != '.' : false;
      } else {
         return true;
      }
   }

   public static ю6 fromReader(StringReader var0, boolean var1, Function var2) {
      if (!var0.canRead()) {
         throw х5.ERROR_EMPTY.createWithContext(var0);
      } else {
         int var3 = var0.getCursor();
         Float var4 = map(fromReader(var0, var1), var2);
         Float var5;
         if (var0.canRead(2) && var0.peek() == '.' && var0.peek(1) == '.') {
            var0.skip();
            var0.skip();
            var5 = map(fromReader(var0, var1), var2);
            if (var4 == null && var5 == null) {
               var0.setCursor(var3);
               throw х5.ERROR_EMPTY.createWithContext(var0);
            }
         } else {
            if (!var1 && var0.canRead() && var0.peek() == '.') {
               var0.setCursor(var3);
               throw ERROR_INTS_ONLY.createWithContext(var0);
            }

            var5 = var4;
         }

         if (var4 == null && var5 == null) {
            var0.setCursor(var3);
            throw х5.ERROR_EMPTY.createWithContext(var0);
         } else {
            return new ю6(var4, var5);
         }
      }
   }

   private static Float fromReader(StringReader var0, boolean var1) {
      int var2 = var0.getCursor();

      while (var0.canRead() && isValidNumber(var0, var1)) {
         var0.skip();
      }

      String var3 = var0.getString().substring(var2, var0.getCursor());
      return var3.isEmpty() ? null : Float.parseFloat(var3);
   }

   private static Float map(Float var0, Function var1) {
      return var0 == null ? null : (Float)var1.apply(var0);
   }

   public ю6(Float var1, Float var2) {
      this.min = var1;
      this.max = var2;
   }

   public Float getMin() {
      return this.min;
   }

   public static void АЪ() {
      UNBOUNDED = new ю6((Float)null, (Float)null);
      ERROR_INTS_ONLY = new SimpleCommandExceptionType(new йа("argument.range.ints"));
   }
}
