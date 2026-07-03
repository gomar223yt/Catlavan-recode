package sg;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;

public class 8Ч implements 弟5 {
   public void serialize(JsonObject var1, 2г var2, JsonSerializationContext var3) {
      var1.add("predicate", var2.predicate.serialize());
   }

   public 2г deserialize(JsonObject var1, JsonDeserializationContext var2) {
      Ют var3 = Ют.deserialize(var1.get("predicate"));
      return new 2г(var3);
   }
}
