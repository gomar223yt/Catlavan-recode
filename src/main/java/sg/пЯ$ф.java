package sg;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import org.apache.commons.lang3.ArrayUtils;

public abstract class пЯ$ф implements 弟5 {
   public abstract void doSerialize(JsonObject var1, пЯ var2, JsonSerializationContext var3);

   public final void serialize(JsonObject var1, пЯ var2, JsonSerializationContext var3) {
      if (!ArrayUtils.isEmpty(var2.conditions)) {
         var1.add("conditions", var3.serialize(var2.conditions));
      }

      this.doSerialize(var1, var2, var3);
   }

   public final пЯ deserialize(JsonObject var1, JsonDeserializationContext var2) {
      _Ъ[] var3 = (_Ъ[])必Ь.deserializeClass(var1, "conditions", new _Ъ[0], var2, _Ъ[].class);
      return this.deserialize(var1, var2, var3);
   }

   public abstract пЯ deserialize(JsonObject var1, JsonDeserializationContext var2, _Ъ[] var3);
}
