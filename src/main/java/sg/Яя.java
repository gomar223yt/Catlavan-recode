package sg;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;

public class Яя extends ЬЛ implements 弟5 {
   public щф deserialize(JsonObject var1, JsonDeserializationContext var2, _Ъ[] var3) {
      ь5 var4 = ыК.deserialize(var1.get("count"), var2);
      return new щф(var3, var4);
   }

   public void serialize(JsonObject var1, щф var2, JsonSerializationContext var3) {
      super.serialize(var1, (Кя)var2, var3);
      var1.add("count", ыК.serialize(var2.countRange, var3));
   }
}
