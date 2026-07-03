package sg;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;

public class Iт implements 弟5 {
   public к0 deserialize(JsonObject var1, JsonDeserializationContext var2) {
      return new к0(必Ь.getFloat(var1, "chance"));
   }

   public void serialize(JsonObject var1, к0 var2, JsonSerializationContext var3) {
      var1.addProperty("chance", var2.chance);
   }
}
