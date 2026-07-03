package sg;

import com.google.common.collect.Lists;
import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import java.lang.reflect.Type;
import java.util.ArrayList;

public class СЦ implements JsonDeserializer {
   public т必 deserialize(JsonElement var1, Type var2, JsonDeserializationContext var3) {
      ArrayList var4 = Lists.newArrayList();
      if (var1.isJsonArray()) {
         JsonArray var5 = var1.getAsJsonArray();
         if (var5.size() == 0) {
            throw new JsonParseException("Empty variant array");
         }

         for (JsonElement var7 : var5) {
            var4.add((УИ)var3.deserialize(var7, УИ.class));
         }
      } else {
         var4.add((УИ)var3.deserialize(var1, УИ.class));
      }

      return new т必(var4);
   }
}
