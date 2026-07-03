package sg;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;

public class РВ extends ЬЛ implements 弟5 {
   public void serialize(JsonObject var1, нР var2, JsonSerializationContext var3) {
      super.serialize(var1, (Кя)var2, var3);
      var1.addProperty("source", var2.source.name);
   }

   public нР deserialize(JsonObject var1, JsonDeserializationContext var2, _Ъ[] var3) {
      яЭ var4 = яЭ.byName(必Ь.getString(var1, "source"));
      return new нР(var3, var4);
   }
}
