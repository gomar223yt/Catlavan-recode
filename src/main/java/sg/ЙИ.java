package sg;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;

public class ЙИ extends ЬЛ implements 弟5 {
   public void serialize(JsonObject var1, Вс var2, JsonSerializationContext var3) {
      super.serialize(var1, (Кя)var2, var3);
      var1.add("limit", var3.serialize(var2.field_215914_a));
   }

   public Вс deserialize(JsonObject var1, JsonDeserializationContext var2, _Ъ[] var3) {
      2а var4 = (2а)必Ь.deserializeClass(var1, "limit", var2, 2а.class);
      return new Вс(var3, var4);
   }
}
