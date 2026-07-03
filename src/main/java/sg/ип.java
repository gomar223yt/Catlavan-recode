package sg;

import com.google.common.collect.Maps;
import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSyntaxException;
import java.util.HashMap;

public class ип extends ЬЛ implements 弟5 {
   public void serialize(JsonObject var1, Шх var2, JsonSerializationContext var3) {
      super.serialize(var1, (Кя)var2, var3);
      if (!var2.field_215950_a.isEmpty()) {
         JsonArray var4 = new JsonArray();

         for (lЭ var6 : var2.field_215950_a.keySet()) {
            JsonObject var7 = new JsonObject();
            до var8 = 2У.EFFECTS.getKey(var6);
            if (var8 == null) {
               throw new IllegalArgumentException("Don't know how to serialize mob effect " + var6);
            }

            var7.add("type", new JsonPrimitive(var8.toString()));
            var7.add("duration", var3.serialize(var2.field_215950_a.get(var6)));
            var4.add(var7);
         }

         var1.add("effects", var4);
      }
   }

   public Шх deserialize(JsonObject var1, JsonDeserializationContext var2, _Ъ[] var3) {
      HashMap var4 = Maps.newHashMap();
      if (var1.has("effects")) {
         for (JsonElement var6 : 必Ь.getJsonArray(var1, "effects")) {
            String var7 = 必Ь.getString(var6.getAsJsonObject(), "type");
            lЭ var8 = (lЭ)2У.EFFECTS.getOptional(new до(var7)).orElseThrow(() -> new JsonSyntaxException("Unknown mob effect '" + var7 + "'"));
            _С var9 = (_С)必Ь.deserializeClass(var6.getAsJsonObject(), "duration", var2, _С.class);
            var4.put(var8, var9);
         }
      }

      return new Шх(var3, var4);
   }
}
