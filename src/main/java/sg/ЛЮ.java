package sg;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;

public class ЛЮ implements 弟5 {
   public ФЙ deserialize(JsonObject var1, JsonDeserializationContext var2) {
      Long var3 = var1.has("period") ? 必Ь.getLong(var1, "period") : null;
      _С var4 = (_С)必Ь.deserializeClass(var1, "value", var2, _С.class);
      return new ФЙ(var3, var4);
   }

   public void serialize(JsonObject var1, ФЙ var2, JsonSerializationContext var3) {
      var1.addProperty("period", var2.field_227570_a_);
      var1.add("value", var3.serialize(var2.field_227571_b_));
   }
}
