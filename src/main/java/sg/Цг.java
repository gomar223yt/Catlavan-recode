package sg;

import com.google.common.collect.Maps;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import it.unimi.dsi.fastutil.objects.Object2BooleanMap;
import it.unimi.dsi.fastutil.objects.Object2BooleanOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.Predicate;

public class Цг implements Predicate, щй, _Ъ {
   static Цг ANY;
   еу level;
   ТШ gamemode;
   Map stats;
   Object2BooleanMap recipes;
   Map advancements;

   private static до getRegistryKeyForStat(Оы var0) {
      return var0.getType().getRegistry().getKey(var0.getValue());
   }

   public static void OС() {
      ANY = new Ып().create();
   }

   public static Цг deserialize(JsonElement var0) {
      if (var0 != null && !var0.isJsonNull()) {
         JsonObject var1 = 必Ь.getJsonObject(var0, "player");
         еу var2 = еу.fromJson(var1.get("level"));
         String var3 = 必Ь.getString(var1, "gamemode", "");
         ТШ var4 = ТШ.parseGameTypeWithDefault(var3, ТШ.NOT_SET);
         HashMap var5 = Maps.newHashMap();
         JsonArray var6 = 必Ь.getJsonArray(var1, "stats", (JsonArray)null);
         if (var6 != null) {
            for (JsonElement var8 : var6) {
               JsonObject var9 = 必Ь.getJsonObject(var8, "stats entry");
               до var10 = new до(必Ь.getString(var9, "type"));
               Пщ var11 = (Пщ)2У.STATS.getOrDefault(var10);
               if (var11 == null) {
                  throw new JsonParseException("Invalid stat type: " + var10);
               }

               до var12 = new до(必Ь.getString(var9, "stat"));
               Оы var13 = getStat(var11, var12);
               еу var14 = еу.fromJson(var9.get("value"));
               var5.put(var13, var14);
            }
         }

         Object2BooleanOpenHashMap var15 = new Object2BooleanOpenHashMap();
         JsonObject var16 = 必Ь.getJsonObject(var1, "recipes", new JsonObject());

         for (Entry var19 : var16.entrySet()) {
            до var21 = new до((String)var19.getKey());
            boolean var23 = 必Ь.getBoolean((JsonElement)var19.getValue(), "recipe present");
            var15.put(var21, var23);
         }

         HashMap var18 = Maps.newHashMap();
         JsonObject var20 = 必Ь.getJsonObject(var1, "advancements", new JsonObject());

         for (Entry var24 : var20.entrySet()) {
            до var25 = new до((String)var24.getKey());
            мя var26 = deserializeAdvancementPredicate((JsonElement)var24.getValue());
            var18.put(var25, var26);
         }

         return new Цг(var2, var4, var5, var15, var18);
      } else {
         return ANY;
      }
   }

   public JsonElement serialize() {
      if (this == ANY) {
         return JsonNull.INSTANCE;
      } else {
         JsonObject var1 = new JsonObject();
         var1.add("level", this.level.serialize());
         if (this.gamemode != ТШ.NOT_SET) {
            var1.addProperty("gamemode", this.gamemode.getName());
         }

         if (!this.stats.isEmpty()) {
            JsonArray var2 = new JsonArray();
            this.stats.forEach((var1x, var2x) -> {
               JsonObject var3x = new JsonObject();
               var3x.addProperty("type", 2У.STATS.getKey(var1x.getType()).toString());
               var3x.addProperty("stat", getRegistryKeyForStat(var1x).toString());
               var3x.add("value", var2x.serialize());
               var2.add(var3x);
            });
            var1.add("stats", var2);
         }

         if (!this.recipes.isEmpty()) {
            JsonObject var3 = new JsonObject();
            this.recipes.forEach((var1x, var2x) -> var3.addProperty(var1x.toString(), var2x));
            var1.add("recipes", var3);
         }

         if (!this.advancements.isEmpty()) {
            JsonObject var4 = new JsonObject();
            this.advancements.forEach((var1x, var2x) -> var4.add(var1x.toString(), var2x.serialize()));
            var1.add("advancements", var4);
         }

         return var1;
      }
   }

   private Цг(еу var1, ТШ var2, Map var3, Object2BooleanMap var4, Map var5) {
      this.level = var1;
      this.gamemode = var2;
      this.stats = var3;
      this.recipes = var4;
      this.advancements = var5;
   }

   private static мя deserializeAdvancementPredicate(JsonElement var0) {
      if (var0.isJsonPrimitive()) {
         boolean var3 = var0.getAsBoolean();
         return new 67(var3);
      } else {
         Object2BooleanOpenHashMap var1 = new Object2BooleanOpenHashMap();
         JsonObject var2 = 必Ь.getJsonObject(var0, "criterion data");
         var2.entrySet().forEach(var1x -> {
            boolean var2x = 必Ь.getBoolean((JsonElement)var1x.getValue(), "criterion test");
            var1.put((String)var1x.getKey(), var2x);
         });
         return new Жб(var1);
      }
   }

   public boolean test(ЪЮ var1) {
      if (this == ANY) {
         return true;
      } else if (!(var1 instanceof ГЕ)) {
         return false;
      } else {
         ГЕ var2 = (ГЕ)var1;
         if (!this.level.test(var2.experienceLevel)) {
            return false;
         } else if (this.gamemode != ТШ.NOT_SET && this.gamemode != var2.interactionManager.getGameType()) {
            return false;
         } else {
            нЗ var3 = var2.getStats();

            for (Entry var5 : this.stats.entrySet()) {
               int var6 = var3.getValue((Оы)var5.getKey());
               if (!((еу)var5.getValue()).test(var6)) {
                  return false;
               }
            }

            зы var10 = var2.getRecipeBook();
            ObjectIterator var11 = this.recipes.object2BooleanEntrySet().iterator();

            while (var11.hasNext()) {
               it.unimi.dsi.fastutil.objects.Object2BooleanMap.Entry var13 = (it.unimi.dsi.fastutil.objects.Object2BooleanMap.Entry)var11.next();
               if (var10.isUnlocked((до)var13.getKey()) != var13.getBooleanValue()) {
                  return false;
               }
            }

            if (!this.advancements.isEmpty()) {
               йл var12 = var2.getAdvancements();
               3В var14 = var2.getServer().getAdvancementManager();

               for (Entry var8 : this.advancements.entrySet()) {
                  6а var9 = var14.getAdvancement((до)var8.getKey());
                  if (var9 == null || !((мя)var8.getValue()).test(var12.getProgress(var9))) {
                     return false;
                  }
               }
            }

            return true;
         }
      }
   }

   private static Оы getStat(Пщ var0, до var1) {
      2У var2 = var0.getRegistry();
      Object var3 = var2.getOrDefault(var1);
      if (var3 == null) {
         throw new JsonParseException("Unknown object " + var1 + " for stat type " + 2У.STATS.getKey(var0));
      } else {
         return var0.get(var3);
      }
   }
}
