package sg;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.reflect.Type;

public class Ук implements JsonDeserializer, JsonSerializer {
   public JsonElement serialize(2а var1, Type var2, JsonSerializationContext var3) {
      JsonObject var4 = new JsonObject();
      if (var1.field_215853_b != null) {
         var4.addProperty("max", var1.field_215853_b);
      }

      if (var1.field_215852_a != null) {
         var4.addProperty("min", var1.field_215852_a);
      }

      return var4;
   }

   public 2а deserialize(JsonElement var1, Type var2, JsonDeserializationContext var3) {
      JsonObject var4 = 必Ь.getJsonObject(var1, "value");
      Integer var5 = var4.has("min") ? 必Ь.getInt(var4, "min") : null;
      Integer var6 = var4.has("max") ? 必Ь.getInt(var4, "max") : null;
      return new 2а(var5, var6);
   }
}
