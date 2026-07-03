package sg;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import java.util.function.Predicate;

public class дН implements Щм {
   _Ъ[] lootConditions;
   Predicate lootContext;
   static дН ANY_AND;

   public static JsonElement serializeConditionsIn(дН[] var0, цЗ var1) {
      if (var0.length == 0) {
         return JsonNull.INSTANCE;
      } else {
         JsonArray var2 = new JsonArray();

         for (дН var6 : var0) {
            var2.add(var6.serializeConditions(var1));
         }

         return var2;
      }
   }

   private дН(_Ъ[] var1) {
      this.lootConditions = var1;
      this.lootContext = АТ.and(var1);
   }

   private static дН fromJSONElement(String var0, 5м var1, JsonElement var2) {
      if (var2 != null && var2.isJsonArray()) {
         _Ъ[] var4 = var1.func_234050_a_(var2.getAsJsonArray(), var1.func_234049_a_().toString() + "/" + var0, 0у.field_237454_j_);
         return new дН(var4);
      } else {
         иЩ var3 = иЩ.deserialize(var2);
         return createAndFromEntityCondition(var3);
      }
   }

   public static дН deserializeJSONObject(JsonObject var0, String var1, 5м var2) {
      JsonElement var3 = var0.get(var1);
      return fromJSONElement(var1, var2, var3);
   }

   public static дН serializePredicate(_Ъ... var0) {
      return new дН(var0);
   }

   public static дН[] deserialize(JsonObject var0, String var1, 5м var2) {
      JsonElement var3 = var0.get(var1);
      if (var3 != null && !var3.isJsonNull()) {
         JsonArray var4 = 必Ь.getJsonArray(var3, var1);
         дН[] var5 = new дН[var4.size()];

         for (int var6 = 0; var6 < var4.size(); var6++) {
            var5[var6] = fromJSONElement(var1 + "[" + var6 + "]", var2, var4.get(var6));
         }

         return var5;
      } else {
         return new дН[0];
      }
   }

   public boolean testContext(9O var1) {
      return this.lootContext.test(var1);
   }

   public static void ХН() {
      ANY_AND = new дН(new _Ъ[0]);
   }

   public JsonElement serializeConditions(цЗ var1) {
      return (JsonElement)(this.lootConditions.length == 0 ? JsonNull.INSTANCE : var1.func_235681_a_(this.lootConditions));
   }

   public static дН createAndFromEntityCondition(иЩ var0) {
      if (var0 == иЩ.ANY) {
         return ANY_AND;
      } else {
         _Ъ var1 = КП.func_237477_a_(9O$西.THIS, var0).build();
         return new дН(new _Ъ[]{var1});
      }
   }
}
