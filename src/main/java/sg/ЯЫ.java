package sg;

import com.google.gson.JsonElement;
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import java.util.function.Function;
import java.util.function.Predicate;

public class ЯЫ extends х5 implements Predicate {
   Double minSquared;
   Double maxSquared;
   SimpleCommandExceptionType ERROR_SWAPPED;
   Number min;
   Number max;
   static ЯЫ UNBOUNDED;

   public static ЯЫ atLeast(float var0) {
      return new ЯЫ(var0, (Float)null);
   }

   public static ЯЫ fromReader(StringReader var0) {
      return fromReader(var0, var0x -> var0x);
   }

   public boolean testSquared(double var1) {
      return this.minSquared != null && this.minSquared > var1 ? false : this.maxSquared == null || !(this.maxSquared < var1);
   }

   private ЯЫ(Float var1, Float var2) {
      super(var1, var2);
      this.minSquared = square(var1);
      this.maxSquared = square(var2);
   }

   private static ЯЫ create(StringReader var0, Float var1, Float var2) {
      if (var1 != null && var2 != null && var1 > var2) {
         throw ERROR_SWAPPED.createWithContext(var0);
      } else {
         return new ЯЫ(var1, var2);
      }
   }

   public boolean test(float var1) {
      return this.min != null && (Float)this.min > var1 ? false : this.max == null || !((Float)this.max < var1);
   }

   public static ЯЫ fromJson(JsonElement var0) {
      return (ЯЫ)fromJson(var0, UNBOUNDED, 必Ь::getFloat, ЯЫ::new);
   }

   public static ЯЫ fromReader(StringReader var0, Function var1) {
      return (ЯЫ)fromReader(var0, ЯЫ::create, Float::parseFloat, CommandSyntaxException.BUILT_IN_EXCEPTIONS::readerInvalidFloat, var1);
   }

   private static Double square(Float var0) {
      return var0 == null ? null : var0.doubleValue() * var0.doubleValue();
   }

   public static void ыя() {
      UNBOUNDED = new ЯЫ((Float)null, (Float)null);
   }
}
