package sg;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;

public class ЭС implements 弟5 {
   public void serialize(JsonObject var1, Ст var2, JsonSerializationContext var3) {
      var1.addProperty("raining", var2.raining);
      var1.addProperty("thundering", var2.thundering);
   }

   public Ст deserialize(JsonObject var1, JsonDeserializationContext var2) {
      Boolean var3 = var1.has("raining") ? 必Ь.getBoolean(var1, "raining") : null;
      Boolean var4 = var1.has("thundering") ? 必Ь.getBoolean(var1, "thundering") : null;
      return new Ст(var3, var4);
   }
}
