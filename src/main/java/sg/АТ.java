package sg;

import java.util.function.Predicate;

public class АТ implements 弟5 {
   2А INVERTED;
   2А ALTERNATIVE;
   2А RANDOM_CHANCE;
   2А RANDOM_CHANCE_WITH_LOOTING;
   2А ENTITY_PROPERTIES;
   2А KILLED_BY_PLAYER;
   2А ENTITY_SCORES;
   2А BLOCK_STATE_PROPERTY;
   2А MATCH_TOOL;
   2А TABLE_BONUS;
   2А SURVIVES_EXPLOSION;
   2А DAMAGE_SOURCE_PROPERTIES;
   2А LOCATION_CHECK;
   2А WEATHER_CHECK;
   2А REFERENCE;
   2А TIME_CHECK;

   public static Predicate or(Predicate[] var0) {
      switch (var0.length) {
         case 0:
            return var0x -> false;
         case 1:
            return var0[0];
         case 2:
            return var0[0].or(var0[1]);
         default:
            return var1 -> {
               for (Predicate var5 : var0) {
                  if (var5.test(var1)) {
                     return true;
                  }
               }

               return false;
            };
      }
   }

   private static 2А register(String var0, 弟5 var1) {
      return (2А)2У.register(2У.LOOT_CONDITION_TYPE, new до(var0), new 2А(var1));
   }

   public static void нЖ() {
      INVERTED = register("inverted", new ЭА());
      ALTERNATIVE = register("alternative", new Щ衣());
      RANDOM_CHANCE = register("random_chance", new Iт());
      RANDOM_CHANCE_WITH_LOOTING = register("random_chance_with_looting", new ъШ());
      ENTITY_PROPERTIES = register("entity_properties", new К4());
      KILLED_BY_PLAYER = register("killed_by_player", new нЛ());
      ENTITY_SCORES = register("entity_scores", new фк());
      BLOCK_STATE_PROPERTY = register("block_state_property", new Iм());
      MATCH_TOOL = register("match_tool", new 8Ч());
      TABLE_BONUS = register("table_bonus", new ОА());
      SURVIVES_EXPLOSION = register("survives_explosion", new Уа());
      DAMAGE_SOURCE_PROPERTIES = register("damage_source_properties", new НЬ());
      LOCATION_CHECK = register("location_check", new цК());
      WEATHER_CHECK = register("weather_check", new ЭС());
      REFERENCE = register("reference", new жй());
      TIME_CHECK = register("time_check", new ЛЮ());
   }

   public static Object func_237474_a_() {
      return юН.getLootTypeRegistryWrapper(2У.LOOT_CONDITION_TYPE, "condition", "condition", _Ъ::func_230419_b_).getSerializer();
   }

   public static Predicate and(Predicate[] var0) {
      switch (var0.length) {
         case 0:
            return var0x -> true;
         case 1:
            return var0[0];
         case 2:
            return var0[0].and(var0[1]);
         default:
            return var1 -> {
               for (Predicate var5 : var0) {
                  if (!var5.test(var1)) {
                     return false;
                  }
               }

               return true;
            };
      }
   }
}
