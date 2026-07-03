package sg;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonSyntaxException;
import java.util.Map;
import java.util.function.BiFunction;

public class ЪК implements BiFunction {
   static ЪК[] enchantments;
   ЪК ANY;
   жЭ enchantment;
   еу levels;

   public static ЪК[] deserializeArray(JsonElement var0) {
      if (var0 != null && !var0.isJsonNull()) {
         JsonArray var1 = 必Ь.getJsonArray(var0, "enchantments");
         ЪК[] var2 = new ЪК[var1.size()];

         for (int var3 = 0; var3 < var2.length; var3++) {
            var2[var3] = deserialize(var1.get(var3));
         }

         return var2;
      } else {
         return enchantments;
      }
   }

   public JsonElement serialize() {
      if (this == ANY) {
         return JsonNull.INSTANCE;
      } else {
         JsonObject var1 = new JsonObject();
         if (this.enchantment != null) {
            var1.addProperty("enchantment", 2У.ENCHANTMENT.getKey(this.enchantment).toString());
         }

         var1.add("levels", this.levels.serialize());
         return var1;
      }
   }

   public static void ЮК() {
      ANY = new ЪК();
      enchantments = new ЪК[0];
   }

   public ЪК(жЭ var1, еу var2) {
      this.enchantment = var1;
      this.levels = var2;
   }

   public static ЪК deserialize(JsonElement var0) {
      if (var0 != null && !var0.isJsonNull()) {
         JsonObject var1 = 必Ь.getJsonObject(var0, "enchantment");
         жЭ var2 = null;
         if (var1.has("enchantment")) {
            до var3 = new до(必Ь.getString(var1, "enchantment"));
            var2 = (жЭ)2У.ENCHANTMENT.getOptional(var3).orElseThrow(() -> new JsonSyntaxException("Unknown enchantment '" + var3 + "'"));
         }

         еу var4 = еу.fromJson(var1.get("levels"));
         return new ЪК(var2, var4);
      } else {
         return ANY;
      }
   }

   public boolean test(Map var1) {
      if (this.enchantment != null) {
         if (!var1.containsKey(this.enchantment)) {
            return false;
         }

         int var2 = (Integer)var1.get(this.enchantment);
         if (this.levels != null && !this.levels.test(var2)) {
            return false;
         }
      } else if (this.levels != null) {
         for (Integer var3 : var1.values()) {
            if (this.levels.test(var3)) {
               return true;
            }
         }

         return false;
      }

      return true;
   }

   public ЪК() {
      this.enchantment = null;
      this.levels = еу.UNBOUNDED;
   }
}
