package sg;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;

public class lУ extends ЬЛ implements 弟5 {
   public Iэ deserialize(JsonObject var1, JsonDeserializationContext var2, _Ъ[] var3) {
      return new Iэ(var3, (_С)必Ь.deserializeClass(var1, "damage", var2, _С.class));
   }

   public void serialize(JsonObject var1, Iэ var2, JsonSerializationContext var3) {
      super.serialize(var1, (Кя)var2, var3);
      var1.add("damage", var3.serialize(var2.damageRange));
   }
}
