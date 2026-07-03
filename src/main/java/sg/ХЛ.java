package sg;

import it.unimi.dsi.fastutil.ints.Int2IntMap;
import it.unimi.dsi.fastutil.ints.Int2IntOpenHashMap;
import java.util.function.Consumer;
import java.util.function.LongFunction;

public class ХЛ implements Consumer {
   Int2IntMap field_242937_a;

   public static boolean areBiomesSimilar(int var0, int var1) {
      return var0 == var1 ? true : field_242937_a.get(var0) == field_242937_a.get(var1);
   }

   public static ьИ func_237215_a_(long var0, boolean var2, int var3, int var4) {
      byte var5 = 25;
      ПO var6 = func_237216_a_(var2, var3, var4, var2x -> new гз(25, var0, var2x));
      return new ьИ(var6);
   }

   protected static boolean isShallowOcean(int var0) {
      return var0 == 44 || var0 == 45 || var0 == 0 || var0 == 46 || var0 == 10;
   }

   private static void func_242939_a(Int2IntOpenHashMap var0, АO var1, int var2) {
      var0.put(var2, var1.ordinal());
   }

   public static void пЧ() {
      field_242937_a = (Int2IntMap)诶У.make(new Int2IntOpenHashMap(), var0 -> {
         func_242939_a(var0, АO.BEACH, 16);
         func_242939_a(var0, АO.BEACH, 26);
         func_242939_a(var0, АO.DESERT, 2);
         func_242939_a(var0, АO.DESERT, 17);
         func_242939_a(var0, АO.DESERT, 130);
         func_242939_a(var0, АO.EXTREME_HILLS, 131);
         func_242939_a(var0, АO.EXTREME_HILLS, 162);
         func_242939_a(var0, АO.EXTREME_HILLS, 20);
         func_242939_a(var0, АO.EXTREME_HILLS, 3);
         func_242939_a(var0, АO.EXTREME_HILLS, 34);
         func_242939_a(var0, АO.FOREST, 27);
         func_242939_a(var0, АO.FOREST, 28);
         func_242939_a(var0, АO.FOREST, 29);
         func_242939_a(var0, АO.FOREST, 157);
         func_242939_a(var0, АO.FOREST, 132);
         func_242939_a(var0, АO.FOREST, 4);
         func_242939_a(var0, АO.FOREST, 155);
         func_242939_a(var0, АO.FOREST, 156);
         func_242939_a(var0, АO.FOREST, 18);
         func_242939_a(var0, АO.ICY, 140);
         func_242939_a(var0, АO.ICY, 13);
         func_242939_a(var0, АO.ICY, 12);
         func_242939_a(var0, АO.JUNGLE, 168);
         func_242939_a(var0, АO.JUNGLE, 169);
         func_242939_a(var0, АO.JUNGLE, 21);
         func_242939_a(var0, АO.JUNGLE, 23);
         func_242939_a(var0, АO.JUNGLE, 22);
         func_242939_a(var0, АO.JUNGLE, 149);
         func_242939_a(var0, АO.JUNGLE, 151);
         func_242939_a(var0, АO.MESA, 37);
         func_242939_a(var0, АO.MESA, 165);
         func_242939_a(var0, АO.MESA, 167);
         func_242939_a(var0, АO.MESA, 166);
         func_242939_a(var0, АO.BADLANDS_PLATEAU, 39);
         func_242939_a(var0, АO.BADLANDS_PLATEAU, 38);
         func_242939_a(var0, АO.MUSHROOM, 14);
         func_242939_a(var0, АO.MUSHROOM, 15);
         func_242939_a(var0, АO.NONE, 25);
         func_242939_a(var0, АO.OCEAN, 46);
         func_242939_a(var0, АO.OCEAN, 49);
         func_242939_a(var0, АO.OCEAN, 50);
         func_242939_a(var0, АO.OCEAN, 48);
         func_242939_a(var0, АO.OCEAN, 24);
         func_242939_a(var0, АO.OCEAN, 47);
         func_242939_a(var0, АO.OCEAN, 10);
         func_242939_a(var0, АO.OCEAN, 45);
         func_242939_a(var0, АO.OCEAN, 0);
         func_242939_a(var0, АO.OCEAN, 44);
         func_242939_a(var0, АO.PLAINS, 1);
         func_242939_a(var0, АO.PLAINS, 129);
         func_242939_a(var0, АO.RIVER, 11);
         func_242939_a(var0, АO.RIVER, 7);
         func_242939_a(var0, АO.SAVANNA, 35);
         func_242939_a(var0, АO.SAVANNA, 36);
         func_242939_a(var0, АO.SAVANNA, 163);
         func_242939_a(var0, АO.SAVANNA, 164);
         func_242939_a(var0, АO.SWAMP, 6);
         func_242939_a(var0, АO.SWAMP, 134);
         func_242939_a(var0, АO.TAIGA, 160);
         func_242939_a(var0, АO.TAIGA, 161);
         func_242939_a(var0, АO.TAIGA, 32);
         func_242939_a(var0, АO.TAIGA, 33);
         func_242939_a(var0, АO.TAIGA, 30);
         func_242939_a(var0, АO.TAIGA, 31);
         func_242939_a(var0, АO.TAIGA, 158);
         func_242939_a(var0, АO.TAIGA, 5);
         func_242939_a(var0, АO.TAIGA, 19);
         func_242939_a(var0, АO.TAIGA, 133);
      });
   }

   private static ПO repeat(long var0, ът var2, ПO var3, int var4, LongFunction var5) {
      ПO var6 = var3;

      for (int var7 = 0; var7 < var4; var7++) {
         var6 = var2.apply((мп)var5.apply(var0 + (long)var7), var6);
      }

      return var6;
   }

   protected static boolean isOcean(int var0) {
      return var0 == 44 || var0 == 45 || var0 == 0 || var0 == 46 || var0 == 10 || var0 == 47 || var0 == 48 || var0 == 24 || var0 == 49 || var0 == 50;
   }

   private static ПO func_237216_a_(boolean var0, int var1, int var2, LongFunction var3) {
      ПO var4 = ьб.INSTANCE.apply((мп)var3.apply(1L));
      var4 = IЙ.FUZZY.apply((мп)var3.apply(2000L), var4);
      var4 = Ъ西.INSTANCE.apply((мп)var3.apply(1L), var4);
      var4 = IЙ.NORMAL.apply((мп)var3.apply(2001L), var4);
      var4 = Ъ西.INSTANCE.apply((мп)var3.apply(2L), var4);
      var4 = Ъ西.INSTANCE.apply((мп)var3.apply(50L), var4);
      var4 = Ъ西.INSTANCE.apply((мп)var3.apply(70L), var4);
      var4 = чм.INSTANCE.apply((мп)var3.apply(2L), var4);
      ПO var5 = П7.INSTANCE.apply((мп)var3.apply(2L));
      var5 = repeat(2001L, IЙ.NORMAL, var5, 6, var3);
      var4 = и7.INSTANCE.apply((мп)var3.apply(2L), var4);
      var4 = Ъ西.INSTANCE.apply((мп)var3.apply(3L), var4);
      var4 = ей.INSTANCE.apply((мп)var3.apply(2L), var4);
      var4 = ц衣.INSTANCE.apply((мп)var3.apply(2L), var4);
      var4 = 5д.INSTANCE.apply((мп)var3.apply(3L), var4);
      var4 = IЙ.NORMAL.apply((мп)var3.apply(2002L), var4);
      var4 = IЙ.NORMAL.apply((мп)var3.apply(2003L), var4);
      var4 = Ъ西.INSTANCE.apply((мп)var3.apply(4L), var4);
      var4 = 0В.INSTANCE.apply((мп)var3.apply(5L), var4);
      var4 = З0.INSTANCE.apply((мп)var3.apply(4L), var4);
      var4 = repeat(1000L, IЙ.NORMAL, var4, 0, var3);
      ПO var6 = repeat(1000L, IЙ.NORMAL, var4, 0, var3);
      var6 = МФ.INSTANCE.apply((мп)var3.apply(100L), var6);
      ПO var7 = new lВ(var0).apply((мп)var3.apply(200L), var4);
      var7 = Ыф.INSTANCE.apply((мп)var3.apply(1001L), var7);
      var7 = repeat(1000L, IЙ.NORMAL, var7, 2, var3);
      var7 = ы7.INSTANCE.apply((мп)var3.apply(1000L), var7);
      ПO var8 = repeat(1000L, IЙ.NORMAL, var6, 2, var3);
      var7 = Бж.INSTANCE.apply((мп)var3.apply(1000L), var7, var8);
      var6 = repeat(1000L, IЙ.NORMAL, var6, 2, var3);
      var6 = repeat(1000L, IЙ.NORMAL, var6, var2, var3);
      var6 = Ю8.INSTANCE.apply((мп)var3.apply(1L), var6);
      var6 = зП.INSTANCE.apply((мп)var3.apply(1000L), var6);
      var7 = ЫН.INSTANCE.apply((мп)var3.apply(1001L), var7);

      for (int var9 = 0; var9 < var1; var9++) {
         var7 = IЙ.NORMAL.apply((мп)var3.apply((long)(1000 + var9)), var7);
         if (var9 == 0) {
            var7 = Ъ西.INSTANCE.apply((мп)var3.apply(3L), var7);
         }

         if (var9 == 1 || var1 == 1) {
            var7 = 3Ь.INSTANCE.apply((мп)var3.apply(1000L), var7);
         }
      }

      var7 = зП.INSTANCE.apply((мп)var3.apply(1000L), var7);
      var7 = фД.INSTANCE.apply((мп)var3.apply(100L), var7, var6);
      return МЧ.INSTANCE.apply((мп)var3.apply(100L), var7, var5);
   }
}
