package sg;

import com.google.common.collect.Sets;
import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import java.util.HashSet;

public class ло extends ЬЛ implements 弟5 {
   public void serialize(JsonObject var1, ВО var2, JsonSerializationContext var3) {
      super.serialize(var1, (Кя)var2, var3);
      var1.addProperty("block", 2У.BLOCK.getKey(var2.field_227543_a_).toString());
      JsonArray var4 = new JsonArray();
      var2.field_227544_c_.forEach(var1x -> var4.add(var1x.getName()));
      var1.add("properties", var4);
   }

   public ВО deserialize(JsonObject var1, JsonDeserializationContext var2, _Ъ[] var3) {
      до var4 = new до(必Ь.getString(var1, "block"));
      Лм var5 = (Лм)2У.BLOCK.getOptional(var4).orElseThrow(() -> new IllegalArgumentException("Can't find block " + var4));
      4ч var6 = var5.getStateContainer();
      HashSet var7 = Sets.newHashSet();
      JsonArray var8 = 必Ь.getJsonArray(var1, "properties", (JsonArray)null);
      if (var8 != null) {
         var8.forEach(var2x -> var7.add(var6.getProperty(必Ь.getString(var2x, "property"))));
      }

      return new ВО(var3, var5, var7);
   }
}
