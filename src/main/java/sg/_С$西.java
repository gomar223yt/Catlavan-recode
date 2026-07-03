package sg;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.reflect.Type;

public class _С$西 implements JsonSerializer, JsonDeserializer {
   public _С deserialize(JsonElement var1, Type var2, JsonDeserializationContext var3) {
      if (必Ь.isNumber(var1)) {
         return new _С(必Ь.getFloat(var1, "value"));
      } else {
         JsonObject var4 = 必Ь.getJsonObject(var1, "value");
         float var5 = 必Ь.getFloat(var4, "min");
         float var6 = 必Ь.getFloat(var4, "max");
         return new _С(var5, var6);
      }
   }

   public JsonElement serialize(_С var1, Type var2, JsonSerializationContext var3) {
      if (var1.min == var1.max) {
         return new JsonPrimitive(var1.min);
      } else {
         JsonObject var4 = new JsonObject();
         var4.addProperty("min", var1.min);
         var4.addProperty("max", var1.max);
         return var4;
      }
   }
}
