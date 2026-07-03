package sg;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import java.util.function.Function;

public class ЕО implements Function {
   boolean relative;
   double value;
   SimpleCommandExceptionType EXPECTED_DOUBLE;
   SimpleCommandExceptionType EXPECTED_INT;

   public ЕО(boolean var1, double var2) {
      this.relative = var1;
      this.value = var2;
   }

   public static ЕО parseDouble(StringReader var0, boolean var1) {
      if (var0.canRead() && var0.peek() == '^') {
         throw РЖ.POS_MIXED_TYPES.createWithContext(var0);
      } else if (!var0.canRead()) {
         throw EXPECTED_DOUBLE.createWithContext(var0);
      } else {
         boolean var2 = isRelative(var0);
         int var3 = var0.getCursor();
         double var4 = var0.canRead() && var0.peek() != ' ' ? var0.readDouble() : 0.0;
         String var6 = var0.getString().substring(var3, var0.getCursor());
         if (var2 && var6.isEmpty()) {
            return new ЕО(true, 0.0);
         } else {
            if (!var6.contains(".") && !var2 && var1) {
               var4 += 0.5;
            }

            return new ЕО(var2, var4);
         }
      }
   }

   public static void Эв() {
      EXPECTED_DOUBLE = new SimpleCommandExceptionType(new йа("argument.pos.missing.double"));
      EXPECTED_INT = new SimpleCommandExceptionType(new йа("argument.pos.missing.int"));
   }

   public boolean isRelative() {
      return this.relative;
   }

   public double get(double var1) {
      return this.relative ? this.value + var1 : this.value;
   }

   public static ЕО parseInt(StringReader var0) {
      if (var0.canRead() && var0.peek() == '^') {
         throw РЖ.POS_MIXED_TYPES.createWithContext(var0);
      } else if (!var0.canRead()) {
         throw EXPECTED_INT.createWithContext(var0);
      } else {
         boolean var1 = isRelative(var0);
         double var2;
         if (var0.canRead() && var0.peek() != ' ') {
            var2 = var1 ? var0.readDouble() : (double)var0.readInt();
         } else {
            var2 = 0.0;
         }

         return new ЕО(var1, var2);
      }
   }

   public static boolean isRelative(StringReader var0) {
      boolean var1;
      if (var0.peek() == '~') {
         var1 = true;
         var0.skip();
      } else {
         var1 = false;
      }

      return var1;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof ЕО)) {
         return false;
      } else {
         ЕО var2 = (ЕО)var1;
         return this.relative != var2.relative ? false : Double.compare(var2.value, this.value) == 0;
      }
   }

   @Override
   public int hashCode() {
      int var1 = this.relative ? 1 : 0;
      long var2 = Double.doubleToLongBits(this.value);
      return 31 * var1 + (int)(var2 ^ var2 >>> 32);
   }
}
