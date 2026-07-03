package sg;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableMap.Builder;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.JsonOps;
import java.util.Map;
import java.util.Optional;
import java.util.Map.Entry;
import java.util.function.Supplier;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public abstract class п1 implements Supplier {
   static п1$ф registries;
   static Map registryCodecMap;
   Logger LOGGER;

   public 2У func_230520_a_() {
      return this.getRegistry(2У.DIMENSION_TYPE_KEY);
   }

   public abstract Optional func_230521_a_(мд var1);

   private static void registerRegistry(п1$ф var0, ю诶 var1, п1$西 var2) {
      мд var3 = var2.getRegistryKey();
      boolean var4 = !var3.equals(2У.NOISE_SETTINGS_KEY) && !var3.equals(2У.DIMENSION_TYPE_KEY);
      ДХ var5 = registries.getRegistry(var3);
      ДХ var6 = var0.getRegistry(var3);

      for (Entry var8 : var5.getEntries()) {
         Object var9 = var8.getValue();
         if (var4) {
            var1.encode(registries, (мд)var8.getKey(), var2.getRegistryCodec(), var5.getId(var9), var9, var5.getLifecycleByRegistry(var9));
         } else {
            var6.register(var5.getId(var9), (мд)var8.getKey(), var9, var5.getLifecycleByRegistry(var9));
         }
      }
   }

   private static void loadRegistryData(ВК var0, п1$ф var1, п1$西 var2) {
      мд var3 = var2.getRegistryKey();
      弟Ш var4 = Optional.ofNullable((弟Ш)var1.keyToSimpleRegistryMap.get(var3))
         .map(var0x -> (弟Ш)var0x)
         .orElseThrow(() -> new IllegalStateException("Missing registry: " + var3));
      DataResult var5 = var0.decode(var4, var2.getRegistryKey(), var2.getRegistryCodec());
      var5.error().ifPresent(var0x -> LOGGER.error("Error loading registry data: {}", var0x.message()));
   }

   private static void registerRegistry(п1$ф var0, 2У var1) {
      ДХ var2 = (ДХ)var0.func_230521_a_(var1.getRegistryKey()).orElseThrow(() -> new IllegalStateException("Missing registry: " + var1.getRegistryKey()));

      for (Entry var4 : var1.getEntries()) {
         Object var5 = var4.getValue();
         var2.register(var1.getId(var5), (мд)var4.getKey(), var5, var1.getLifecycleByRegistry(var5));
      }
   }

   public static void loadRegistryData(п1$ф var0, ВК var1) {
      for (п1$西 var3 : registryCodecMap.values()) {
         loadRegistryData(var1, var0, var3);
      }
   }

   private static void put(Builder var0, мд var1, Codec var2) {
      var0.put(var1, new п1$西(var1, var2, (Codec)null));
   }

   public static void ВЦ() {
      LOGGER = LogManager.getLogger();
      registryCodecMap = (Map)诶У.make(() -> {
         Builder var0 = ImmutableMap.builder();
         put(var0, 2У.DIMENSION_TYPE_KEY, ИУ.CODEC, ИУ.CODEC);
         put(var0, 2У.BIOME_KEY, 1У.CODEC, 1У.PACKET_CODEC);
         put(var0, 2У.CONFIGURED_SURFACE_BUILDER_KEY, ф5.field_237168_a_);
         put(var0, 2У.CONFIGURED_CARVER_KEY, 0Л.field_236235_a_);
         put(var0, 2У.CONFIGURED_FEATURE_KEY, ьу.field_242763_a);
         put(var0, 2У.CONFIGURED_STRUCTURE_FEATURE_KEY, сI.field_236267_a_);
         put(var0, 2У.STRUCTURE_PROCESSOR_LIST_KEY, ИФ.field_242921_l);
         put(var0, 2У.JIGSAW_POOL_KEY, 8Й.field_236852_a_);
         put(var0, 2У.NOISE_SETTINGS_KEY, л4.field_236097_a_);
         return var0.build();
      });
      registries = (п1$ф)诶У.make(() -> {
         п1$ф var0 = new п1$ф();
         ИУ.registerTypes(var0);
         registryCodecMap.keySet().stream().filter(var0x -> !var0x.equals(2У.DIMENSION_TYPE_KEY)).forEach(var1 -> getWorldGenRegistry(var0, var1));
         return var0;
      });
   }

   public ДХ getRegistry(мд var1) {
      return (ДХ)this.func_230521_a_(var1).orElseThrow(() -> new IllegalStateException("Missing registry: " + var1));
   }

   public static п1$ф func_239770_b_() {
      п1$ф var0 = new п1$ф();
      ю诶 var1 = new ю诶();

      for (п1$西 var3 : registryCodecMap.values()) {
         registerRegistry(var0, var1, var3);
      }

      ВК.create(JsonOps.INSTANCE, var1, var0);
      return var0;
   }

   private static void getWorldGenRegistry(п1$ф var0, мд var1) {
      2У var2 = кЯ.ROOT_REGISTRIES;
      2У var3 = (2У)var2.getValueForKey(var1);
      if (var3 == null) {
         throw new IllegalStateException("Missing builtin registry: " + var1);
      } else {
         registerRegistry(var0, var3);
      }
   }

   private static void put(Builder var0, мд var1, Codec var2, Codec var3) {
      var0.put(var1, new п1$西(var1, var2, var3));
   }
}
