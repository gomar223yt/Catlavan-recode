package sg;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;

public class Щ衣 implements 弟5 {
   public лн deserialize(JsonObject var1, JsonDeserializationContext var2) {
      _Ъ[] var3 = (_Ъ[])必Ь.deserializeClass(var1, "terms", var2, _Ъ[].class);
      return new лн(var3);
   }

   public void serialize(JsonObject var1, лн var2, JsonSerializationContext var3) {
      var1.add("terms", var3.serialize(var2.conditions));
   }
}
