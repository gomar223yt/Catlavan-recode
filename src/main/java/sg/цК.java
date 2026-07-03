package sg;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;

public class цК implements 弟5 {
   public Ъч deserialize(JsonObject var1, JsonDeserializationContext var2) {
      эя var3 = эя.deserialize(var1.get("predicate"));
      int var4 = 必Ь.getInt(var1, "offsetX", 0);
      int var5 = 必Ь.getInt(var1, "offsetY", 0);
      int var6 = 必Ь.getInt(var1, "offsetZ", 0);
      return new Ъч(var3, new цМ(var4, var5, var6));
   }

   public void serialize(JsonObject var1, Ъч var2, JsonSerializationContext var3) {
      var1.add("predicate", var2.predicate.serialize());
      if (var2.field_227564_b_.getX() != 0) {
         var1.addProperty("offsetX", var2.field_227564_b_.getX());
      }

      if (var2.field_227564_b_.getY() != 0) {
         var1.addProperty("offsetY", var2.field_227564_b_.getY());
      }

      if (var2.field_227564_b_.getZ() != 0) {
         var1.addProperty("offsetZ", var2.field_227564_b_.getZ());
      }
   }
}
