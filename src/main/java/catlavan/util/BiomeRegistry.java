package catlavan.util;

import catlavan.render.WorldRegionCache;
import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.function.Supplier;
import sg.1У;
import sg.2У;
import sg.2衣;
import sg.Бк;
import sg.В8;
import sg.Вг;
import sg.да;
import sg.до;
import sg.кЯ;
import sg.мд;
import sg.цМ;
import sg.щ1;
import sg.西ж;

public class BiomeRegistry implements Supplier {
   static 2У registry;
   static 1У defaultBiome;
   static 1У swampBiome;
   static 1У swampHillsBiome;

   public static до getKeyForBiome(1У var0) {
      return getRegistry().getKey(var0);
   }

   public static void initFromWorld(Вг var0) {
      registry = getRegistryFromWorld(var0);
      defaultBiome = getOrCreateBiome(registry, Бк.PLAINS, () -> щ1.makePlainsBiome(false));
      swampBiome = getOrCreateBiome(registry, Бк.SWAMP, () -> щ1.makeGenericSwampBiome(-0.2F, 0.1F, false));
      swampHillsBiome = getOrCreateBiome(registry, Бк.SWAMP_HILLS, () -> щ1.makeGenericSwampBiome(-0.1F, 0.3F, true));
   }

   public static int getIdForBiome(1У var0) {
      return getRegistry().getId(var0);
   }

   public static List toResourceLocationList(Collection var0) {
      ArrayList var1 = new ArrayList();

      for (до var3 : var0) {
         2衣 var4 = 2衣.я(var3);
         if (var4 != null) {
            var1.add(var4);
         }
      }

      return var1;
   }

   public static 1У getBiomeAt(В8 var0, цМ var1) {
      1У var2 = defaultBiome;
      if (var0 instanceof WorldRegionCache) {
         var2 = ((WorldRegionCache)var0).getBiomeAt(var1);
      } else if (var0 instanceof да) {
         var2 = ((да)var0).getBiome(var1);
      }

      return var2;
   }

   public static int getIdForKey(до var0) {
      1У var1 = getBiomeForKey(var0);
      return getRegistry().getId(var1);
   }

   public static void reloadFromCurrentWorld() {
      registry = getRegistryFromWorld(西ж.getInstance().world);
      defaultBiome = getOrCreateBiome(registry, Бк.PLAINS, () -> щ1.makePlainsBiome(false));
      swampBiome = getOrCreateBiome(registry, Бк.SWAMP, () -> щ1.makeGenericSwampBiome(-0.2F, 0.1F, false));
      swampHillsBiome = getOrCreateBiome(registry, Бк.SWAMP_HILLS, () -> щ1.makeGenericSwampBiome(-0.1F, 0.3F, true));
   }

   public static Set getAllBiomeKeys() {
      return getRegistry().keySet();
   }

   private static 1У getOrCreateBiome(2У var0, мд var1, Supplier var2) {
      1У var3 = (1У)var0.getValueForKey(var1);
      if (var3 == null) {
         var3 = (1У)var2.get();
      }

      return var3;
   }

   public static List getAllBiomes() {
      return Lists.newArrayList(registry);
   }

   public static 2У getRegistry() {
      return registry;
   }

   public static 2衣 getEntryForKey(до var0) {
      return 2衣.я(var0);
   }

   public static 1У getBiomeForKey(до var0) {
      return (1У)getRegistry().getOrDefault(var0);
   }

   public static 2У getRegistryFromWorld(Вг var0) {
      return (2У)(var0 != null ? var0.func_241828_r().getRegistry(2У.BIOME_KEY) : кЯ.BIOME);
   }

   public static List getAllBiomeResourceLocations() {
      return toResourceLocationList(getAllBiomeKeys());
   }
}
