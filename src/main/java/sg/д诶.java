package sg;

import com.google.gson.JsonDeserializer;
import com.google.gson.JsonSerializer;
import com.mojang.datafixers.util.Pair;
import java.util.function.Function;

public class д诶 implements JsonDeserializer, JsonSerializer {
   2У registry;
   String id;
   String name;
   Function typeFunction;
   Pair typeSerializer;

   private д诶(2У var1, String var2, String var3, Function var4) {
      this.registry = var1;
      this.id = var2;
      this.name = var3;
      this.typeFunction = var4;
   }

   public Object getSerializer() {
      return new ДР(this.registry, this.id, this.name, this.typeFunction, this.typeSerializer);
   }
}
