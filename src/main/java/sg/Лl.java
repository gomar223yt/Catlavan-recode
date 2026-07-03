package sg;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;

public class Лl extends Аэ implements 弟5 {
   public void doSerialize(JsonObject var1, ыэ var2, JsonSerializationContext var3) {
      super.doSerialize(var1, (l4)var2, var3);
      var1.addProperty("name", var2.table.toString());
   }

   protected ыэ deserialize(JsonObject var1, JsonDeserializationContext var2, int var3, int var4, _Ъ[] var5, Р西[] var6) {
      до var7 = new до(必Ь.getString(var1, "name"));
      return new ыэ(var7, var3, var4, var5, var6);
   }
}
