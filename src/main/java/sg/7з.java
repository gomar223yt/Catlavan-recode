package sg;

import com.mojang.datafixers.DSL.TypeReference;

public class 7з implements TypeReference {
   TypeReference LEVEL;
   TypeReference PLAYER;
   TypeReference CHUNK;
   TypeReference HOTBAR;
   TypeReference OPTIONS;
   TypeReference STRUCTURE;
   TypeReference STATS;
   TypeReference SAVED_DATA;
   TypeReference ADVANCEMENTS;
   TypeReference POI_CHUNK;
   TypeReference BLOCK_ENTITY;
   TypeReference ITEM_STACK;
   TypeReference BLOCK_STATE;
   TypeReference ENTITY_NAME;
   TypeReference ENTITY_TYPE;
   TypeReference ENTITY;
   TypeReference BLOCK_NAME;
   TypeReference ITEM_NAME;
   TypeReference UNTAGGED_SPAWNER;
   TypeReference STRUCTURE_FEATURE;
   TypeReference OBJECTIVE;
   TypeReference TEAM;
   TypeReference RECIPE;
   TypeReference BIOME;
   TypeReference WORLD_GEN_SETTINGS;

   public static void Гй() {
      LEVEL = () -> "level";
      PLAYER = () -> "player";
      CHUNK = () -> "chunk";
      HOTBAR = () -> "hotbar";
      OPTIONS = () -> "options";
      STRUCTURE = () -> "structure";
      STATS = () -> "stats";
      SAVED_DATA = () -> "saved_data";
      ADVANCEMENTS = () -> "advancements";
      POI_CHUNK = () -> "poi_chunk";
      BLOCK_ENTITY = () -> "block_entity";
      ITEM_STACK = () -> "item_stack";
      BLOCK_STATE = () -> "block_state";
      ENTITY_NAME = () -> "entity_name";
      ENTITY_TYPE = () -> "entity_tree";
      ENTITY = () -> "entity";
      BLOCK_NAME = () -> "block_name";
      ITEM_NAME = () -> "item_name";
      UNTAGGED_SPAWNER = () -> "untagged_spawner";
      STRUCTURE_FEATURE = () -> "structure_feature";
      OBJECTIVE = () -> "objective";
      TEAM = () -> "team";
      RECIPE = () -> "recipe";
      BIOME = () -> "biome";
      WORLD_GEN_SETTINGS = () -> "world_gen_settings";
   }
}
