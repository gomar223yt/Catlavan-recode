package sg;

import com.google.common.collect.Maps;
import com.mojang.datafixers.util.Pair;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.Decoder;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.Encoder;
import com.mojang.serialization.Keyable;
import com.mojang.serialization.Lifecycle;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.Supplier;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;
import org.apache.commons.lang3.Validate;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public abstract class 2У implements Encoder, Decoder, Iterable, Codec, Keyable, йй {
   мд registryKey;
   Map LOCATION_TO_SUPPLIER;
   ДХ ROOT_REGISTRY;
   Lifecycle lifecycle;
   Logger LOGGER;
   до ROOT;
   2У REGISTRY;
   мд SOUND_EVENT_KEY;
   мд FLUID_KEY;
   мд MOB_EFFECT_KEY;
   мд BLOCK_KEY;
   мд ENCHANTMENT_KEY;
   мд ENTITY_TYPE_KEY;
   мд ITEM_KEY;
   мд POTION_KEY;
   мд PARTICLE_TYPE_KEY;
   мд BLOCK_ENTITY_TYPE_KEY;
   мд MOTIVE_KEY;
   мд CUSTOM_STAT_KEY;
   мд CHUNK_STATUS_KEY;
   мд RULE_TEST_KEY;
   мд POS_RULE_TEST_KEY;
   мд MENU_KEY;
   мд RECIPE_TYPE_KEY;
   мд RECIPE_SERIALIZER_KEY;
   мд ATTRIBUTE_KEY;
   мд STAT_TYPE_KEY;
   мд VILLAGER_TYPE_KEY;
   мд VILLAGER_PROFESSION_KEY;
   мд POINT_OF_INTEREST_TYPE_KEY;
   мд MEMORY_MODULE_TYPE_KEY;
   мд SENSOR_TYPE_KEY;
   мд SCHEDULE_KEY;
   мд ACTIVITY_KEY;
   мд LOOT_POOL_ENTRY_TYPE_KEY;
   мд LOOT_FUNCTION_TYPE_KEY;
   мд LOOT_CONDITION_TYPE_KEY;
   мд DIMENSION_TYPE_KEY;
   мд WORLD_KEY;
   мд DIMENSION_KEY;
   2У SOUND_EVENT;
   Ыъ FLUID;
   2У EFFECTS;
   Ыъ BLOCK;
   2У ENCHANTMENT;
   Ыъ ENTITY_TYPE;
   Ыъ ITEM;
   Ыъ POTION;
   2У PARTICLE_TYPE;
   2У BLOCK_ENTITY_TYPE;
   Ыъ MOTIVE;
   2У CUSTOM_STAT;
   Ыъ CHUNK_STATUS;
   2У RULE_TEST;
   2У POS_RULE_TEST;
   2У MENU;
   2У RECIPE_TYPE;
   2У RECIPE_SERIALIZER;
   2У ATTRIBUTE;
   2У STATS;
   Ыъ VILLAGER_TYPE;
   Ыъ VILLAGER_PROFESSION;
   Ыъ POINT_OF_INTEREST_TYPE;
   Ыъ MEMORY_MODULE_TYPE;
   Ыъ SENSOR_TYPE;
   2У SCHEDULE;
   2У ACTIVITY;
   2У LOOT_POOL_ENTRY_TYPE;
   2У LOOT_FUNCTION_TYPE;
   2У LOOT_CONDITION_TYPE;
   мд NOISE_SETTINGS_KEY;
   мд CONFIGURED_SURFACE_BUILDER_KEY;
   мд CONFIGURED_CARVER_KEY;
   мд CONFIGURED_FEATURE_KEY;
   мд CONFIGURED_STRUCTURE_FEATURE_KEY;
   мд STRUCTURE_PROCESSOR_LIST_KEY;
   мд JIGSAW_POOL_KEY;
   мд BIOME_KEY;
   мд SURFACE_BUILDER_KEY;
   2У SURFACE_BUILDER;
   мд CARVER_KEY;
   2У CARVER;
   мд FEATURE_KEY;
   2У FEATURE;
   мд STRUCTURE_FEATURE_KEY;
   2У STRUCTURE_FEATURE;
   мд STRUCTURE_PIECE_KEY;
   2У STRUCTURE_PIECE;
   мд DECORATOR_KEY;
   2У DECORATOR;
   мд BLOCK_STATE_PROVIDER_TYPE_KEY;
   мд BLOCK_PLACER_TYPE_KEY;
   мд FOLIAGE_PLACER_TYPE_KEY;
   мд TRUNK_PLACER_TYPE_KEY;
   мд TREE_DECORATOR_TYPE_KEY;
   мд FEATURE_SIZE_TYPE_KEY;
   мд BIOME_SOURCE_KEY;
   мд CHUNK_GENERATOR_KEY;
   мд STRUCTURE_PROCESSOR_KEY;
   мд STRUCTURE_POOL_ELEMENT_KEY;
   2У BLOCK_STATE_PROVIDER_TYPE;
   2У BLOCK_PLACER_TYPE;
   2У FOLIAGE_PLACER_TYPE;
   2У TRUNK_REPLACER;
   2У TREE_DECORATOR_TYPE;
   2У FEATURE_SIZE_TYPE;
   2У BIOME_PROVIDER_CODEC;
   2У CHUNK_GENERATOR_CODEC;
   2У STRUCTURE_PROCESSOR;
   2У STRUCTURE_POOL_ELEMENT;

   protected abstract Lifecycle getLifecycleByRegistry(Object var1);

   public мд getRegistryKey() {
      return this.registryKey;
   }

   public abstract до getKey(Object var1);

   private static 2У createRegistry(мд var0, Supplier var1) {
      return register(var0, Lifecycle.experimental(), var1);
   }

   public abstract Object getValueForKey(мд var1);

   private static ДХ addRegistry(мд var0, ДХ var1, Supplier var2, Lifecycle var3) {
      до var4 = var0.getLocation();
      LOCATION_TO_SUPPLIER.put(var4, var2);
      ДХ var5 = ROOT_REGISTRY;
      return (ДХ)var5.register(var0, var1, var3);
   }

   public DataResult encode(Object var1, DynamicOps var2, Object var3) {
      до var4 = this.getKey(var1);
      if (var4 == null) {
         return DataResult.error("Unknown registry element " + var1);
      } else {
         return var2.compressMaps()
            ? var2.mergeToPrimitive(var3, var2.createInt(this.getId(var1))).setLifecycle(this.lifecycle)
            : var2.mergeToPrimitive(var3, var2.createString(var4.toString())).setLifecycle(this.lifecycle);
      }
   }

   public Optional getOptionalValue(мд var1) {
      return Optional.ofNullable(this.getValueForKey(var1));
   }

   public static void validateMutableRegistry(ДХ var0) {
      var0.forEach(var1 -> {
         if (var1.keySet().isEmpty()) {
            LOGGER.error("Registry '{}' was empty after loading", var0.getKey(var1));
            if (Тщ.developmentMode) {
               throw new IllegalStateException("Registry: '" + var0.getKey(var1) + "' is empty, not allowed, fix me!");
            }
         }

         if (var1 instanceof Ыъ) {
            до var2 = ((Ыъ)var1).getDefaultKey();
            Validate.notNull(var1.getOrDefault(var2), "Missing default of DefaultedMappedRegistry: " + var2, new Object[0]);
         }
      });
   }

   public DataResult decode(DynamicOps var1, Object var2) {
      return var1.compressMaps()
         ? var1.getNumberValue(var2).flatMap(var1x -> {
            Object var2x = this.getByValue(var1x.intValue());
            return var2x == null ? DataResult.error("Unknown registry id: " + var1x) : DataResult.success(var2x, this.getLifecycleByRegistry(var2x));
         }).map(var1x -> Pair.of(var1x, var1.empty()))
         : до.CODEC
            .decode(var1, var2)
            .flatMap(
               var1x -> {
                  Object var2x = this.getOrDefault((до)var1x.getFirst());
                  return var2x == null
                     ? DataResult.error("Unknown registry key: " + var1x.getFirst())
                     : DataResult.success(Pair.of(var2x, var1x.getSecond()), this.getLifecycleByRegistry(var2x));
               }
            );
   }

   public static void OЕб() {
      LOGGER = LogManager.getLogger();
      LOCATION_TO_SUPPLIER = Maps.newLinkedHashMap();
      ROOT = new до("root");
      ROOT_REGISTRY = new 弟Ш(createKey("root"), Lifecycle.experimental());
      REGISTRY = ROOT_REGISTRY;
      SOUND_EVENT_KEY = createKey("sound_event");
      FLUID_KEY = createKey("fluid");
      MOB_EFFECT_KEY = createKey("mob_effect");
      BLOCK_KEY = createKey("block");
      ENCHANTMENT_KEY = createKey("enchantment");
      ENTITY_TYPE_KEY = createKey("entity_type");
      ITEM_KEY = createKey("item");
      POTION_KEY = createKey("potion");
      PARTICLE_TYPE_KEY = createKey("particle_type");
      BLOCK_ENTITY_TYPE_KEY = createKey("block_entity_type");
      MOTIVE_KEY = createKey("motive");
      CUSTOM_STAT_KEY = createKey("custom_stat");
      CHUNK_STATUS_KEY = createKey("chunk_status");
      RULE_TEST_KEY = createKey("rule_test");
      POS_RULE_TEST_KEY = createKey("pos_rule_test");
      MENU_KEY = createKey("menu");
      RECIPE_TYPE_KEY = createKey("recipe_type");
      RECIPE_SERIALIZER_KEY = createKey("recipe_serializer");
      ATTRIBUTE_KEY = createKey("attribute");
      STAT_TYPE_KEY = createKey("stat_type");
      VILLAGER_TYPE_KEY = createKey("villager_type");
      VILLAGER_PROFESSION_KEY = createKey("villager_profession");
      POINT_OF_INTEREST_TYPE_KEY = createKey("point_of_interest_type");
      MEMORY_MODULE_TYPE_KEY = createKey("memory_module_type");
      SENSOR_TYPE_KEY = createKey("sensor_type");
      SCHEDULE_KEY = createKey("schedule");
      ACTIVITY_KEY = createKey("activity");
      LOOT_POOL_ENTRY_TYPE_KEY = createKey("loot_pool_entry_type");
      LOOT_FUNCTION_TYPE_KEY = createKey("loot_function_type");
      LOOT_CONDITION_TYPE_KEY = createKey("loot_condition_type");
      DIMENSION_TYPE_KEY = createKey("dimension_type");
      WORLD_KEY = createKey("dimension");
      DIMENSION_KEY = createKey("dimension");
      SOUND_EVENT = createRegistry(SOUND_EVENT_KEY, () -> фы.ENTITY_ITEM_PICKUP);
      FLUID = registerDefaulted(FLUID_KEY, "empty", () -> яЙ.EMPTY);
      EFFECTS = createRegistry(MOB_EFFECT_KEY, () -> кЕ.LUCK);
      BLOCK = registerDefaulted(BLOCK_KEY, "air", () -> Рщ.AIR);
      ENCHANTMENT = createRegistry(ENCHANTMENT_KEY, () -> Пъ.FORTUNE);
      ENTITY_TYPE = registerDefaulted(ENTITY_TYPE_KEY, "pig", () -> 1Х.PIG);
      ITEM = registerDefaulted(ITEM_KEY, "air", () -> оТ.AIR);
      POTION = registerDefaulted(POTION_KEY, "empty", () -> // $VF: Couldn't be decompiled);
      PARTICLE_TYPE = createRegistry(PARTICLE_TYPE_KEY, () -> ъН.BLOCK);
      BLOCK_ENTITY_TYPE = createRegistry(BLOCK_ENTITY_TYPE_KEY, () -> ЮЮ.FURNACE);
      MOTIVE = registerDefaulted(MOTIVE_KEY, "kebab", () -> 9т.KEBAB);
      CUSTOM_STAT = createRegistry(CUSTOM_STAT_KEY, () -> Oс.JUMP);
      CHUNK_STATUS = registerDefaulted(CHUNK_STATUS_KEY, "empty", () -> РМ.EMPTY);
      RULE_TEST = createRegistry(RULE_TEST_KEY, () -> е6.ALWAYS_TRUE);
      POS_RULE_TEST = createRegistry(POS_RULE_TEST_KEY, () -> Ма.field_237103_a_);
      MENU = createRegistry(MENU_KEY, () -> аЭ.ANVIL);
      RECIPE_TYPE = createRegistry(RECIPE_TYPE_KEY, () -> lГ.CRAFTING);
      RECIPE_SERIALIZER = createRegistry(RECIPE_SERIALIZER_KEY, () -> ъг.CRAFTING_SHAPELESS);
      ATTRIBUTE = createRegistry(ATTRIBUTE_KEY, () -> Эч.LUCK);
      STATS = createRegistry(STAT_TYPE_KEY, () -> Oс.ITEM_USED);
      VILLAGER_TYPE = registerDefaulted(VILLAGER_TYPE_KEY, "plains", () -> кЧ.PLAINS);
      VILLAGER_PROFESSION = registerDefaulted(VILLAGER_PROFESSION_KEY, "none", () -> СХ.NONE);
      POINT_OF_INTEREST_TYPE = registerDefaulted(POINT_OF_INTEREST_TYPE_KEY, "unemployed", () -> Гш.UNEMPLOYED);
      MEMORY_MODULE_TYPE = registerDefaulted(MEMORY_MODULE_TYPE_KEY, "dummy", () -> кы.DUMMY);
      SENSOR_TYPE = registerDefaulted(SENSOR_TYPE_KEY, "dummy", () -> 西О.DUMMY);
      SCHEDULE = createRegistry(SCHEDULE_KEY, () -> С8.EMPTY);
      ACTIVITY = createRegistry(ACTIVITY_KEY, () -> 必б.IDLE);
      LOOT_POOL_ENTRY_TYPE = createRegistry(LOOT_POOL_ENTRY_TYPE_KEY, () -> йы.EMPTY);
      LOOT_FUNCTION_TYPE = createRegistry(LOOT_FUNCTION_TYPE_KEY, () -> Жй.SET_COUNT);
      LOOT_CONDITION_TYPE = createRegistry(LOOT_CONDITION_TYPE_KEY, () -> АТ.INVERTED);
      NOISE_SETTINGS_KEY = createKey("worldgen/noise_settings");
      CONFIGURED_SURFACE_BUILDER_KEY = createKey("worldgen/configured_surface_builder");
      CONFIGURED_CARVER_KEY = createKey("worldgen/configured_carver");
      CONFIGURED_FEATURE_KEY = createKey("worldgen/configured_feature");
      CONFIGURED_STRUCTURE_FEATURE_KEY = createKey("worldgen/configured_structure_feature");
      STRUCTURE_PROCESSOR_LIST_KEY = createKey("worldgen/processor_list");
      JIGSAW_POOL_KEY = createKey("worldgen/template_pool");
      BIOME_KEY = createKey("worldgen/biome");
      SURFACE_BUILDER_KEY = createKey("worldgen/surface_builder");
      SURFACE_BUILDER = createRegistry(SURFACE_BUILDER_KEY, () -> Ю4.DEFAULT);
      CARVER_KEY = createKey("worldgen/carver");
      CARVER = createRegistry(CARVER_KEY, () -> ТЦ.CAVE);
      FEATURE_KEY = createKey("worldgen/feature");
      FEATURE = createRegistry(FEATURE_KEY, () -> нЧ.ORE);
      STRUCTURE_FEATURE_KEY = createKey("worldgen/structure_feature");
      STRUCTURE_FEATURE = createRegistry(STRUCTURE_FEATURE_KEY, () -> Гь.field_236367_c_);
      STRUCTURE_PIECE_KEY = createKey("worldgen/structure_piece");
      STRUCTURE_PIECE = createRegistry(STRUCTURE_PIECE_KEY, () -> 1р.MSROOM);
      DECORATOR_KEY = createKey("worldgen/decorator");
      DECORATOR = createRegistry(DECORATOR_KEY, () -> ыу.NOPE);
      BLOCK_STATE_PROVIDER_TYPE_KEY = createKey("worldgen/block_state_provider_type");
      BLOCK_PLACER_TYPE_KEY = createKey("worldgen/block_placer_type");
      FOLIAGE_PLACER_TYPE_KEY = createKey("worldgen/foliage_placer_type");
      TRUNK_PLACER_TYPE_KEY = createKey("worldgen/trunk_placer_type");
      TREE_DECORATOR_TYPE_KEY = createKey("worldgen/tree_decorator_type");
      FEATURE_SIZE_TYPE_KEY = createKey("worldgen/feature_size_type");
      BIOME_SOURCE_KEY = createKey("worldgen/biome_source");
      CHUNK_GENERATOR_KEY = createKey("worldgen/chunk_generator");
      STRUCTURE_PROCESSOR_KEY = createKey("worldgen/structure_processor");
      STRUCTURE_POOL_ELEMENT_KEY = createKey("worldgen/structure_pool_element");
      BLOCK_STATE_PROVIDER_TYPE = createRegistry(BLOCK_STATE_PROVIDER_TYPE_KEY, () -> Б8.SIMPLE_STATE_PROVIDER);
      BLOCK_PLACER_TYPE = createRegistry(BLOCK_PLACER_TYPE_KEY, () -> ль.SIMPLE_BLOCK);
      FOLIAGE_PLACER_TYPE = createRegistry(FOLIAGE_PLACER_TYPE_KEY, () -> кр.BLOB);
      TRUNK_REPLACER = createRegistry(TRUNK_PLACER_TYPE_KEY, () -> М西.STRAIGHT_TRUNK_PLACER);
      TREE_DECORATOR_TYPE = createRegistry(TREE_DECORATOR_TYPE_KEY, () -> ус.LEAVE_VINE);
      FEATURE_SIZE_TYPE = createRegistry(FEATURE_SIZE_TYPE_KEY, () -> Oп.TWO_LAYERS_FEATURE_SIZE);
      BIOME_PROVIDER_CODEC = register(BIOME_SOURCE_KEY, Lifecycle.stable(), () -> Чщ.CODEC);
      CHUNK_GENERATOR_CODEC = register(CHUNK_GENERATOR_KEY, Lifecycle.stable(), () -> // $VF: Couldn't be decompiled);
      STRUCTURE_PROCESSOR = createRegistry(STRUCTURE_PROCESSOR_KEY, () -> ИФ.BLOCK_IGNORE);
      STRUCTURE_POOL_ELEMENT = createRegistry(STRUCTURE_POOL_ELEMENT_KEY, () -> Дй.EMPTY_POOL_ELEMENT);
      кЯ.init();
      LOCATION_TO_SUPPLIER.forEach((var0, var1) -> {
         if (var1.get() == null) {
            LOGGER.error("Unable to bootstrap registry '{}'", var0);
         }
      });
      validateMutableRegistry(ROOT_REGISTRY);
   }

   public abstract Optional getOptionalKey(Object var1);

   public abstract boolean containsKey(до var1);

   public static Object register(2У var0, int var1, String var2, Object var3) {
      return ((ДХ)var0).register(var1, мд.getOrCreateKey(var0.registryKey, new до(var2)), var3, Lifecycle.stable());
   }

   public abstract Set getEntries();

   private static мд createKey(String var0) {
      return мд.getOrCreateRootKey(new до(var0));
   }

   @Override
   public String toString() {
      return "Registry[" + this.registryKey + " (" + this.lifecycle + ")]";
   }

   public abstract Set keySet();

   public abstract Object getOrDefault(до var1);

   public Stream stream() {
      return StreamSupport.stream(this.spliterator(), false);
   }

   public Object getOrThrow(мд var1) {
      Object var2 = this.getValueForKey(var1);
      if (var2 == null) {
         throw new IllegalStateException("Missing: " + var1);
      } else {
         return var2;
      }
   }

   private static Ыъ registerDefaulted(мд var0, String var1, Lifecycle var2, Supplier var3) {
      return (Ыъ)addRegistry(var0, new Ыъ(var1, var0, var2), var3, var2);
   }

   protected _У/* $VF was: 2У*/(мд var1, Lifecycle var2) {
      this.registryKey = var1;
      this.lifecycle = var2;
   }

   public static Object register(2У var0, до var1, Object var2) {
      return ((ДХ)var0).register(мд.getOrCreateKey(var0.registryKey, var1), var2, Lifecycle.stable());
   }

   public static Object register(2У var0, String var1, Object var2) {
      return register(var0, new до(var1), var2);
   }

   private static 2У register(мд var0, Lifecycle var1, Supplier var2) {
      return addRegistry(var0, new 弟Ш(var0, var1), var2, var1);
   }

   public abstract Lifecycle getLifecycle();

   @Override
   public abstract int getId(Object var1);

   private static Ыъ registerDefaulted(мд var0, String var1, Supplier var2) {
      return registerDefaulted(var0, var1, Lifecycle.experimental(), var2);
   }

   public Stream keys(DynamicOps var1) {
      return this.keySet().stream().map(var1x -> var1.createString(var1x.toString()));
   }

   public Optional getOptional(до var1) {
      return Optional.ofNullable(this.getOrDefault(var1));
   }
}
