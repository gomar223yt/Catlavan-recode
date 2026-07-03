package sg;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;

public class ЛЭ extends ЬЛ implements 弟5 {
   public void serialize(JsonObject var1, IМ var2, JsonSerializationContext var3) {
      super.serialize(var1, (Кя)var2, var3);
      if (var2.name != null) {
         var1.add("name", щЖ$西.toJsonTree(var2.name));
      }

      if (var2.field_215940_d != null) {
         var1.add("entity", var3.serialize(var2.field_215940_d));
      }
   }

   public IМ deserialize(JsonObject var1, JsonDeserializationContext var2, _Ъ[] var3) {
      рЗ var4 = щЖ$西.getComponentFromJson(var1.get("name"));
      9O$西 var5 = (9O$西)必Ь.deserializeClass(var1, "entity", (9O$西)null, var2, 9O$西.class);
      return new IМ(var3, var4, var5);
   }
}
