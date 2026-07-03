package sg;

import com.google.common.collect.Maps;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.lang.reflect.Type;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;

public class Р7 implements JsonDeserializer {
   public ь6 deserialize(JsonElement var1, Type var2, JsonDeserializationContext var3) {
      JsonObject var4 = var1.getAsJsonObject();
      до var5 = new до(必Ь.getString(var4, "model"));
      Map var6 = this.makeMapResourceValues(var4);
      return new ь6(var5, var6);
   }

   protected Map makeMapResourceValues(JsonObject var1) {
      LinkedHashMap var2 = Maps.newLinkedHashMap();
      JsonObject var3 = 必Ь.getJsonObject(var1, "predicate");

      for (Entry var5 : var3.entrySet()) {
         var2.put(new до((String)var5.getKey()), 必Ь.getFloat((JsonElement)var5.getValue(), (String)var5.getKey()));
      }

      return var2;
   }

   protected Р7() {
   }
}
