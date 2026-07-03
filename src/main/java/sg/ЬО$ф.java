package sg;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.reflect.Type;
import org.apache.commons.lang3.ArrayUtils;

public class ЬО$ф implements JsonDeserializer, JsonSerializer {
   public ЬО deserialize(JsonElement var1, Type var2, JsonDeserializationContext var3) {
      JsonObject var4 = 必Ь.getJsonObject(var1, "loot table");
      вЖ[] var5 = (вЖ[])必Ь.deserializeClass(var4, "pools", new вЖ[0], var3, вЖ[].class);
      б必 var6 = null;
      if (var4.has("type")) {
         String var7 = 必Ь.getString(var4, "type");
         var6 = 0у.getValue(new до(var7));
      }

      Р西[] var8 = (Р西[])必Ь.deserializeClass(var4, "functions", new Р西[0], var3, Р西[].class);
      return new ЬО(var6 != null ? var6 : 0у.GENERIC, var5, var8);
   }

   public JsonElement serialize(ЬО var1, Type var2, JsonSerializationContext var3) {
      JsonObject var4 = new JsonObject();
      if (var1.parameterSet != ЬО.DEFAULT_PARAMETER_SET) {
         до var5 = 0у.getKey(var1.parameterSet);
         if (var5 != null) {
            var4.addProperty("type", var5.toString());
         } else {
            ЬО.LOGGER.warn("Failed to find id for param set " + var1.parameterSet);
         }
      }

      if (var1.pools.length > 0) {
         var4.add("pools", var3.serialize(var1.pools));
      }

      if (!ArrayUtils.isEmpty(var1.functions)) {
         var4.add("functions", var3.serialize(var1.functions));
      }

      return var4;
   }
}
