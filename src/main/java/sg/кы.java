package sg;

import com.mojang.serialization.Codec;
import java.util.Optional;
import java.util.function.Supplier;

public class кы implements Supplier {
   кы DUMMY;
   кы HOME;
   кы JOB_SITE;
   кы POTENTIAL_JOB_SITE;
   кы MEETING_POINT;
   кы SECONDARY_JOB_SITE;
   кы MOBS;
   кы VISIBLE_MOBS;
   кы VISIBLE_VILLAGER_BABIES;
   кы NEAREST_PLAYERS;
   кы NEAREST_VISIBLE_PLAYER;
   кы NEAREST_VISIBLE_TARGETABLE_PLAYER;
   кы WALK_TARGET;
   кы LOOK_TARGET;
   кы ATTACK_TARGET;
   кы ATTACK_COOLING_DOWN;
   кы INTERACTION_TARGET;
   кы BREED_TARGET;
   кы RIDE_TARGET;
   кы PATH;
   кы INTERACTABLE_DOORS;
   кы OPENED_DOORS;
   кы NEAREST_BED;
   кы HURT_BY;
   кы HURT_BY_ENTITY;
   кы AVOID_TARGET;
   кы NEAREST_HOSTILE;
   кы HIDING_PLACE;
   кы HEARD_BELL_TIME;
   кы CANT_REACH_WALK_TARGET_SINCE;
   кы GOLEM_DETECTED_RECENTLY;
   кы LAST_SLEPT;
   кы LAST_WOKEN;
   кы LAST_WORKED_AT_POI;
   кы NEAREST_VISIBLE_ADULT;
   кы NEAREST_VISIBLE_WANTED_ITEM;
   кы NEAREST_VISIBLE_NEMESIS;
   кы ANGRY_AT;
   кы UNIVERSAL_ANGER;
   кы ADMIRING_ITEM;
   кы TIME_TRYING_TO_REACH_ADMIRE_ITEM;
   кы DISABLE_WALK_TO_ADMIRE_ITEM;
   кы ADMIRING_DISABLED;
   кы HUNTED_RECENTLY;
   кы CELEBRATE_LOCATION;
   кы DANCING;
   кы NEAREST_VISIBLE_HUNTABLE_HOGLIN;
   кы NEAREST_VISIBLE_BABY_HOGLIN;
   кы NEAREST_TARGETABLE_PLAYER_NOT_WEARING_GOLD;
   кы NEAREST_ADULT_PIGLINS;
   кы NEAREST_VISIBLE_ADULT_PIGLINS;
   кы NEAREST_VISIBLE_ADULT_HOGLINS;
   кы NEAREST_VISIBLE_ADULT_PIGLIN;
   кы NEAREST_VISIBLE_ZOMBIFIED;
   кы VISIBLE_ADULT_PIGLIN_COUNT;
   кы VISIBLE_ADULT_HOGLIN_COUNT;
   кы NEAREST_PLAYER_HOLDING_WANTED_ITEM;
   кы ATE_RECENTLY;
   кы NEAREST_REPELLENT;
   кы PACIFIED;
   Optional memoryCodec;

   private static кы registerWithCodec(String var0, Codec var1) {
      return (кы)2У.register(2У.MEMORY_MODULE_TYPE, new до(var0), new кы(Optional.of(var1)));
   }

   public static void lФ() {
      DUMMY = register("dummy");
      HOME = registerWithCodec("home", ъ5.CODEC);
      JOB_SITE = registerWithCodec("job_site", ъ5.CODEC);
      POTENTIAL_JOB_SITE = registerWithCodec("potential_job_site", ъ5.CODEC);
      MEETING_POINT = registerWithCodec("meeting_point", ъ5.CODEC);
      SECONDARY_JOB_SITE = register("secondary_job_site");
      MOBS = register("mobs");
      VISIBLE_MOBS = register("visible_mobs");
      VISIBLE_VILLAGER_BABIES = register("visible_villager_babies");
      NEAREST_PLAYERS = register("nearest_players");
      NEAREST_VISIBLE_PLAYER = register("nearest_visible_player");
      NEAREST_VISIBLE_TARGETABLE_PLAYER = register("nearest_visible_targetable_player");
      WALK_TARGET = register("walk_target");
      LOOK_TARGET = register("look_target");
      ATTACK_TARGET = register("attack_target");
      ATTACK_COOLING_DOWN = register("attack_cooling_down");
      INTERACTION_TARGET = register("interaction_target");
      BREED_TARGET = register("breed_target");
      RIDE_TARGET = register("ride_target");
      PATH = register("path");
      INTERACTABLE_DOORS = register("interactable_doors");
      OPENED_DOORS = register("doors_to_close");
      NEAREST_BED = register("nearest_bed");
      HURT_BY = register("hurt_by");
      HURT_BY_ENTITY = register("hurt_by_entity");
      AVOID_TARGET = register("avoid_target");
      NEAREST_HOSTILE = register("nearest_hostile");
      HIDING_PLACE = register("hiding_place");
      HEARD_BELL_TIME = register("heard_bell_time");
      CANT_REACH_WALK_TARGET_SINCE = register("cant_reach_walk_target_since");
      GOLEM_DETECTED_RECENTLY = registerWithCodec("golem_detected_recently", Codec.BOOL);
      LAST_SLEPT = registerWithCodec("last_slept", Codec.LONG);
      LAST_WOKEN = registerWithCodec("last_woken", Codec.LONG);
      LAST_WORKED_AT_POI = registerWithCodec("last_worked_at_poi", Codec.LONG);
      NEAREST_VISIBLE_ADULT = register("nearest_visible_adult");
      NEAREST_VISIBLE_WANTED_ITEM = register("nearest_visible_wanted_item");
      NEAREST_VISIBLE_NEMESIS = register("nearest_visible_nemesis");
      ANGRY_AT = registerWithCodec("angry_at", хф.CODEC);
      UNIVERSAL_ANGER = registerWithCodec("universal_anger", Codec.BOOL);
      ADMIRING_ITEM = registerWithCodec("admiring_item", Codec.BOOL);
      TIME_TRYING_TO_REACH_ADMIRE_ITEM = register("time_trying_to_reach_admire_item");
      DISABLE_WALK_TO_ADMIRE_ITEM = register("disable_walk_to_admire_item");
      ADMIRING_DISABLED = registerWithCodec("admiring_disabled", Codec.BOOL);
      HUNTED_RECENTLY = registerWithCodec("hunted_recently", Codec.BOOL);
      CELEBRATE_LOCATION = register("celebrate_location");
      DANCING = register("dancing");
      NEAREST_VISIBLE_HUNTABLE_HOGLIN = register("nearest_visible_huntable_hoglin");
      NEAREST_VISIBLE_BABY_HOGLIN = register("nearest_visible_baby_hoglin");
      NEAREST_TARGETABLE_PLAYER_NOT_WEARING_GOLD = register("nearest_targetable_player_not_wearing_gold");
      NEAREST_ADULT_PIGLINS = register("nearby_adult_piglins");
      NEAREST_VISIBLE_ADULT_PIGLINS = register("nearest_visible_adult_piglins");
      NEAREST_VISIBLE_ADULT_HOGLINS = register("nearest_visible_adult_hoglins");
      NEAREST_VISIBLE_ADULT_PIGLIN = register("nearest_visible_adult_piglin");
      NEAREST_VISIBLE_ZOMBIFIED = register("nearest_visible_zombified");
      VISIBLE_ADULT_PIGLIN_COUNT = register("visible_adult_piglin_count");
      VISIBLE_ADULT_HOGLIN_COUNT = register("visible_adult_hoglin_count");
      NEAREST_PLAYER_HOLDING_WANTED_ITEM = register("nearest_player_holding_wanted_item");
      ATE_RECENTLY = register("ate_recently");
      NEAREST_REPELLENT = register("nearest_repellent");
      PACIFIED = register("pacified");
   }

   private static кы register(String var0) {
      return (кы)2У.register(2У.MEMORY_MODULE_TYPE, new до(var0), new кы(Optional.empty()));
   }

   public Optional getMemoryCodec() {
      return this.memoryCodec;
   }

   @Override
   public String toString() {
      return 2У.MEMORY_MODULE_TYPE.getKey(this).toString();
   }

   private кы(Optional var1) {
      this.memoryCodec = var1.map(П衣::createCodec);
   }
}
