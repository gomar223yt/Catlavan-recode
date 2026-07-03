package sg;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;

public class НЬ implements 弟5 {
   public юФ deserialize(JsonObject var1, JsonDeserializationContext var2) {
      СЕ var3 = СЕ.deserialize(var1.get("predicate"));
      return new юФ(var3);
   }

   public void serialize(JsonObject var1, юФ var2, JsonSerializationContext var3) {
      var1.add("predicate", var2.predicate.serialize());
   }
}
