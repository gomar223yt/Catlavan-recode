package sg;

import com.google.common.collect.Maps;
import com.mojang.serialization.Lifecycle;
import java.util.Map;
import java.util.function.Supplier;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class кЯ implements Supplier {
   Logger LOGGER;
   Map REGISTRY_NAME_TO_DEFAULT;
   ДХ INTERNAL_ROOT_REGISTRIES;
   2У ROOT_REGISTRIES;
   2У CONFIGURED_SURFACE_BUILDER;
   2У CONFIGURED_CARVER;
   2У CONFIGURED_FEATURE;
   2У CONFIGURED_STRUCTURE_FEATURE;
   2У STRUCTURE_PROCESSOR_LIST;
   2У JIGSAW_POOL;
   2У BIOME;
   2У NOISE_SETTINGS;

   private static 2У createRegistry(мд var0, Lifecycle var1, Supplier var2) {
      return createRegistry(var0, new 弟Ш(var0, var1), var2, var1);
   }

   public static Object register(2У var0, int var1, мд var2, Object var3) {
      return ((ДХ)var0).register(var1, var2, var3, Lifecycle.stable());
   }

   public static Object register(2У var0, до var1, Object var2) {
      return ((ДХ)var0).register(мд.getOrCreateKey(var0.getRegistryKey(), var1), var2, Lifecycle.stable());
   }

   public static void щг() {
      LOGGER = LogManager.getLogger();
      REGISTRY_NAME_TO_DEFAULT = Maps.newLinkedHashMap();
      INTERNAL_ROOT_REGISTRIES = new 弟Ш(мд.getOrCreateRootKey(new до("root")), Lifecycle.experimental());
      ROOT_REGISTRIES = INTERNAL_ROOT_REGISTRIES;
      CONFIGURED_SURFACE_BUILDER = createRegistry(2У.CONFIGURED_SURFACE_BUILDER_KEY, () -> чЧ.field_244184_p);
      CONFIGURED_CARVER = createRegistry(2У.CONFIGURED_CARVER_KEY, () -> Н西.field_243767_a);
      CONFIGURED_FEATURE = createRegistry(2У.CONFIGURED_FEATURE_KEY, () -> 西С.OAK);
      CONFIGURED_STRUCTURE_FEATURE = createRegistry(2У.CONFIGURED_STRUCTURE_FEATURE_KEY, () -> фФ.field_244136_b);
      STRUCTURE_PROCESSOR_LIST = createRegistry(2У.STRUCTURE_PROCESSOR_LIST_KEY, () -> и弟.field_244102_b);
      JIGSAW_POOL = createRegistry(2У.JIGSAW_POOL_KEY, ЪЩ::func_244093_a);
      BIOME = createRegistry(2У.BIOME_KEY, () -> б8.PLAINS);
      NOISE_SETTINGS = createRegistry(2У.NOISE_SETTINGS_KEY, л4::func_242746_i);
      REGISTRY_NAME_TO_DEFAULT.forEach((var0, var1) -> {
         if (var1.get() == null) {
            LOGGER.error("Unable to bootstrap registry '{}'", var0);
         }
      });
      2У.validateMutableRegistry(INTERNAL_ROOT_REGISTRIES);
   }

   public static Object register(2У var0, String var1, Object var2) {
      return register(var0, new до(var1), var2);
   }

   private static ДХ createRegistry(мд var0, ДХ var1, Supplier var2, Lifecycle var3) {
      до var4 = var0.getLocation();
      REGISTRY_NAME_TO_DEFAULT.put(var4, var2);
      ДХ var5 = INTERNAL_ROOT_REGISTRIES;
      return (ДХ)var5.register(var0, var1, var3);
   }

   public static void init() {
   }

   private static 2У createRegistry(мд var0, Supplier var1) {
      return createRegistry(var0, Lifecycle.stable(), var1);
   }
}
