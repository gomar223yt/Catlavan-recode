package sg;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;

public class ПХ extends ЬЛ implements 弟5 {
   public 8Д deserialize(JsonObject var1, JsonDeserializationContext var2, _Ъ[] var3) {
      ЛЛ var4 = 1г.getTagFromJson(必Ь.getString(var1, "tag"));
      return new 8Д(var3, var4);
   }

   public void serialize(JsonObject var1, 8Д var2, JsonSerializationContext var3) {
      super.serialize(var1, (Кя)var2, var3);
      var1.addProperty("tag", var2.tag.toString());
   }
}
