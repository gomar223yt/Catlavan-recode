package sg;

import com.google.common.collect.Lists;
import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSyntaxException;
import java.util.ArrayList;

public class 8й extends ЬЛ implements 弟5 {
   public void serialize(JsonObject var1, гТ var2, JsonSerializationContext var3) {
      super.serialize(var1, (Кя)var2, var3);
      JsonArray var4 = new JsonArray();

      for (бИ var6 : var2.modifiers) {
         var4.add(var6.serialize(var3));
      }

      var1.add("modifiers", var4);
   }

   public гТ deserialize(JsonObject var1, JsonDeserializationContext var2, _Ъ[] var3) {
      JsonArray var4 = 必Ь.getJsonArray(var1, "modifiers");
      ArrayList var5 = Lists.newArrayListWithExpectedSize(var4.size());

      for (JsonElement var7 : var4) {
         var5.add(бИ.deserialize(必Ь.getJsonObject(var7, "modifier"), var2));
      }

      if (var5.isEmpty()) {
         throw new JsonSyntaxException("Invalid attribute modifiers array; cannot be empty");
      } else {
         return new гТ(var3, var5);
      }
   }
}
