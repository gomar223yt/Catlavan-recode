package sg;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.reflect.Type;

public class М6 implements JsonSerializer, JsonDeserializer {
   public JsonElement serialize(О6 var1, Type var2, JsonSerializationContext var3) {
      JsonObject var4 = new JsonObject();
      var4.addProperty("n", var1.n);
      var4.addProperty("p", var1.p);
      return var4;
   }

   public О6 deserialize(JsonElement var1, Type var2, JsonDeserializationContext var3) {
      JsonObject var4 = 必Ь.getJsonObject(var1, "value");
      int var5 = 必Ь.getInt(var4, "n");
      float var6 = 必Ь.getFloat(var4, "p");
      return new О6(var5, var6);
   }
}
