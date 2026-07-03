package sg;

import com.google.common.collect.Maps;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import java.util.Map;

public class ЭБ implements SuggestionProvider {
   Map REGISTRY;
   static SuggestionProvider ASK_SERVER;
   до ASK_SERVER_ID;
   SuggestionProvider ALL_RECIPES;
   SuggestionProvider AVAILABLE_SOUNDS;
   SuggestionProvider field_239574_d_;
   SuggestionProvider SUMMONABLE_ENTITIES;

   public static SuggestionProvider get(до var0) {
      return REGISTRY.getOrDefault(var0, ASK_SERVER);
   }

   public static SuggestionProvider register(до var0, SuggestionProvider var1) {
      if (REGISTRY.containsKey(var0)) {
         throw new IllegalArgumentException("A command suggestion provider is already registered with the name " + var0);
      } else {
         REGISTRY.put(var0, var1);
         return new еЧ(var0, var1);
      }
   }

   public static до getId(SuggestionProvider var0) {
      return var0 instanceof еЧ ? ((еЧ)var0).id : ASK_SERVER_ID;
   }

   public static SuggestionProvider ensureKnown(SuggestionProvider var0) {
      return var0 instanceof еЧ ? var0 : ASK_SERVER;
   }

   public static void Пж() {
      REGISTRY = Maps.newHashMap();
      ASK_SERVER_ID = new до("ask_server");
      ASK_SERVER = register(ASK_SERVER_ID, (var0, var1) -> ((Фя)var0.getSource()).getSuggestionsFromServer(var0, var1));
      ALL_RECIPES = register(new до("all_recipes"), (var0, var1) -> Фя.func_212476_a(((Фя)var0.getSource()).getRecipeResourceLocations(), var1));
      AVAILABLE_SOUNDS = register(new до("available_sounds"), (var0, var1) -> Фя.suggestIterable(((Фя)var0.getSource()).getSoundResourceLocations(), var1));
      field_239574_d_ = register(
         new до("available_biomes"), (var0, var1) -> Фя.suggestIterable(((Фя)var0.getSource()).func_241861_q().getRegistry(2У.BIOME_KEY).keySet(), var1)
      );
      SUMMONABLE_ENTITIES = register(
         new до("summonable_entities"),
         (var0, var1) -> Фя.func_201725_a(
               2У.ENTITY_TYPE.stream().filter(1Х::isSummonable), var1, 1Х::getKey, var0x -> new йа(诶У.makeTranslationKey("entity", 1Х.getKey(var0x)))
            )
      );
   }
}
