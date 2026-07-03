package sg;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;

public class зо extends ЬЛ implements 弟5 {
   public void serialize(JsonObject var1, Сп var2, JsonSerializationContext var3) {
      super.serialize(var1, (Кя)var2, var3);
      var1.add("entity", var3.serialize(var2.field_215902_a));
   }

   public Сп deserialize(JsonObject var1, JsonDeserializationContext var2, _Ъ[] var3) {
      9O$西 var4 = (9O$西)必Ь.deserializeClass(var1, "entity", var2, 9O$西.class);
      return new Сп(var3, var4);
   }
}
