package sg;

import com.google.common.collect.Maps;
import java.util.Map;

public class Сl implements Щм {
   static Map REGISTRY;
   й8 IMPOSSIBLE;
   Л5 PLAYER_KILLED_ENTITY;
   Л5 ENTITY_KILLED_PLAYER;
   ЗЮ ENTER_BLOCK;
   мЯ INVENTORY_CHANGED;
   юС RECIPE_UNLOCKED;
   弟х PLAYER_HURT_ENTITY;
   Эу ENTITY_HURT_PLAYER;
   Сн ENCHANTED_ITEM;
   1ч FILLED_BUCKET;
   иП BREWED_POTION;
   ЕI CONSTRUCT_BEACON;
   ЮН USED_ENDER_EYE;
   мь SUMMONED_ENTITY;
   бъ BRED_ANIMALS;
   2ь LOCATION;
   2ь SLEPT_IN_BED;
   БЮ CURED_ZOMBIE_VILLAGER;
   8Ъ VILLAGER_TRADE;
   O4 ITEM_DURABILITY_CHANGED;
   诶Я LEVITATION;
   ея CHANGED_DIMENSION;
   IЦ TICK;
   0ь TAME_ANIMAL;
   4诶 PLACED_BLOCK;
   Ък CONSUME_ITEM;
   р2 EFFECTS_CHANGED;
   ЕO USED_TOTEM;
   39 NETHER_TRAVEL;
   з衣 FISHING_ROD_HOOKED;
   пO CHANNELED_LIGHTNING;
   хщ SHOT_CROSSBOW;
   _в KILLED_BY_CROSSBOW;
   2ь HERO_OF_THE_VILLAGE;
   2ь VOLUNTARY_EXILE;
   弟Ф SLIDE_DOWN_BLOCK;
   РД BEE_NEST_DESTROYED;
   эц TARGET_HIT;
   й3 RIGHT_CLICK_BLOCK_WITH_ITEM;
   lЛ PLAYER_GENERATES_CONTAINER_LOOT;
   уТ THROWN_ITEM_PICKED_UP_BY_ENTITY;
   Х3 PLAYER_ENTITY_INTERACTION;

   private static Щм register(Щм var0) {
      if (REGISTRY.containsKey(var0.getId())) {
         throw new IllegalArgumentException("Duplicate criterion id " + var0.getId());
      } else {
         REGISTRY.put(var0.getId(), var0);
         return var0;
      }
   }

   public static void жжЖ() {
      REGISTRY = Maps.newHashMap();
      IMPOSSIBLE = (й8)register(new й8());
      PLAYER_KILLED_ENTITY = (Л5)register(new Л5(new до("player_killed_entity")));
      ENTITY_KILLED_PLAYER = (Л5)register(new Л5(new до("entity_killed_player")));
      ENTER_BLOCK = (ЗЮ)register(new ЗЮ());
      INVENTORY_CHANGED = (мЯ)register(new мЯ());
      RECIPE_UNLOCKED = (юС)register(new юС());
      PLAYER_HURT_ENTITY = (弟х)register(new 弟х());
      ENTITY_HURT_PLAYER = (Эу)register(new Эу());
      ENCHANTED_ITEM = (Сн)register(new Сн());
      FILLED_BUCKET = (1ч)register(new 1ч());
      BREWED_POTION = (иП)register(new иП());
      CONSTRUCT_BEACON = (ЕI)register(new ЕI());
      USED_ENDER_EYE = (ЮН)register(new ЮН());
      SUMMONED_ENTITY = (мь)register(new мь());
      BRED_ANIMALS = (бъ)register(new бъ());
      LOCATION = (2ь)register(new 2ь(new до("location")));
      SLEPT_IN_BED = (2ь)register(new 2ь(new до("slept_in_bed")));
      CURED_ZOMBIE_VILLAGER = (БЮ)register(new БЮ());
      VILLAGER_TRADE = (8Ъ)register(new 8Ъ());
      ITEM_DURABILITY_CHANGED = (O4)register(new O4());
      LEVITATION = (诶Я)register(new 诶Я());
      CHANGED_DIMENSION = (ея)register(new ея());
      TICK = (IЦ)register(new IЦ());
      TAME_ANIMAL = (0ь)register(new 0ь());
      PLACED_BLOCK = (4诶)register(new 4诶());
      CONSUME_ITEM = (Ък)register(new Ък());
      EFFECTS_CHANGED = (р2)register(new р2());
      USED_TOTEM = (ЕO)register(new ЕO());
      NETHER_TRAVEL = (39)register(new 39());
      FISHING_ROD_HOOKED = (з衣)register(new з衣());
      CHANNELED_LIGHTNING = (пO)register(new пO());
      SHOT_CROSSBOW = (хщ)register(new хщ());
      KILLED_BY_CROSSBOW = (_в)register(new _в());
      HERO_OF_THE_VILLAGE = (2ь)register(new 2ь(new до("hero_of_the_village")));
      VOLUNTARY_EXILE = (2ь)register(new 2ь(new до("voluntary_exile")));
      SLIDE_DOWN_BLOCK = (弟Ф)register(new 弟Ф());
      BEE_NEST_DESTROYED = (РД)register(new РД());
      TARGET_HIT = (эц)register(new эц());
      RIGHT_CLICK_BLOCK_WITH_ITEM = (й3)register(new й3());
      PLAYER_GENERATES_CONTAINER_LOOT = (lЛ)register(new lЛ());
      THROWN_ITEM_PICKED_UP_BY_ENTITY = (уТ)register(new уТ());
      PLAYER_ENTITY_INTERACTION = (Х3)register(new Х3());
   }

   public static Щм get(до var0) {
      return (Щм)REGISTRY.get(var0);
   }

   public static Iterable getAll() {
      return REGISTRY.values();
   }
}
