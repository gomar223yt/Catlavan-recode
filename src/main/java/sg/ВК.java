package sg;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;
import com.google.common.collect.Maps;
import com.mojang.datafixers.util.Pair;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.JsonOps;
import com.mojang.serialization.Lifecycle;
import java.util.Collection;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.Optional;
import java.util.OptionalInt;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ВК extends Э衣 implements DynamicOps {
   п1$ф dynamicRegistries;
   DynamicOps ops;
   Logger LOGGER;
   Я弟 resourceAccess;
   ВК jsonOps;
   Map registryToResultMap;

   public static ВК create(DynamicOps var0, Йу var1, п1$ф var2) {
      return create(var0, Я弟.create(var1), var2);
   }

   public DataResult decode(弟Ш var1, мд var2, Codec var3) {
      Collection var4 = this.resourceAccess.getRegistryObjects(var2);
      DataResult var5 = DataResult.success(var1, Lifecycle.stable());
      String var6 = var2.getLocation().getPath() + "/";

      for (до var8 : var4) {
         String var9 = var8.getPath();
         if (!var9.endsWith(".json")) {
            LOGGER.warn("Skipping resource {} since it is not a json file", var8);
         } else if (!var9.startsWith(var6)) {
            LOGGER.warn("Skipping resource {} since it does not have a registry name prefix", var8);
         } else {
            String var10 = var9.substring(var6.length(), var9.length() - ".json".length());
            до var11 = new до(var8.getNamespace(), var10);
            var5 = var5.flatMap(var4x -> this.createRegistry(var2, var4x, var3, var11).map(var1xx -> var4x));
         }
      }

      return var5.setPartial(var1);
   }

   private ВК(DynamicOps var1, Я弟 var2, п1$ф var3, IdentityHashMap var4) {
      super(var1);
      this.resourceAccess = var2;
      this.dynamicRegistries = var3;
      this.registryToResultMap = var4;
      this.jsonOps = var1 == JsonOps.INSTANCE ? this : new ВК(JsonOps.INSTANCE, var2, var3, var4);
   }

   private К5 getResultMap(мд var1) {
      return this.registryToResultMap.computeIfAbsent(var1, var0 -> new К5());
   }

   protected DataResult decode(Object var1, мд var2, Codec var3, boolean var4) {
      Optional var5 = this.dynamicRegistries.func_230521_a_(var2);
      if (!var5.isPresent()) {
         return DataResult.error("Unknown registry: " + var2);
      } else {
         ДХ var6 = (ДХ)var5.get();
         DataResult var7 = до.CODEC.decode(this.ops, var1);
         if (!var7.result().isPresent()) {
            return !var4 ? DataResult.error("Inline definitions not allowed here") : var3.decode(this, var1).map(var0 -> var0.mapFirst(var0x -> () -> var0x));
         } else {
            Pair var8 = (Pair)var7.result().get();
            до var9 = (до)var8.getFirst();
            return this.createRegistry(var2, var6, var3, var9).map(var1x -> Pair.of(var1x, var8.getSecond()));
         }
      }
   }

   public static void бя() {
      LOGGER = LogManager.getLogger();
   }

   protected DataResult getRegistryByKey(мд var1) {
      return this.dynamicRegistries
         .func_230521_a_(var1)
         .map(var0 -> DataResult.success(var0, var0.getLifecycle()))
         .orElseGet(() -> DataResult.error("Unknown registry: " + var1));
   }

   private DataResult createRegistry(мд var1, ДХ var2, Codec var3, до var4) {
      мд var5 = мд.getOrCreateKey(var1, var4);
      К5 var6 = this.getResultMap(var1);
      DataResult var7 = (DataResult)var6.resultMap.get(var5);
      if (var7 != null) {
         return var7;
      } else {
         Supplier var8 = Suppliers.memoize(() -> {
            Object var2x = var2.getValueForKey(var5);
            if (var2x == null) {
               throw new RuntimeException("Error during recursive registry parsing, element resolved too early: " + var5);
            } else {
               return var2x;
            }
         });
         var6.resultMap.put(var5, DataResult.success(var8));
         DataResult var9 = this.resourceAccess.decode(this.jsonOps, var1, var5, var3);
         Optional var10 = var9.result();
         if (var10.isPresent()) {
            Pair var11 = (Pair)var10.get();
            var2.validateAndRegister((OptionalInt)var11.getSecond(), var5, var11.getFirst(), var9.lifecycle());
         }

         DataResult var12;
         if (!var10.isPresent() && var2.getValueForKey(var5) != null) {
            var12 = DataResult.success((java.util.function.Supplier<>)() -> var2.getValueForKey(var5), Lifecycle.stable());
         } else {
            var12 = var9.map(var2x -> () -> var2.getValueForKey(var5));
         }

         var6.resultMap.put(var5, var12);
         return var12;
      }
   }

   public static ВК create(DynamicOps var0, Я弟 var1, п1$ф var2) {
      ВК var3 = new ВК(var0, var1, var2, Maps.newIdentityHashMap());
      п1.loadRegistryData(var2, var3);
      return var3;
   }
}
