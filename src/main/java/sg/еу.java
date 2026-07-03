package sg;

import com.google.gson.JsonElement;
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import java.util.function.Function;
import java.util.function.Predicate;

public class еу extends х5 implements Predicate {
   static еу UNBOUNDED;
   Long minSquared;
   Long maxSquared;
   Number min;
   Number max;
   SimpleCommandExceptionType ERROR_SWAPPED;

   public static еу fromReader(StringReader var0) {
      return fromReader(var0, var0x -> var0x);
   }

   public static void КД() {
      UNBOUNDED = new еу((Integer)null, (Integer)null);
   }

   public static еу exactly(int var0) {
      return new еу(var0, var0);
   }

   private static Long square(Integer var0) {
      return var0 == null ? null : var0.longValue() * var0.longValue();
   }

   public static еу atLeast(int var0) {
      return new еу(var0, (Integer)null);
   }

   private еу(Integer var1, Integer var2) {
      super(var1, var2);
      this.minSquared = square(var1);
      this.maxSquared = square(var2);
   }

   public static еу fromReader(StringReader var0, Function var1) {
      return (еу)fromReader(var0, еу::create, Integer::parseInt, CommandSyntaxException.BUILT_IN_EXCEPTIONS::readerInvalidInt, var1);
   }

   public boolean test(int var1) {
      return this.min != null && (Integer)this.min > var1 ? false : this.max == null || (Integer)this.max >= var1;
   }

   private static еу create(StringReader var0, Integer var1, Integer var2) {
      if (var1 != null && var2 != null && var1 > var2) {
         throw ERROR_SWAPPED.createWithContext(var0);
      } else {
         return new еу(var1, var2);
      }
   }

   public static еу fromJson(JsonElement var0) {
      return (еу)fromJson(var0, UNBOUNDED, 必Ь::getInt, еу::new);
   }
}
