package sg;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.Streams;
import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import java.util.List;

public class щР extends ЬЛ implements 弟5 {
   public void serialize(JsonObject var1, 6р var2, JsonSerializationContext var3) {
      super.serialize(var1, (Кя)var2, var3);
      var1.addProperty("replace", var2.replace);
      JsonArray var4 = new JsonArray();

      for (щЖ var6 : var2.lore) {
         var4.add(щЖ$西.toJsonTree(var6));
      }

      var1.add("lore", var4);
      if (var2.field_215947_d != null) {
         var1.add("entity", var3.serialize(var2.field_215947_d));
      }
   }

   public 6р deserialize(JsonObject var1, JsonDeserializationContext var2, _Ъ[] var3) {
      boolean var4 = 必Ь.getBoolean(var1, "replace", false);
      List var5 = Streams.stream(必Ь.getJsonArray(var1, "lore")).map(щЖ$西::getComponentFromJson).collect(ImmutableList.toImmutableList());
      9O$西 var6 = (9O$西)必Ь.deserializeClass(var1, "entity", (9O$西)null, var2, 9O$西.class);
      return new 6р(var3, var4, var5, var6);
   }
}
