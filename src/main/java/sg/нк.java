package sg;

import com.google.common.collect.Lists;
import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSyntaxException;
import java.util.ArrayList;

public class нк extends ЬЛ implements 弟5 {
   public 4Е deserialize(JsonObject var1, JsonDeserializationContext var2, _Ъ[] var3) {
      ArrayList var4 = Lists.newArrayList();
      if (var1.has("enchantments")) {
         for (JsonElement var6 : 必Ь.getJsonArray(var1, "enchantments")) {
            String var7 = 必Ь.getString(var6, "enchantment");
            жЭ var8 = (жЭ)2У.ENCHANTMENT.getOptional(new до(var7)).orElseThrow(() -> new JsonSyntaxException("Unknown enchantment '" + var7 + "'"));
            var4.add(var8);
         }
      }

      return new 4Е(var3, var4);
   }

   public void serialize(JsonObject var1, 4Е var2, JsonSerializationContext var3) {
      super.serialize(var1, (Кя)var2, var3);
      if (!var2.enchantments.isEmpty()) {
         JsonArray var4 = new JsonArray();

         for (жЭ var6 : var2.enchantments) {
            до var7 = 2У.ENCHANTMENT.getKey(var6);
            if (var7 == null) {
               throw new IllegalArgumentException("Don't know how to serialize enchantment " + var6);
            }

            var4.add(new JsonPrimitive(var7.toString()));
         }

         var1.add("enchantments", var4);
      }
   }
}
