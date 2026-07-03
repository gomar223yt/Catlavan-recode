package sg;

import com.google.common.collect.Maps;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSerializationContext;
import java.lang.constant.Constable;
import java.util.Map;

public class ыК implements Constable, Comparable {
   static Map GENERATOR_MAP;

   public static JsonElement serialize(ь5 var0, JsonSerializationContext var1) {
      JsonElement var2 = var1.serialize(var0);
      if (var2.isJsonObject()) {
         var2.getAsJsonObject().addProperty("type", var0.getType().toString());
      }

      return var2;
   }

   public static void бO() {
      GENERATOR_MAP = Maps.newHashMap();
      GENERATOR_MAP.put(ь5.UNIFORM, _С.class);
      GENERATOR_MAP.put(ь5.BINOMIAL, О6.class);
      GENERATOR_MAP.put(ь5.CONSTANT, М8.class);
   }

   public static ь5 deserialize(JsonElement var0, JsonDeserializationContext var1) {
      if (var0.isJsonPrimitive()) {
         return (ь5)var1.deserialize(var0, М8.class);
      } else {
         JsonObject var2 = var0.getAsJsonObject();
         String var3 = 必Ь.getString(var2, "type", ь5.UNIFORM.toString());
         Class var4 = (Class)GENERATOR_MAP.get(new до(var3));
         if (var4 == null) {
            throw new JsonParseException("Unknown generator: " + var3);
         } else {
            return (ь5)var1.deserialize(var2, var4);
         }
      }
   }
}
