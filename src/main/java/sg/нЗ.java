package sg;

import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.google.gson.internal.Streams;
import com.google.gson.stream.JsonReader;
import com.mojang.datafixers.DataFixer;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import it.unimi.dsi.fastutil.objects.Object2IntMap.Entry;
import java.io.File;
import java.io.StringReader;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Optional;
import java.util.Set;
import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class нЗ extends ХЗ implements Comparable {
   Set dirty = Sets.newHashSet();
   int lastStatRequest = -300;
   ОЮ server;
   File statsFile;
   Logger LOGGER;
   Object2IntMap statsData;

   public нЗ(ОЮ var1, File var2) {
      this.server = var1;
      this.statsFile = var2;
      if (var2.isFile()) {
         this.parseLocal(var1.getDataFixer(), FileUtils.readFileToString(var2));
      }
   }

   public static void л必() {
      LOGGER = LogManager.getLogger();
   }

   private static до func_199066_b(Оы var0) {
      return var0.getType().getRegistry().getKey(var0.getValue());
   }

   @Override
   public void setValue(М3 var1, Оы var2, int var3) {
      super.setValue(var1, var2, var3);
      this.dirty.add(var2);
   }

   public void markAllDirty() {
      this.dirty.addAll(this.statsData.keySet());
   }

   public void saveStatFile() {
      FileUtils.writeStringToFile(this.statsFile, this.func_199061_b());
   }

   public void parseLocal(DataFixer var1, String var2) {
      JsonReader var3 = new JsonReader(new StringReader(var2));
      var3.setLenient(false);
      JsonElement var4 = Streams.parse(var3);
      if (var4.isJsonNull()) {
         LOGGER.error("Unable to parse Stat data from {}", this.statsFile);
         var3.close();
      } else {
         ЛЛ var5 = func_199065_a(var4.getAsJsonObject());
         if (!var5.contains("DataVersion", 99)) {
            var5.putInt("DataVersion", 1343);
         }

         var5 = ЦР.update(var1, пС.STATS, var5, var5.getInt("DataVersion"));
         if (var5.contains("stats", 10)) {
            ЛЛ var6 = var5.getCompound("stats");

            for (String var8 : var6.keySet()) {
               if (var6.contains(var8, 10)) {
                  诶У.acceptOrElse(
                     2У.STATS.getOptional(new до(var8)),
                     var3x -> {
                        ЛЛ var4x = var6.getCompound(var8);

                        for (String var6x : var4x.keySet()) {
                           if (var4x.contains(var6x, 99)) {
                              诶У.acceptOrElse(
                                 this.func_219728_a(var3x, var6x),
                                 var3xx -> this.statsData.put(var3xx, var4x.getInt(var6x)),
                                 () -> LOGGER.warn("Invalid statistic in {}: Don't know what {} is", this.statsFile, var6x)
                              );
                           } else {
                              LOGGER.warn("Invalid statistic value in {}: Don't know what {} is for key {}", this.statsFile, var4x.get(var6x), var6x);
                           }
                        }
                     },
                     () -> LOGGER.warn("Invalid statistic type in {}: Don't know what {} is", this.statsFile, var8)
                  );
               }
            }
         }

         var3.close();
      }
   }

   private Optional func_219728_a(Пщ var1, String var2) {
      return Optional.ofNullable(до.tryCreate(var2)).flatMap(var1.getRegistry()::getOptional).map(var1::get);
   }

   private Set getDirty() {
      HashSet var1 = Sets.newHashSet(this.dirty);
      this.dirty.clear();
      return var1;
   }

   protected String func_199061_b() {
      HashMap var1 = Maps.newHashMap();
      ObjectIterator var2 = this.statsData.object2IntEntrySet().iterator();

      while (var2.hasNext()) {
         Entry var3 = (Entry)var2.next();
         Оы var4 = (Оы)var3.getKey();
         var1.computeIfAbsent(var4.getType(), var0 -> new JsonObject()).addProperty(func_199066_b(var4).toString(), var3.getIntValue());
      }

      JsonObject var5 = new JsonObject();

      for (java.util.Map.Entry var8 : var1.entrySet()) {
         var5.add(2У.STATS.getKey((Пщ)var8.getKey()).toString(), (JsonElement)var8.getValue());
      }

      JsonObject var7 = new JsonObject();
      var7.add("stats", var5);
      var7.addProperty("DataVersion", Тщ.getVersion().getWorldVersion());
      return var7.toString();
   }

   private static ЛЛ func_199065_a(JsonObject var0) {
      ЛЛ var1 = new ЛЛ();

      for (java.util.Map.Entry var3 : var0.entrySet()) {
         JsonElement var4 = (JsonElement)var3.getValue();
         if (var4.isJsonObject()) {
            var1.put((String)var3.getKey(), func_199065_a(var4.getAsJsonObject()));
         } else if (var4.isJsonPrimitive()) {
            JsonPrimitive var5 = var4.getAsJsonPrimitive();
            if (var5.isNumber()) {
               var1.putInt((String)var3.getKey(), var5.getAsInt());
            }
         }
      }

      return var1;
   }

   public void sendStats(ГЕ var1) {
      int var2 = this.server.getTickCounter();
      Object2IntOpenHashMap var3 = new Object2IntOpenHashMap();
      if (var2 - this.lastStatRequest > 300) {
         this.lastStatRequest = var2;

         for (Оы var5 : this.getDirty()) {
            var3.put(var5, this.getValue(var5));
         }
      }

      var1.connection.sendPacket(new Я_(var3));
   }
}
