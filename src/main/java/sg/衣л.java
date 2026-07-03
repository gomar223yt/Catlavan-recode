package sg;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;
import java.util.Map.Entry;
import java.util.function.Consumer;

public class 衣л implements Consumer {
   static 衣л EMPTY;
   List matchers;

   public JsonElement toJsonElement() {
      if (this == EMPTY) {
         return JsonNull.INSTANCE;
      } else {
         JsonObject var1 = new JsonObject();
         if (!this.matchers.isEmpty()) {
            this.matchers.forEach(var1x -> var1.add(var1x.getPropertyName(), var1x.toJsonElement()));
         }

         return var1;
      }
   }

   private 衣л(List var1) {
      this.matchers = ImmutableList.copyOf(var1);
   }

   private static д4 deserializeProperty(String var0, JsonElement var1) {
      if (var1.isJsonPrimitive()) {
         String var5 = var1.getAsString();
         return new lн(var0, var5);
      } else {
         JsonObject var2 = 必Ь.getJsonObject(var1, "value");
         String var3 = var2.has("min") ? getNullableString(var2.get("min")) : null;
         String var4 = var2.has("max") ? getNullableString(var2.get("max")) : null;
         return (д4)(var3 != null && var3.equals(var4) ? new lн(var0, var3) : new Ск(var0, var3, var4));
      }
   }

   public static 衣л deserializeProperties(JsonElement var0) {
      if (var0 != null && !var0.isJsonNull()) {
         JsonObject var1 = 必Ь.getJsonObject(var0, "properties");
         ArrayList var2 = Lists.newArrayList();

         for (Entry var4 : var1.entrySet()) {
            var2.add(deserializeProperty((String)var4.getKey(), (JsonElement)var4.getValue()));
         }

         return new 衣л(var2);
      } else {
         return EMPTY;
      }
   }

   private static String getNullableString(JsonElement var0) {
      return var0.isJsonNull() ? null : var0.getAsString();
   }

   public void forEachNotPresent(4ч var1, Consumer var2) {
      this.matchers.forEach(var2x -> var2x.runIfNotPresent(var1, var2));
   }

   public boolean matches(йщ var1) {
      return this.matchesAll(var1.getBlock().getStateContainer(), var1);
   }

   public boolean matches(Сй var1) {
      return this.matchesAll(var1.getFluid().getStateContainer(), var1);
   }

   public static void ЕУ() {
      EMPTY = new 衣л(ImmutableList.of());
   }

   public boolean matchesAll(4ч var1, 必Э var2) {
      for (д4 var4 : this.matchers) {
         if (!var4.test(var1, var2)) {
            return false;
         }
      }

      return true;
   }
}
