package sg;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;

public class УВ extends Аэ implements 弟5 {
   protected ЛИ deserialize(JsonObject var1, JsonDeserializationContext var2, int var3, int var4, _Ъ[] var5, Р西[] var6) {
      до var7 = new до(必Ь.getString(var1, "name"));
      return new ЛИ(var7, var3, var4, var5, var6);
   }

   public void doSerialize(JsonObject var1, ЛИ var2, JsonSerializationContext var3) {
      super.doSerialize(var1, (l4)var2, var3);
      var1.addProperty("name", var2.name.toString());
   }
}
