package sg;

import com.mojang.serialization.Codec;
import java.util.Random;
import java.util.function.Supplier;

public abstract class нЧ implements Supplier {
   Codec codec;
   нЧ NO_OP;
   нЧ TREE;
   Аю FLOWER;
   Аю NO_BONEMEAL_FLOWER;
   нЧ RANDOM_PATCH;
   нЧ BLOCK_PILE;
   нЧ SPRING_FEATURE;
   нЧ CHORUS_PLANT;
   нЧ EMERALD_ORE;
   нЧ VOID_START_PLATFORM;
   нЧ DESERT_WELL;
   нЧ FOSSIL;
   нЧ HUGE_RED_MUSHROOM;
   нЧ HUGE_BROWN_MUSHROOM;
   нЧ ICE_SPIKE;
   нЧ GLOWSTONE_BLOB;
   нЧ FREEZE_TOP_LAYER;
   нЧ VINES;
   нЧ MONSTER_ROOM;
   нЧ BLUE_ICE;
   нЧ ICEBERG;
   нЧ FOREST_ROCK;
   нЧ DISK;
   нЧ ICE_PATCH;
   нЧ LAKE;
   нЧ ORE;
   нЧ END_SPIKE;
   нЧ END_ISLAND;
   нЧ END_GATEWAY;
   Ц0 SEAGRASS;
   нЧ KELP;
   нЧ CORAL_TREE;
   нЧ CORAL_MUSHROOM;
   нЧ CORAL_CLAW;
   нЧ SEA_PICKLE;
   нЧ SIMPLE_BLOCK;
   нЧ BAMBOO;
   нЧ HUGE_FUNGUS;
   нЧ NETHER_FOREST_VEGETATION;
   нЧ WEEPING_VINES;
   нЧ TWISTING_VINES;
   нЧ BASALT_COLUMNS;
   нЧ DELTA_FEATURE;
   нЧ NETHERRACK_REPLACE_BLOBS;
   нЧ FILL_LAYER;
   юЙ BONUS_CHEST;
   нЧ BASALT_PILLAR;
   нЧ NO_SURFACE_ORE;
   нЧ RANDOM_SELECTOR;
   нЧ SIMPLE_RANDOM_SELECTOR;
   нЧ RANDOM_BOOLEAN_SELECTOR;
   нЧ DECORATED;

   protected static boolean isStone(Лм var0) {
      return var0 == Рщ.STONE || var0 == Рщ.GRANITE || var0 == Рщ.DIORITE || var0 == Рщ.ANDESITE;
   }

   public static boolean isDirt(Лм var0) {
      return var0 == Рщ.DIRT || var0 == Рщ.GRASS_BLOCK || var0 == Рщ.PODZOL || var0 == Рщ.COARSE_DIRT || var0 == Рщ.MYCELIUM;
   }

   public нЧ(Codec var1) {
      this.codec = var1.fieldOf("config").xmap(var1x -> new ьу(this, var1x), var0 -> var0.config).codec();
   }

   public abstract boolean func_241855_a(Яу var1, Га var2, Random var3, цМ var4, МЖ var5);

   protected void setBlockState(ЩЧ var1, цМ var2, йщ var3) {
      var1.setBlockState(var2, var3, 3);
   }

   public static void Пю() {
      NO_OP = register("no_op", new Ля(ЧП.field_236558_a_));
      TREE = register("tree", new 6м(6Г.CODEC));
      FLOWER = (Аю)register("flower", new юМ(Й诶.field_236587_a_));
      NO_BONEMEAL_FLOWER = (Аю)register("no_bonemeal_flower", new юМ(Й诶.field_236587_a_));
      RANDOM_PATCH = register("random_patch", new МА(Й诶.field_236587_a_));
      BLOCK_PILE = register("block_pile", new УО(ьх.field_236453_a_));
      SPRING_FEATURE = register("spring_feature", new ПБ(2Ь.field_236649_a_));
      CHORUS_PLANT = register("chorus_plant", new ИШ(ЧП.field_236558_a_));
      EMERALD_ORE = register("emerald_ore", new l必(ЭЫ.field_236604_a_));
      VOID_START_PLATFORM = register("void_start_platform", new Ти(ЧП.field_236558_a_));
      DESERT_WELL = register("desert_well", new 2И(ЧП.field_236558_a_));
      FOSSIL = register("fossil", new Й5(ЧП.field_236558_a_));
      HUGE_RED_MUSHROOM = register("huge_red_mushroom", new о(ню.field_236528_a_));
      HUGE_BROWN_MUSHROOM = register("huge_brown_mushroom", new I衣(ню.field_236528_a_));
      ICE_SPIKE = register("ice_spike", new 衣н(ЧП.field_236558_a_));
      GLOWSTONE_BLOB = register("glowstone_blob", new 诶щ(ЧП.field_236558_a_));
      FREEZE_TOP_LAYER = register("freeze_top_layer", new м7(ЧП.field_236558_a_));
      VINES = register("vines", new ЖЪ(ЧП.field_236558_a_));
      MONSTER_ROOM = register("monster_room", new ИЙ(ЧП.field_236558_a_));
      BLUE_ICE = register("blue_ice", new Л2(ЧП.field_236558_a_));
      ICEBERG = register("iceberg", new 3д(аO.field_236455_a_));
      FOREST_ROCK = register("forest_rock", new аШ(аO.field_236455_a_));
      DISK = register("disk", new Мм(лш.field_236516_a_));
      ICE_PATCH = register("ice_patch", new Чл(лш.field_236516_a_));
      LAKE = register("lake", new 49(аO.field_236455_a_));
      ORE = register("ore", new ИЛ(юЫ.field_236566_a_));
      END_SPIKE = register("end_spike", new Шц(8э.field_236644_a_));
      END_ISLAND = register("end_island", new Мй(ЧП.field_236558_a_));
      END_GATEWAY = register("end_gateway", new с7(Е7.field_236522_a_));
      SEAGRASS = (Ц0)register("seagrass", new Ц0(фО.field_236576_b_));
      KELP = register("kelp", new эЬ(ЧП.field_236558_a_));
      CORAL_TREE = register("coral_tree", new Т(ЧП.field_236558_a_));
      CORAL_MUSHROOM = register("coral_mushroom", new ШВ(ЧП.field_236558_a_));
      CORAL_CLAW = register("coral_claw", new БГ(ЧП.field_236558_a_));
      SEA_PICKLE = register("sea_pickle", new В6(аэ.field_242797_a));
      SIMPLE_BLOCK = register("simple_block", new ЛЙ(юl.field_236636_a_));
      BAMBOO = register("bamboo", new ДН(фО.field_236576_b_));
      HUGE_FUNGUS = register("huge_fungus", new Сб(бы.field_236298_a_));
      NETHER_FOREST_VEGETATION = register("nether_forest_vegetation", new ЬЭ(ьх.field_236453_a_));
      WEEPING_VINES = register("weeping_vines", new ДЖ(ЧП.field_236558_a_));
      TWISTING_VINES = register("twisting_vines", new ЙЦ(ЧП.field_236558_a_));
      BASALT_COLUMNS = register("basalt_columns", new Кы(яп.CODEC));
      DELTA_FEATURE = register("delta_feature", new пи(вА.field_236495_a_));
      NETHERRACK_REPLACE_BLOBS = register("netherrack_replace_blobs", new 弟Я(чв.field_242817_a));
      FILL_LAYER = register("fill_layer", new Ущ(ЩХ.field_236537_a_));
      BONUS_CHEST = (юЙ)register("bonus_chest", new юЙ(ЧП.field_236558_a_));
      BASALT_PILLAR = register("basalt_pillar", new I2(ЧП.field_236558_a_));
      NO_SURFACE_ORE = register("no_surface_ore", new дт(юЫ.field_236566_a_));
      RANDOM_SELECTOR = register("random_selector", new _9(ит.field_236583_a_));
      SIMPLE_RANDOM_SELECTOR = register("simple_random_selector", new Пй(уЭ.field_236642_a_));
      RANDOM_BOOLEAN_SELECTOR = register("random_boolean_selector", new 诶ф(ьl.field_236579_a_));
      DECORATED = register("decorated", new I诶(7ю.field_236491_a_));
   }

   public Codec getCodec() {
      return this.codec;
   }

   private static нЧ register(String var0, нЧ var1) {
      return (нЧ)2У.register(2У.FEATURE, var0, var1);
   }

   public ьу withConfiguration(МЖ var1) {
      return new ьу(this, var1);
   }

   public static boolean isDirtAt(Вр var0, цМ var1) {
      return var0.hasBlockState(var1, var0x -> isDirt(var0x.getBlock()));
   }

   public static boolean isAirAt(Вр var0, цМ var1) {
      return var0.hasBlockState(var1, щя$И::isAir);
   }
}
