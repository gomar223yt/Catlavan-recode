package sg;

import com.google.common.collect.Maps;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import java.util.LinkedHashMap;
import java.util.Set;
import java.util.Map.Entry;

public class фк implements 弟5 {
   public зь deserialize(JsonObject var1, JsonDeserializationContext var2) {
      Set var3 = 必Ь.getJsonObject(var1, "scores").entrySet();
      LinkedHashMap var4 = Maps.newLinkedHashMap();

      for (Entry var6 : var3) {
         var4.put((String)var6.getKey(), (_С)必Ь.deserializeClass((JsonElement)var6.getValue(), "score", var2, _С.class));
      }

      return new зь(var4, (9O$西)必Ь.deserializeClass(var1, "entity", var2, 9O$西.class));
   }

   public void serialize(JsonObject var1, зь var2, JsonSerializationContext var3) {
      JsonObject var4 = new JsonObject();

      for (Entry var6 : var2.scores.entrySet()) {
         var4.add((String)var6.getKey(), var3.serialize(var6.getValue()));
      }

      var1.add("scores", var4);
      var1.add("entity", var3.serialize(var2.target));
   }
}
