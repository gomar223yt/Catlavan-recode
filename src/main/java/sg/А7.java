package sg;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.reflect.Type;

public class А7 implements JsonSerializer, JsonDeserializer {
   public JsonElement serialize(М8 var1, Type var2, JsonSerializationContext var3) {
      return new JsonPrimitive(var1.value);
   }

   public М8 deserialize(JsonElement var1, Type var2, JsonDeserializationContext var3) {
      return new М8(必Ь.getInt(var1, "value"));
   }
}
