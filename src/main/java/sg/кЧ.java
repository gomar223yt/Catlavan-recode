package sg;

import com.google.common.collect.Maps;
import java.util.Map;
import java.util.Optional;
import java.util.function.Supplier;

public final class кЧ implements Supplier {
   кЧ PLAINS;
   кЧ DESERT;
   кЧ JUNGLE;
   кЧ SAVANNA;
   кЧ SNOW;
   кЧ SWAMP;
   кЧ TAIGA;
   Map BY_BIOME;
   String field_242370_h;

   public static кЧ func_242371_a(Optional var0) {
      return var0.<кЧ>flatMap(var0x -> Optional.ofNullable((кЧ)BY_BIOME.get(var0x))).orElse(PLAINS);
   }

   public static void оэ() {
      DESERT = register("desert");
      JUNGLE = register("jungle");
      PLAINS = register("plains");
      SAVANNA = register("savanna");
      SNOW = register("snow");
      SWAMP = register("swamp");
      TAIGA = register("taiga");
      BY_BIOME = (Map)诶У.make(Maps.newHashMap(), var0 -> {
         var0.put(Бк.BADLANDS, DESERT);
         var0.put(Бк.BADLANDS_PLATEAU, DESERT);
         var0.put(Бк.DESERT, DESERT);
         var0.put(Бк.DESERT_HILLS, DESERT);
         var0.put(Бк.DESERT_LAKES, DESERT);
         var0.put(Бк.ERODED_BADLANDS, DESERT);
         var0.put(Бк.MODIFIED_BADLANDS_PLATEAU, DESERT);
         var0.put(Бк.MODIFIED_WOODED_BADLANDS_PLATEAU, DESERT);
         var0.put(Бк.WOODED_BADLANDS_PLATEAU, DESERT);
         var0.put(Бк.BAMBOO_JUNGLE, JUNGLE);
         var0.put(Бк.BAMBOO_JUNGLE_HILLS, JUNGLE);
         var0.put(Бк.JUNGLE, JUNGLE);
         var0.put(Бк.JUNGLE_EDGE, JUNGLE);
         var0.put(Бк.JUNGLE_HILLS, JUNGLE);
         var0.put(Бк.MODIFIED_JUNGLE, JUNGLE);
         var0.put(Бк.MODIFIED_JUNGLE_EDGE, JUNGLE);
         var0.put(Бк.SAVANNA_PLATEAU, SAVANNA);
         var0.put(Бк.SAVANNA, SAVANNA);
         var0.put(Бк.SHATTERED_SAVANNA, SAVANNA);
         var0.put(Бк.SHATTERED_SAVANNA_PLATEAU, SAVANNA);
         var0.put(Бк.DEEP_FROZEN_OCEAN, SNOW);
         var0.put(Бк.FROZEN_OCEAN, SNOW);
         var0.put(Бк.FROZEN_RIVER, SNOW);
         var0.put(Бк.ICE_SPIKES, SNOW);
         var0.put(Бк.SNOWY_BEACH, SNOW);
         var0.put(Бк.SNOWY_MOUNTAINS, SNOW);
         var0.put(Бк.SNOWY_TAIGA, SNOW);
         var0.put(Бк.SNOWY_TAIGA_HILLS, SNOW);
         var0.put(Бк.SNOWY_TAIGA_MOUNTAINS, SNOW);
         var0.put(Бк.SNOWY_TUNDRA, SNOW);
         var0.put(Бк.SWAMP, SWAMP);
         var0.put(Бк.SWAMP_HILLS, SWAMP);
         var0.put(Бк.GIANT_SPRUCE_TAIGA, TAIGA);
         var0.put(Бк.GIANT_SPRUCE_TAIGA_HILLS, TAIGA);
         var0.put(Бк.GIANT_TREE_TAIGA, TAIGA);
         var0.put(Бк.GIANT_TREE_TAIGA_HILLS, TAIGA);
         var0.put(Бк.GRAVELLY_MOUNTAINS, TAIGA);
         var0.put(Бк.MODIFIED_GRAVELLY_MOUNTAINS, TAIGA);
         var0.put(Бк.MOUNTAIN_EDGE, TAIGA);
         var0.put(Бк.MOUNTAINS, TAIGA);
         var0.put(Бк.TAIGA, TAIGA);
         var0.put(Бк.TAIGA_HILLS, TAIGA);
         var0.put(Бк.TAIGA_MOUNTAINS, TAIGA);
         var0.put(Бк.WOODED_MOUNTAINS, TAIGA);
      });
   }

   private static кЧ register(String var0) {
      return (кЧ)2У.register(2У.VILLAGER_TYPE, new до(var0), new кЧ(var0));
   }

   private кЧ(String var1) {
      this.field_242370_h = var1;
   }

   @Override
   public String toString() {
      return this.field_242370_h;
   }
}
