package sg;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;

public class ЛК extends ЬЛ implements 弟5 {
   public ы衣 deserialize(JsonObject var1, JsonDeserializationContext var2, _Ъ[] var3) {
      ь5 var4 = ыК.deserialize(var1.get("levels"), var2);
      boolean var5 = 必Ь.getBoolean(var1, "treasure", false);
      return new ы衣(var3, var4, var5);
   }

   public void serialize(JsonObject var1, ы衣 var2, JsonSerializationContext var3) {
      super.serialize(var1, (Кя)var2, var3);
      var1.add("levels", ыК.serialize(var2.randomLevel, var3));
      var1.addProperty("treasure", var2.isTreasure);
   }
}
