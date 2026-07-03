package sg;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;

public class ЭА implements 弟5 {
   public ДЭ deserialize(JsonObject var1, JsonDeserializationContext var2) {
      _Ъ var3 = (_Ъ)必Ь.deserializeClass(var1, "term", var2, _Ъ.class);
      return new ДЭ(var3);
   }

   public void serialize(JsonObject var1, ДЭ var2, JsonSerializationContext var3) {
      var1.add("term", var3.serialize(var2.term));
   }
}
