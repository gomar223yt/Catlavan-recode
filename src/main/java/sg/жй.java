package sg;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;

public class жй implements 弟5 {
   public 5ъ deserialize(JsonObject var1, JsonDeserializationContext var2) {
      до var3 = new до(必Ь.getString(var1, "name"));
      return new 5ъ(var3);
   }

   public void serialize(JsonObject var1, 5ъ var2, JsonSerializationContext var3) {
      var1.addProperty("name", var2.field_227562_b_.toString());
   }
}
