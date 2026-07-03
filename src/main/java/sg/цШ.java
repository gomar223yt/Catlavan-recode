package sg;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.io.Files;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mojang.authlib.Agent;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.GameProfileRepository;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import java.util.stream.Stream;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import sg.цШ.西;

public class цШ implements Consumer {
   AtomicLong field_242115_h;
   Map uuidToProfileEntryMap;
   static boolean onlineMode = false;
   Map usernameToProfileEntryMap = Maps.newConcurrentMap();
   Gson gson;
   GameProfileRepository profileRepo;
   File usercacheFile;
   Logger field_242114_a;

   private long func_242123_d() {
      return this.field_242115_h.incrementAndGet();
   }

   private Stream func_242117_a(int var1) {
      return ImmutableList.copyOf(this.uuidToProfileEntryMap.values()).stream().sorted(Comparator.comparing(цШ$ф::func_242128_c).reversed()).limit((long)var1);
   }

   private static DateFormat func_242124_e() {
      return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss Z");
   }

   public static void setOnlineMode(boolean var0) {
      onlineMode = var0;
   }

   public цШ(GameProfileRepository var1, File var2) {
      this.uuidToProfileEntryMap = Maps.newConcurrentMap();
      this.gson = new GsonBuilder().create();
      this.field_242115_h = new AtomicLong();
      this.profileRepo = var1;
      this.usercacheFile = var2;
      Lists.reverse(this.func_242116_a()).forEach(this::func_242118_a);
   }

   public void save() {
      JsonArray var1 = new JsonArray();
      DateFormat var2 = func_242124_e();
      this.func_242117_a(1000).forEach(var2x -> var1.add(func_242119_a(var2x, var2)));
      String var3 = this.gson.toJson(var1);
      BufferedWriter var4 = Files.newWriter(this.usercacheFile, StandardCharsets.UTF_8);
      var4.write(var3);
      if (var4 != null) {
         var4.close();
      }
   }

   private static GameProfile lookupProfile(GameProfileRepository var0, String var1) {
      AtomicReference var2 = new AtomicReference();
      西 var3 = new 西(var2);
      var0.findProfilesByNames(new String[]{var1}, Agent.MINECRAFT, var3);
      GameProfile var4 = (GameProfile)var2.get();
      if (!isOnlineMode() && var4 == null) {
         UUID var5 = М3.getUUID(new GameProfile((UUID)null, var1));
         var4 = new GameProfile(var5, var1);
      }

      return var4;
   }

   public GameProfile getGameProfileForUsername(String var1) {
      String var2 = var1.toLowerCase(Locale.ROOT);
      цШ$ф var3 = (цШ$ф)this.usernameToProfileEntryMap.get(var2);
      boolean var4 = false;
      if (var3 != null && new Date().getTime() >= var3.expirationDate.getTime()) {
         this.uuidToProfileEntryMap.remove(var3.getGameProfile().getId());
         this.usernameToProfileEntryMap.remove(var3.getGameProfile().getName().toLowerCase(Locale.ROOT));
         var4 = true;
         var3 = null;
      }

      GameProfile var5;
      if (var3 != null) {
         var3.func_242126_a(this.func_242123_d());
         var5 = var3.getGameProfile();
      } else {
         var5 = lookupProfile(this.profileRepo, var2);
         if (var5 != null) {
            this.addEntry(var5);
            var4 = false;
         }
      }

      if (var4) {
         this.save();
      }

      return var5;
   }

   public GameProfile getProfileByUUID(UUID var1) {
      цШ$ф var2 = (цШ$ф)this.uuidToProfileEntryMap.get(var1);
      if (var2 == null) {
         return null;
      } else {
         var2.func_242126_a(this.func_242123_d());
         return var2.getGameProfile();
      }
   }

   private void func_242118_a(цШ$ф var1) {
      GameProfile var2 = var1.getGameProfile();
      var1.func_242126_a(this.func_242123_d());
      String var3 = var2.getName();
      if (var3 != null) {
         this.usernameToProfileEntryMap.put(var3.toLowerCase(Locale.ROOT), var1);
      }

      UUID var4 = var2.getId();
      if (var4 != null) {
         this.uuidToProfileEntryMap.put(var4, var1);
      }
   }

   private static boolean isOnlineMode() {
      return onlineMode;
   }

   public List func_242116_a() {
      ArrayList var1 = Lists.newArrayList();
      BufferedReader var2 = Files.newReader(this.usercacheFile, StandardCharsets.UTF_8);
      JsonArray var3 = (JsonArray)this.gson.fromJson(var2, JsonArray.class);
      if (var3 == null) {
         if (var2 != null) {
            var2.close();
         }

         return var1;
      } else {
         DateFormat var4 = func_242124_e();
         var3.forEach(var2x -> {
            цШ$ф var3x = func_242121_a(var2x, var4);
            if (var3x != null) {
               var1.add(var3x);
            }
         });
         if (var2 != null) {
            var2.close();
         }

         return var1;
      }
   }

   private static JsonElement func_242119_a(цШ$ф var0, DateFormat var1) {
      JsonObject var2 = new JsonObject();
      var2.addProperty("name", var0.getGameProfile().getName());
      UUID var3 = var0.getGameProfile().getId();
      var2.addProperty("uuid", var3 == null ? "" : var3.toString());
      var2.addProperty("expiresOn", var1.format(var0.getExpirationDate()));
      return var2;
   }

   public static void Ее() {
      field_242114_a = LogManager.getLogger();
   }

   public void addEntry(GameProfile var1) {
      Calendar var2 = Calendar.getInstance();
      var2.setTime(new Date());
      var2.add(2, 1);
      Date var3 = var2.getTime();
      цШ$ф var4 = new цШ$ф(var1, var3);
      this.func_242118_a(var4);
      this.save();
   }

   private static цШ$ф func_242121_a(JsonElement var0, DateFormat var1) {
      if (var0.isJsonObject()) {
         JsonObject var2 = var0.getAsJsonObject();
         JsonElement var3 = var2.get("name");
         JsonElement var4 = var2.get("uuid");
         JsonElement var5 = var2.get("expiresOn");
         if (var3 != null && var4 != null) {
            String var6 = var4.getAsString();
            String var7 = var3.getAsString();
            Date var8 = null;
            if (var5 != null) {
               var8 = var1.parse(var5.getAsString());
            }

            if (var7 != null && var6 != null && var8 != null) {
               UUID var9 = UUID.fromString(var6);
               return new цШ$ф(new GameProfile(var9, var7), var8);
            } else {
               return null;
            }
         } else {
            return null;
         }
      } else {
         return null;
      }
   }
}
