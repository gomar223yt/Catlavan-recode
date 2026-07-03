package sg;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;

public class ъШ implements 弟5 {
   public Гl deserialize(JsonObject var1, JsonDeserializationContext var2) {
      return new Гl(必Ь.getFloat(var1, "chance"), 必Ь.getFloat(var1, "looting_multiplier"));
   }

   public void serialize(JsonObject var1, Гl var2, JsonSerializationContext var3) {
      var1.addProperty("chance", var2.chance);
      var1.addProperty("looting_multiplier", var2.lootingMultiplier);
   }
}
