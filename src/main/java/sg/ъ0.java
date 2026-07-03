package sg;

import com.google.common.collect.Lists;
import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import java.util.ArrayList;

public class ъ0 extends ЬЛ implements 弟5 {
   public 6г deserialize(JsonObject var1, JsonDeserializationContext var2, _Ъ[] var3) {
      衣Р var4 = 衣Р.getByName(必Ь.getString(var1, "source"));
      ArrayList var5 = Lists.newArrayList();

      for (JsonElement var7 : 必Ь.getJsonArray(var1, "ops")) {
         JsonObject var8 = 必Ь.getJsonObject(var7, "op");
         var5.add(АЬ.deserialize(var8));
      }

      return new 6г(var3, var4, var5);
   }

   public void serialize(JsonObject var1, 6г var2, JsonSerializationContext var3) {
      super.serialize(var1, (Кя)var2, var3);
      var1.addProperty("source", var2.field_215887_a.sourceName);
      JsonArray var4 = new JsonArray();
      var2.field_215888_c.stream().map(АЬ::serialize).forEach(var4::add);
      var1.add("ops", var4);
   }
}
