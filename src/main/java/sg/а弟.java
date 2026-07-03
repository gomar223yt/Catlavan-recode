package sg;

import com.google.common.collect.Streams;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import java.lang.reflect.Type;
import java.util.List;
import java.util.Set;
import java.util.Map.Entry;
import java.util.stream.Collectors;

public class а弟 implements JsonDeserializer {
   private static пВ makePropertyValue(Entry var0) {
      return new 9ю((String)var0.getKey(), ((JsonElement)var0.getValue()).getAsString());
   }

   private пВ getWhenCondition(JsonObject var1) {
      return var1.has("when") ? getOrAndCondition(必Ь.getJsonObject(var1, "when")) : пВ.TRUE;
   }

   public IЬ deserialize(JsonElement var1, Type var2, JsonDeserializationContext var3) {
      JsonObject var4 = var1.getAsJsonObject();
      return new IЬ(this.getWhenCondition(var4), (т必)var3.deserialize(var4.get("apply"), т必.class));
   }

   static пВ getOrAndCondition(JsonObject var0) {
      Set var1 = var0.entrySet();
      if (var1.isEmpty()) {
         throw new JsonParseException("No elements found in selector");
      } else if (var1.size() == 1) {
         if (var0.has("OR")) {
            List var3 = Streams.stream(必Ь.getJsonArray(var0, "OR")).map(var0x -> getOrAndCondition(var0x.getAsJsonObject())).collect(Collectors.toList());
            return new ьй(var3);
         } else if (var0.has("AND")) {
            List var2 = Streams.stream(必Ь.getJsonArray(var0, "AND")).map(var0x -> getOrAndCondition(var0x.getAsJsonObject())).collect(Collectors.toList());
            return new ц西(var2);
         } else {
            return makePropertyValue((Entry)var1.iterator().next());
         }
      } else {
         return new ц西(var1.stream().map(а弟::makePropertyValue).collect(Collectors.toList()));
      }
   }
}
