package sg;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;

public class Н诶 extends ЬЛ implements 弟5 {
   public йг deserialize(JsonObject var1, JsonDeserializationContext var2, _Ъ[] var3) {
      до var4 = new до(必Ь.getString(var1, "name"));
      long var5 = 必Ь.getLong(var1, "seed", 0L);
      return new йг(var3, var4, var5);
   }

   public void serialize(JsonObject var1, йг var2, JsonSerializationContext var3) {
      super.serialize(var1, (Кя)var2, var3);
      var1.addProperty("name", var2.field_215928_a.toString());
      if (var2.field_215929_c != 0L) {
         var1.addProperty("seed", var2.field_215929_c);
      }
   }
}
