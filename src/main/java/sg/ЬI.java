package sg;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;

public class ЬI extends ЬЛ implements 弟5 {
   public яХ deserialize(JsonObject var1, JsonDeserializationContext var2, _Ъ[] var3) {
      int var4 = 必Ь.getInt(var1, "limit", 0);
      return new яХ(var3, (_С)必Ь.deserializeClass(var1, "count", var2, _С.class), var4);
   }

   public void serialize(JsonObject var1, яХ var2, JsonSerializationContext var3) {
      super.serialize(var1, (Кя)var2, var3);
      var1.add("count", var3.serialize(var2.count));
      if (var2.func_215917_b()) {
         var1.add("limit", var3.serialize(var2.limit));
      }
   }
}
