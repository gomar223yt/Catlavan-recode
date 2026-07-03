package sg;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;

class Ду extends пЯ$ф implements 弟5 {
   Вщ val$factory;

   public void doSerialize(JsonObject var1, Пр var2, JsonSerializationContext var3) {
      var1.add("children", var3.serialize(var2.entries));
   }

   public final Пр deserialize(JsonObject var1, JsonDeserializationContext var2, _Ъ[] var3) {
      пЯ[] var4 = (пЯ[])必Ь.deserializeClass(var1, "children", var2, пЯ[].class);
      return this.val$factory.create(var4, var3);
   }

   Ду(Вщ var1) {
      this.val$factory = var1;
      super();
   }
}
