package sg;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.Streams;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.util.List;
import java.util.function.Predicate;

public class уЫ implements Predicate {
   List textures;

   public List getTextures() {
      return this.textures;
   }

   public static уЫ deserialize(JsonObject var0) {
      JsonArray var1 = 必Ь.getJsonArray(var0, "textures", (JsonArray)null);
      List var2;
      if (var1 != null) {
         var2 = Streams.stream(var1).map(var0x -> 必Ь.getString(var0x, "texture")).map(до::new).collect(ImmutableList.toImmutableList());
      } else {
         var2 = null;
      }

      return new уЫ(var2);
   }

   private уЫ(List var1) {
      this.textures = var1;
   }
}
