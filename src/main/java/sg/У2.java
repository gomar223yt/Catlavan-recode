package sg;

import com.google.common.collect.Sets;
import java.util.Collections;
import java.util.Set;
import java.util.function.Function;

public class У2 implements Function {
   Set LOOT_TABLES;
   Set READ_ONLY_LOOT_TABLES;
   до EMPTY;
   до CHESTS_SPAWN_BONUS_CHEST;
   до CHESTS_END_CITY_TREASURE;
   до CHESTS_SIMPLE_DUNGEON;
   до CHESTS_VILLAGE_VILLAGE_WEAPONSMITH;
   до CHESTS_VILLAGE_VILLAGE_TOOLSMITH;
   до CHESTS_VILLAGE_VILLAGE_ARMORER;
   до CHESTS_VILLAGE_VILLAGE_CARTOGRAPHER;
   до CHESTS_VILLAGE_VILLAGE_MASON;
   до CHESTS_VILLAGE_VILLAGE_SHEPHERD;
   до CHESTS_VILLAGE_VILLAGE_BUTCHER;
   до CHESTS_VILLAGE_VILLAGE_FLETCHER;
   до CHESTS_VILLAGE_VILLAGE_FISHER;
   до CHESTS_VILLAGE_VILLAGE_TANNERY;
   до CHESTS_VILLAGE_VILLAGE_TEMPLE;
   до CHESTS_VILLAGE_VILLAGE_DESERT_HOUSE;
   до CHESTS_VILLAGE_VILLAGE_PLAINS_HOUSE;
   до CHESTS_VILLAGE_VILLAGE_TAIGA_HOUSE;
   до CHESTS_VILLAGE_VILLAGE_SNOWY_HOUSE;
   до CHESTS_VILLAGE_VILLAGE_SAVANNA_HOUSE;
   до CHESTS_ABANDONED_MINESHAFT;
   до CHESTS_NETHER_BRIDGE;
   до CHESTS_STRONGHOLD_LIBRARY;
   до CHESTS_STRONGHOLD_CROSSING;
   до CHESTS_STRONGHOLD_CORRIDOR;
   до CHESTS_DESERT_PYRAMID;
   до CHESTS_JUNGLE_TEMPLE;
   до CHESTS_JUNGLE_TEMPLE_DISPENSER;
   до CHESTS_IGLOO_CHEST;
   до CHESTS_WOODLAND_MANSION;
   до CHESTS_UNDERWATER_RUIN_SMALL;
   до CHESTS_UNDERWATER_RUIN_BIG;
   до CHESTS_BURIED_TREASURE;
   до CHESTS_SHIPWRECK_MAP;
   до CHESTS_SHIPWRECK_SUPPLY;
   до CHESTS_SHIPWRECK_TREASURE;
   до CHESTS_PILLAGER_OUTPOST;
   до BASTION_TREASURE;
   до BASTION_OTHER;
   до BASTION_BRIDGE;
   до BASTION_HOGLIN_STABLE;
   до RUINED_PORTAL;
   до ENTITIES_SHEEP_WHITE;
   до ENTITIES_SHEEP_ORANGE;
   до ENTITIES_SHEEP_MAGENTA;
   до ENTITIES_SHEEP_LIGHT_BLUE;
   до ENTITIES_SHEEP_YELLOW;
   до ENTITIES_SHEEP_LIME;
   до ENTITIES_SHEEP_PINK;
   до ENTITIES_SHEEP_GRAY;
   до ENTITIES_SHEEP_LIGHT_GRAY;
   до ENTITIES_SHEEP_CYAN;
   до ENTITIES_SHEEP_PURPLE;
   до ENTITIES_SHEEP_BLUE;
   до ENTITIES_SHEEP_BROWN;
   до ENTITIES_SHEEP_GREEN;
   до ENTITIES_SHEEP_RED;
   до ENTITIES_SHEEP_BLACK;
   до GAMEPLAY_FISHING;
   до GAMEPLAY_FISHING_JUNK;
   до GAMEPLAY_FISHING_TREASURE;
   до GAMEPLAY_FISHING_FISH;
   до GAMEPLAY_CAT_MORNING_GIFT;
   до GAMEPLAY_HERO_OF_THE_VILLAGE_ARMORER_GIFT;
   до GAMEPLAY_HERO_OF_THE_VILLAGE_BUTCHER_GIFT;
   до GAMEPLAY_HERO_OF_THE_VILLAGE_CARTOGRAPHER_GIFT;
   до GAMEPLAY_HERO_OF_THE_VILLAGE_CLERIC_GIFT;
   до GAMEPLAY_HERO_OF_THE_VILLAGE_FARMER_GIFT;
   до GAMEPLAY_HERO_OF_THE_VILLAGE_FISHERMAN_GIFT;
   до GAMEPLAY_HERO_OF_THE_VILLAGE_FLETCHER_GIFT;
   до GAMEPLAY_HERO_OF_THE_VILLAGE_LEATHERWORKER_GIFT;
   до GAMEPLAY_HERO_OF_THE_VILLAGE_LIBRARIAN_GIFT;
   до GAMEPLAY_HERO_OF_THE_VILLAGE_MASON_GIFT;
   до GAMEPLAY_HERO_OF_THE_VILLAGE_SHEPHERD_GIFT;
   до GAMEPLAY_HERO_OF_THE_VILLAGE_TOOLSMITH_GIFT;
   до GAMEPLAY_HERO_OF_THE_VILLAGE_WEAPONSMITH_GIFT;
   до PIGLIN_BARTERING;

   private static до register(String var0) {
      return register(new до(var0));
   }

   public static void ХЙШ() {
      LOOT_TABLES = Sets.newHashSet();
      READ_ONLY_LOOT_TABLES = Collections.unmodifiableSet(LOOT_TABLES);
      EMPTY = new до("empty");
      CHESTS_SPAWN_BONUS_CHEST = register("chests/spawn_bonus_chest");
      CHESTS_END_CITY_TREASURE = register("chests/end_city_treasure");
      CHESTS_SIMPLE_DUNGEON = register("chests/simple_dungeon");
      CHESTS_VILLAGE_VILLAGE_WEAPONSMITH = register("chests/village/village_weaponsmith");
      CHESTS_VILLAGE_VILLAGE_TOOLSMITH = register("chests/village/village_toolsmith");
      CHESTS_VILLAGE_VILLAGE_ARMORER = register("chests/village/village_armorer");
      CHESTS_VILLAGE_VILLAGE_CARTOGRAPHER = register("chests/village/village_cartographer");
      CHESTS_VILLAGE_VILLAGE_MASON = register("chests/village/village_mason");
      CHESTS_VILLAGE_VILLAGE_SHEPHERD = register("chests/village/village_shepherd");
      CHESTS_VILLAGE_VILLAGE_BUTCHER = register("chests/village/village_butcher");
      CHESTS_VILLAGE_VILLAGE_FLETCHER = register("chests/village/village_fletcher");
      CHESTS_VILLAGE_VILLAGE_FISHER = register("chests/village/village_fisher");
      CHESTS_VILLAGE_VILLAGE_TANNERY = register("chests/village/village_tannery");
      CHESTS_VILLAGE_VILLAGE_TEMPLE = register("chests/village/village_temple");
      CHESTS_VILLAGE_VILLAGE_DESERT_HOUSE = register("chests/village/village_desert_house");
      CHESTS_VILLAGE_VILLAGE_PLAINS_HOUSE = register("chests/village/village_plains_house");
      CHESTS_VILLAGE_VILLAGE_TAIGA_HOUSE = register("chests/village/village_taiga_house");
      CHESTS_VILLAGE_VILLAGE_SNOWY_HOUSE = register("chests/village/village_snowy_house");
      CHESTS_VILLAGE_VILLAGE_SAVANNA_HOUSE = register("chests/village/village_savanna_house");
      CHESTS_ABANDONED_MINESHAFT = register("chests/abandoned_mineshaft");
      CHESTS_NETHER_BRIDGE = register("chests/nether_bridge");
      CHESTS_STRONGHOLD_LIBRARY = register("chests/stronghold_library");
      CHESTS_STRONGHOLD_CROSSING = register("chests/stronghold_crossing");
      CHESTS_STRONGHOLD_CORRIDOR = register("chests/stronghold_corridor");
      CHESTS_DESERT_PYRAMID = register("chests/desert_pyramid");
      CHESTS_JUNGLE_TEMPLE = register("chests/jungle_temple");
      CHESTS_JUNGLE_TEMPLE_DISPENSER = register("chests/jungle_temple_dispenser");
      CHESTS_IGLOO_CHEST = register("chests/igloo_chest");
      CHESTS_WOODLAND_MANSION = register("chests/woodland_mansion");
      CHESTS_UNDERWATER_RUIN_SMALL = register("chests/underwater_ruin_small");
      CHESTS_UNDERWATER_RUIN_BIG = register("chests/underwater_ruin_big");
      CHESTS_BURIED_TREASURE = register("chests/buried_treasure");
      CHESTS_SHIPWRECK_MAP = register("chests/shipwreck_map");
      CHESTS_SHIPWRECK_SUPPLY = register("chests/shipwreck_supply");
      CHESTS_SHIPWRECK_TREASURE = register("chests/shipwreck_treasure");
      CHESTS_PILLAGER_OUTPOST = register("chests/pillager_outpost");
      BASTION_TREASURE = register("chests/bastion_treasure");
      BASTION_OTHER = register("chests/bastion_other");
      BASTION_BRIDGE = register("chests/bastion_bridge");
      BASTION_HOGLIN_STABLE = register("chests/bastion_hoglin_stable");
      RUINED_PORTAL = register("chests/ruined_portal");
      ENTITIES_SHEEP_WHITE = register("entities/sheep/white");
      ENTITIES_SHEEP_ORANGE = register("entities/sheep/orange");
      ENTITIES_SHEEP_MAGENTA = register("entities/sheep/magenta");
      ENTITIES_SHEEP_LIGHT_BLUE = register("entities/sheep/light_blue");
      ENTITIES_SHEEP_YELLOW = register("entities/sheep/yellow");
      ENTITIES_SHEEP_LIME = register("entities/sheep/lime");
      ENTITIES_SHEEP_PINK = register("entities/sheep/pink");
      ENTITIES_SHEEP_GRAY = register("entities/sheep/gray");
      ENTITIES_SHEEP_LIGHT_GRAY = register("entities/sheep/light_gray");
      ENTITIES_SHEEP_CYAN = register("entities/sheep/cyan");
      ENTITIES_SHEEP_PURPLE = register("entities/sheep/purple");
      ENTITIES_SHEEP_BLUE = register("entities/sheep/blue");
      ENTITIES_SHEEP_BROWN = register("entities/sheep/brown");
      ENTITIES_SHEEP_GREEN = register("entities/sheep/green");
      ENTITIES_SHEEP_RED = register("entities/sheep/red");
      ENTITIES_SHEEP_BLACK = register("entities/sheep/black");
      GAMEPLAY_FISHING = register("gameplay/fishing");
      GAMEPLAY_FISHING_JUNK = register("gameplay/fishing/junk");
      GAMEPLAY_FISHING_TREASURE = register("gameplay/fishing/treasure");
      GAMEPLAY_FISHING_FISH = register("gameplay/fishing/fish");
      GAMEPLAY_CAT_MORNING_GIFT = register("gameplay/cat_morning_gift");
      GAMEPLAY_HERO_OF_THE_VILLAGE_ARMORER_GIFT = register("gameplay/hero_of_the_village/armorer_gift");
      GAMEPLAY_HERO_OF_THE_VILLAGE_BUTCHER_GIFT = register("gameplay/hero_of_the_village/butcher_gift");
      GAMEPLAY_HERO_OF_THE_VILLAGE_CARTOGRAPHER_GIFT = register("gameplay/hero_of_the_village/cartographer_gift");
      GAMEPLAY_HERO_OF_THE_VILLAGE_CLERIC_GIFT = register("gameplay/hero_of_the_village/cleric_gift");
      GAMEPLAY_HERO_OF_THE_VILLAGE_FARMER_GIFT = register("gameplay/hero_of_the_village/farmer_gift");
      GAMEPLAY_HERO_OF_THE_VILLAGE_FISHERMAN_GIFT = register("gameplay/hero_of_the_village/fisherman_gift");
      GAMEPLAY_HERO_OF_THE_VILLAGE_FLETCHER_GIFT = register("gameplay/hero_of_the_village/fletcher_gift");
      GAMEPLAY_HERO_OF_THE_VILLAGE_LEATHERWORKER_GIFT = register("gameplay/hero_of_the_village/leatherworker_gift");
      GAMEPLAY_HERO_OF_THE_VILLAGE_LIBRARIAN_GIFT = register("gameplay/hero_of_the_village/librarian_gift");
      GAMEPLAY_HERO_OF_THE_VILLAGE_MASON_GIFT = register("gameplay/hero_of_the_village/mason_gift");
      GAMEPLAY_HERO_OF_THE_VILLAGE_SHEPHERD_GIFT = register("gameplay/hero_of_the_village/shepherd_gift");
      GAMEPLAY_HERO_OF_THE_VILLAGE_TOOLSMITH_GIFT = register("gameplay/hero_of_the_village/toolsmith_gift");
      GAMEPLAY_HERO_OF_THE_VILLAGE_WEAPONSMITH_GIFT = register("gameplay/hero_of_the_village/weaponsmith_gift");
      PIGLIN_BARTERING = register("gameplay/piglin_bartering");
   }

   public static Set getReadOnlyLootTables() {
      return READ_ONLY_LOOT_TABLES;
   }

   private static до register(до var0) {
      if (LOOT_TABLES.add(var0)) {
         return var0;
      } else {
         throw new IllegalArgumentException(var0 + " is already a registered built-in loot table");
      }
   }
}
