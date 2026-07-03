package sg;

import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public abstract class х5 implements Predicate {
   Number min;
   Number max;
   SimpleCommandExceptionType ERROR_EMPTY;
   SimpleCommandExceptionType ERROR_SWAPPED;

   public JsonElement serialize() {
      if (this.isUnbounded()) {
         return JsonNull.INSTANCE;
      } else if (this.min != null && this.min.equals(this.max)) {
         return new JsonPrimitive(this.min);
      } else {
         JsonObject var1 = new JsonObject();
         if (this.min != null) {
            var1.addProperty("min", this.min);
         }

         if (this.max != null) {
            var1.addProperty("max", this.max);
         }

         return var1;
      }
   }

   private static Number readNumber(StringReader var0, Function var1, Supplier var2) {
      int var3 = var0.getCursor();

      while (var0.canRead() && isAllowedInputChat(var0)) {
         var0.skip();
      }

      String var4 = var0.getString().substring(var3, var0.getCursor());
      return var4.isEmpty() ? (Number)null : (Number)var1.apply(var4);
   }

   public boolean isUnbounded() {
      return this.min == null && this.max == null;
   }

   protected х5(Number var1, Number var2) {
      this.min = var1;
      this.max = var2;
   }

   public Number getMin() {
      return this.min;
   }

   public static void фЯ() {
      ERROR_EMPTY = new SimpleCommandExceptionType(new йа("argument.range.empty"));
      ERROR_SWAPPED = new SimpleCommandExceptionType(new йа("argument.range.swapped"));
   }

   public Number getMax() {
      return this.max;
   }

   protected static х5 fromJson(JsonElement var0, х5 var1, BiFunction var2, уЯ var3) {
      if (var0 == null || var0.isJsonNull()) {
         return var1;
      } else if (必Ь.isNumber(var0)) {
         Number var7 = (Number)var2.apply(var0, "value");
         return var3.create(var7, var7);
      } else {
         JsonObject var4 = 必Ь.getJsonObject(var0, "value");
         Number var5 = var4.has("min") ? (Number)var2.apply(var4.get("min"), "min") : null;
         Number var6 = var4.has("max") ? (Number)var2.apply(var4.get("max"), "max") : null;
         return var3.create(var5, var6);
      }
   }

   private static boolean isAllowedInputChat(StringReader var0) {
      char var1 = var0.peek();
      if ((var1 < '0' || var1 > '9') && var1 != '-') {
         return var1 != '.' ? false : !var0.canRead(2) || var0.peek(1) != '.';
      } else {
         return true;
      }
   }

   protected static х5 fromReader(StringReader var0, Э1 var1, Function var2, Supplier var3, Function var4) {
      if (!var0.canRead()) {
         throw ERROR_EMPTY.createWithContext(var0);
      } else {
         int var5 = var0.getCursor();
         Number var6 = (Number)optionallyFormat(readNumber(var0, var2, var3), var4);
         Number var7;
         if (var0.canRead(2) && var0.peek() == '.' && var0.peek(1) == '.') {
            var0.skip();
            var0.skip();
            var7 = (Number)optionallyFormat(readNumber(var0, var2, var3), var4);
            if (var6 == null && var7 == null) {
               throw ERROR_EMPTY.createWithContext(var0);
            }
         } else {
            var7 = var6;
         }

         if (var6 == null && var7 == null) {
            throw ERROR_EMPTY.createWithContext(var0);
         } else {
            return var1.create(var0, var6, var7);
         }
      }
   }

   private static Object optionallyFormat(Object var0, Function var1) {
      return var0 == null ? null : var1.apply(var0);
   }
}
