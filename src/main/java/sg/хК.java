package sg;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSerializationContext;

public class хК extends ЬЛ implements 弟5 {
   public void serialize(JsonObject var1, п5 var2, JsonSerializationContext var3) {
      super.serialize(var1, (Кя)var2, var3);
      var1.addProperty("enchantment", 2У.ENCHANTMENT.getKey(var2.enchantment).toString());
      var1.addProperty("formula", var2.field_215877_d.func_216203_a().toString());
      JsonObject var4 = new JsonObject();
      var2.field_215877_d.func_216202_a(var4, var3);
      if (var4.size() > 0) {
         var1.add("parameters", var4);
      }
   }

   public п5 deserialize(JsonObject var1, JsonDeserializationContext var2, _Ъ[] var3) {
      до var4 = new до(必Ь.getString(var1, "enchantment"));
      жЭ var5 = (жЭ)2У.ENCHANTMENT.getOptional(var4).orElseThrow(() -> new JsonParseException("Invalid enchantment id: " + var4));
      до var6 = new до(必Ь.getString(var1, "formula"));
      п西 var7 = (п西)п5.field_215875_a.get(var6);
      if (var7 == null) {
         throw new JsonParseException("Invalid formula id: " + var6);
      } else {
         Вй var8;
         if (var1.has("parameters")) {
            var8 = var7.deserialize(必Ь.getJsonObject(var1, "parameters"), var2);
         } else {
            var8 = var7.deserialize(new JsonObject(), var2);
         }

         return new п5(var3, var5, var8);
      }
   }
}
