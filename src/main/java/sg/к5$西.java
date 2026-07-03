package sg;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.reflect.Type;
import java.util.Map.Entry;

public class к5$西 implements JsonDeserializer, JsonSerializer {
   public к5 deserialize(JsonElement var1, Type var2, JsonDeserializationContext var3) {
      JsonObject var4 = 必Ь.getJsonObject(var1, "advancement");
      JsonObject var5 = 必Ь.getJsonObject(var4, "criteria", new JsonObject());
      к5 var6 = new к5();

      for (Entry var8 : var5.entrySet()) {
         String var9 = (String)var8.getKey();
         var6.criteria.put(var9, вЭ.fromJson(必Ь.getString((JsonElement)var8.getValue(), var9)));
      }

      return var6;
   }

   public JsonElement serialize(к5 var1, Type var2, JsonSerializationContext var3) {
      JsonObject var4 = new JsonObject();
      JsonObject var5 = new JsonObject();

      for (Entry var7 : var1.criteria.entrySet()) {
         вЭ var8 = (вЭ)var7.getValue();
         if (var8.isObtained()) {
            var5.add((String)var7.getKey(), var8.serialize());
         }
      }

      if (!var5.entrySet().isEmpty()) {
         var4.add("criteria", var5);
      }

      var4.addProperty("done", var1.isDone());
      return var4;
   }
}
