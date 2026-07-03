package sg;

import com.google.common.collect.Maps;
import com.google.gson.JsonElement;
import com.mojang.datafixers.util.Pair;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.Decoder;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.Encoder;
import com.mojang.serialization.JsonOps;
import com.mojang.serialization.Lifecycle;
import com.mojang.serialization.DataResult.PartialResult;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntOpenCustomHashMap;
import java.util.Collection;
import java.util.Map;
import java.util.Optional;
import java.util.OptionalInt;
import java.util.stream.Collectors;

public final class ю诶 implements Я弟 {
   Map keyToElementMap = Maps.newIdentityHashMap();
   Map keyToLifecycleMap;
   Object2IntMap keyToIDMap = new Object2IntOpenCustomHashMap(诶У.identityHashStrategy());

   @Override
   public Collection getRegistryObjects(мд var1) {
      return this.keyToElementMap
         .keySet()
         .stream()
         .filter(var1x -> var1x.isParent(var1))
         .map(var1x -> new до(var1x.getLocation().getNamespace(), var1.getLocation().getPath() + "/" + var1x.getLocation().getPath() + ".json"))
         .collect(Collectors.toList());
   }

   @Override
   public DataResult decode(DynamicOps var1, мд var2, мд var3, Decoder var4) {
      JsonElement var5 = (JsonElement)this.keyToElementMap.get(var3);
      return var5 == null
         ? DataResult.error("Unknown element: " + var3)
         : var4.parse(var1, var5)
            .setLifecycle((Lifecycle)this.keyToLifecycleMap.get(var3))
            .map(var2x -> Pair.of(var2x, OptionalInt.of(this.keyToIDMap.getInt(var3))));
   }

   public void encode(п1$ф var1, мд var2, Encoder var3, int var4, Object var5, Lifecycle var6) {
      DataResult var7 = var3.encodeStart(МТ.create(JsonOps.INSTANCE, var1), var5);
      Optional var8 = var7.error();
      if (var8.isPresent()) {
         ВК.LOGGER.error("Error adding element: {}", ((PartialResult)var8.get()).message());
      } else {
         this.keyToElementMap.put(var2, (JsonElement)var7.result().get());
         this.keyToIDMap.put(var2, var4);
         this.keyToLifecycleMap.put(var2, var6);
      }
   }

   public ю诶() {
      this.keyToLifecycleMap = Maps.newIdentityHashMap();
   }
}
