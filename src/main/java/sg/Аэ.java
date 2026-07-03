package sg;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import org.apache.commons.lang3.ArrayUtils;

public abstract class Аэ extends пЯ$ф implements 弟5 {
   public final l4 deserialize(JsonObject var1, JsonDeserializationContext var2, _Ъ[] var3) {
      int var4 = 必Ь.getInt(var1, "weight", 1);
      int var5 = 必Ь.getInt(var1, "quality", 0);
      Р西[] var6 = (Р西[])必Ь.deserializeClass(var1, "functions", new Р西[0], var2, Р西[].class);
      return this.deserialize(var1, var2, var4, var5, var3, var6);
   }

   protected abstract l4 deserialize(JsonObject var1, JsonDeserializationContext var2, int var3, int var4, _Ъ[] var5, Р西[] var6);

   public void doSerialize(JsonObject var1, l4 var2, JsonSerializationContext var3) {
      if (var2.weight != 1) {
         var1.addProperty("weight", var2.weight);
      }

      if (var2.quality != 0) {
         var1.addProperty("quality", var2.quality);
      }

      if (!ArrayUtils.isEmpty(var2.functions)) {
         var1.add("functions", var3.serialize(var2.functions));
      }
   }
}
