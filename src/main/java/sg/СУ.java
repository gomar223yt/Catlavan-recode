package sg;

import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import com.mojang.datafixers.util.Pair;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.Decoder;
import com.mojang.serialization.DynamicOps;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Collection;
import java.util.OptionalInt;

class СУ implements Я弟 {
   Йу val$manager;

   @Override
   public DataResult decode(DynamicOps var1, мд var2, мд var3, Decoder var4) {
      до var5 = var3.getLocation();
      до var6 = new до(var5.getNamespace(), var2.getLocation().getPath() + "/" + var5.getPath() + ".json");
      Ьо var7 = this.val$manager.getResource(var6);
      InputStreamReader var8 = new InputStreamReader(var7.getInputStream(), StandardCharsets.UTF_8);
      JsonParser var9 = new JsonParser();
      JsonElement var10 = var9.parse(var8);
      DataResult var11 = var4.parse(var1, var10).map(var0 -> Pair.of(var0, OptionalInt.empty()));
      var8.close();
      if (var7 != null) {
         var7.close();
      }

      return var11;
   }

   @Override
   public String toString() {
      return "ResourceAccess[" + this.val$manager + "]";
   }

   @Override
   public Collection getRegistryObjects(мд var1) {
      return this.val$manager.getAllResourceLocations(var1.getLocation().getPath(), var0 -> var0.endsWith(".json"));
   }

   СУ(Йу var1) {
      this.val$manager = var1;
      super();
   }
}
