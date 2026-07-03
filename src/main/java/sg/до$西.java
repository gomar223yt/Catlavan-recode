package sg;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.reflect.Type;

public class до$西 implements JsonSerializer, JsonDeserializer {
   public до deserialize(JsonElement var1, Type var2, JsonDeserializationContext var3) {
      return new до(必Ь.getString(var1, "location"));
   }

   public JsonElement serialize(до var1, Type var2, JsonSerializationContext var3) {
      return new JsonPrimitive(var1.toString());
   }
}
