package sg;

import com.google.common.base.Charsets;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.google.common.io.Files;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import com.google.gson.internal.Streams;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.mojang.datafixers.DataFixer;
import com.mojang.serialization.Dynamic;
import com.mojang.serialization.JsonOps;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.io.StringReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class йл implements Comparable {
   Map progress = Maps.newLinkedHashMap();
   Set progressChanged;
   ГЕ player;
   l3 playerList;
   boolean isFirstPacket;
   Set visibilityChanged;
   Set visible = Sets.newLinkedHashSet();
   6а lastSelectedTab;
   DataFixer dataFixer;
   File progressFile;
   static Gson GSON;
   TypeToken MAP_TOKEN;
   Logger LOGGER;

   public void dispose() {
      for (Щм var2 : Сl.getAll()) {
         var2.removeAllListeners(this);
      }
   }

   private boolean shouldBeVisible(6а var1) {
      for (int var2 = 0; var1 != null && var2 <= 2; var2++) {
         if (var2 == 0 && this.hasCompletedChildrenOrSelf(var1)) {
            return true;
         }

         if (var1.getDisplay() == null) {
            return false;
         }

         к5 var3 = this.getProgress(var1);
         if (var3.isDone()) {
            return true;
         }

         if (var1.getDisplay().isHidden()) {
            return false;
         }

         var1 = var1.getParent();
      }

      return false;
   }

   private boolean hasCompletedChildrenOrSelf(6а var1) {
      к5 var2 = this.getProgress(var1);
      if (var2.isDone()) {
         return true;
      } else {
         for (6а var4 : var1.getChildren()) {
            if (this.hasCompletedChildrenOrSelf(var4)) {
               return true;
            }
         }

         return false;
      }
   }

   public к5 getProgress(6а var1) {
      к5 var2 = (к5)this.progress.get(var1);
      if (var2 == null) {
         var2 = new к5();
         this.startProgress(var1, var2);
      }

      return var2;
   }

   public boolean grantCriterion(6а var1, String var2) {
      boolean var3 = false;
      к5 var4 = this.getProgress(var1);
      boolean var5 = var4.isDone();
      if (var4.grantCriterion(var2)) {
         this.unregisterListeners(var1);
         this.progressChanged.add(var1);
         var3 = true;
         if (!var5 && var4.isDone()) {
            var1.getRewards().apply(this.player);
            if (var1.getDisplay() != null && var1.getDisplay().shouldAnnounceToChat() && this.player.world.getGameRules().getBoolean(вЯ.ANNOUNCE_ADVANCEMENTS)) {
               this.playerList
                  .func_232641_a_(
                     new йа("chat.type.advancement." + var1.getDisplay().getFrame().getName(), this.player.getDisplayName(), var1.getDisplayText()),
                     ОО.SYSTEM,
                     诶У.DUMMY_UUID
                  );
            }
         }
      }

      if (var4.isDone()) {
         this.ensureVisibility(var1);
      }

      return var3;
   }

   private void unregisterListeners(6а var1) {
      к5 var2 = this.getProgress(var1);

      for (Entry var4 : var1.getCriteria().entrySet()) {
         вЭ var5 = var2.getCriterionProgress((String)var4.getKey());
         if (var5 != null && (var5.isObtained() || var2.isDone())) {
            lЫ var6 = ((юЖ)var4.getValue()).getCriterionInstance();
            if (var6 != null) {
               Щм var7 = Сl.get(var6.getId());
               if (var7 != null) {
                  var7.removeListener(this, new тХ(var6, var1, (String)var4.getKey()));
               }
            }
         }
      }
   }

   private void startProgress(6а var1, к5 var2) {
      var2.update(var1.getCriteria(), var1.getRequirements());
      this.progress.put(var1, var2);
   }

   private void ensureAllVisible() {
      ArrayList var1 = Lists.newArrayList();

      for (Entry var3 : this.progress.entrySet()) {
         if (((к5)var3.getValue()).isDone()) {
            var1.add((6а)var3.getKey());
            this.progressChanged.add((6а)var3.getKey());
         }
      }

      for (6а var5 : var1) {
         this.ensureVisibility(var5);
      }
   }

   public void flushDirty(ГЕ var1) {
      if (this.isFirstPacket || !this.visibilityChanged.isEmpty() || !this.progressChanged.isEmpty()) {
         HashMap var2 = Maps.newHashMap();
         LinkedHashSet var3 = Sets.newLinkedHashSet();
         LinkedHashSet var4 = Sets.newLinkedHashSet();

         for (6а var6 : this.progressChanged) {
            if (this.visible.contains(var6)) {
               var2.put(var6.getId(), (к5)this.progress.get(var6));
            }
         }

         for (6а var8 : this.visibilityChanged) {
            if (this.visible.contains(var8)) {
               var3.add(var8);
            } else {
               var4.add(var8.getId());
            }
         }

         if (this.isFirstPacket || !var2.isEmpty() || !var3.isEmpty() || !var4.isEmpty()) {
            var1.connection.sendPacket(new 8х(this.isFirstPacket, var3, var4, var2));
            this.visibilityChanged.clear();
            this.progressChanged.clear();
         }
      }

      this.isFirstPacket = false;
   }

   public void reset(3В var1) {
      this.dispose();
      this.progress.clear();
      this.visible.clear();
      this.visibilityChanged.clear();
      this.progressChanged.clear();
      this.isFirstPacket = true;
      this.lastSelectedTab = null;
      this.deserialize(var1);
   }

   private void unlockDefaultAdvancements(3В var1) {
      for (6а var3 : var1.getAllAdvancements()) {
         if (var3.getCriteria().isEmpty()) {
            this.grantCriterion(var3, "");
            var3.getRewards().apply(this.player);
         }
      }
   }

   public void setSelectedTab(6а var1) {
      6а var2 = this.lastSelectedTab;
      if (var1 != null && var1.getParent() == null && var1.getDisplay() != null) {
         this.lastSelectedTab = var1;
      } else {
         this.lastSelectedTab = null;
      }

      if (var2 != this.lastSelectedTab) {
         this.player.connection.sendPacket(new lэ(this.lastSelectedTab == null ? null : this.lastSelectedTab.getId()));
      }
   }

   public йл(DataFixer var1, l3 var2, 3В var3, File var4, ГЕ var5) {
      this.visibilityChanged = Sets.newLinkedHashSet();
      this.progressChanged = Sets.newLinkedHashSet();
      this.isFirstPacket = true;
      this.dataFixer = var1;
      this.playerList = var2;
      this.progressFile = var4;
      this.player = var5;
      this.deserialize(var3);
   }

   private void registerAchievementListeners(3В var1) {
      for (6а var3 : var1.getAllAdvancements()) {
         this.registerListeners(var3);
      }
   }

   public boolean revokeCriterion(6а var1, String var2) {
      boolean var3 = false;
      к5 var4 = this.getProgress(var1);
      if (var4.revokeCriterion(var2)) {
         this.registerListeners(var1);
         this.progressChanged.add(var1);
         var3 = true;
      }

      if (!var4.hasProgress()) {
         this.ensureVisibility(var1);
      }

      return var3;
   }

   private void deserialize(3В var1) {
      if (this.progressFile.isFile()) {
         JsonReader var2 = new JsonReader(new StringReader(Files.toString(this.progressFile, StandardCharsets.UTF_8)));
         var2.setLenient(false);
         Dynamic var3 = new Dynamic(JsonOps.INSTANCE, Streams.parse(var2));
         if (!var3.get("DataVersion").asNumber().result().isPresent()) {
            var3 = var3.set("DataVersion", var3.createInt(1343));
         }

         var3 = this.dataFixer.update(пС.ADVANCEMENTS.getTypeReference(), var3, var3.get("DataVersion").asInt(0), Тщ.getVersion().getWorldVersion());
         var3 = var3.remove("DataVersion");
         Map var4 = (Map)GSON.getAdapter(MAP_TOKEN).fromJsonTree((JsonElement)var3.getValue());
         if (var4 == null) {
            throw new JsonParseException("Found null for advancements");
         }

         Stream var5 = var4.entrySet().stream().sorted(Comparator.comparing(Entry::getValue));

         for (Entry var7 : (List)var5.collect(Collectors.toList())) {
            6а var8 = var1.getAdvancement((до)var7.getKey());
            if (var8 == null) {
               LOGGER.warn("Ignored advancement '{}' in progress file {} - it doesn't exist anymore?", var7.getKey(), this.progressFile);
            } else {
               this.startProgress(var8, (к5)var7.getValue());
            }
         }

         var2.close();
      }

      this.unlockDefaultAdvancements(var1);
      this.ensureAllVisible();
      this.registerAchievementListeners(var1);
   }

   private void registerListeners(6а var1) {
      к5 var2 = this.getProgress(var1);
      if (!var2.isDone()) {
         for (Entry var4 : var1.getCriteria().entrySet()) {
            вЭ var5 = var2.getCriterionProgress((String)var4.getKey());
            if (var5 != null && !var5.isObtained()) {
               lЫ var6 = ((юЖ)var4.getValue()).getCriterionInstance();
               if (var6 != null) {
                  Щм var7 = Сl.get(var6.getId());
                  if (var7 != null) {
                     var7.addListener(this, new тХ(var6, var1, (String)var4.getKey()));
                  }
               }
            }
         }
      }
   }

   public static void Гд() {
      LOGGER = LogManager.getLogger();
      GSON = new GsonBuilder().registerTypeAdapter(к5.class, new к5$西()).registerTypeAdapter(до.class, new до$西()).setPrettyPrinting().create();
      MAP_TOKEN = new йл$西();
   }

   public void save() {
      HashMap var1 = Maps.newHashMap();

      for (Entry var3 : this.progress.entrySet()) {
         к5 var4 = (к5)var3.getValue();
         if (var4.hasProgress()) {
            var1.put(((6а)var3.getKey()).getId(), var4);
         }
      }

      if (this.progressFile.getParentFile() != null) {
         this.progressFile.getParentFile().mkdirs();
      }

      JsonElement var7 = GSON.toJsonTree(var1);
      var7.getAsJsonObject().addProperty("DataVersion", Тщ.getVersion().getWorldVersion());
      FileOutputStream var8 = new FileOutputStream(this.progressFile);
      OutputStreamWriter var9 = new OutputStreamWriter(var8, Charsets.UTF_8.newEncoder());
      GSON.toJson(var7, var9);
      var9.close();
      var8.close();
   }

   private void ensureVisibility(6а var1) {
      boolean var2 = this.shouldBeVisible(var1);
      boolean var3 = this.visible.contains(var1);
      if (var2 && !var3) {
         this.visible.add(var1);
         this.visibilityChanged.add(var1);
         if (this.progress.containsKey(var1)) {
            this.progressChanged.add(var1);
         }
      } else if (!var2 && var3) {
         this.visible.remove(var1);
         this.visibilityChanged.add(var1);
      }

      if (var2 != var3 && var1.getParent() != null) {
         this.ensureVisibility(var1.getParent());
      }

      for (6а var5 : var1.getChildren()) {
         this.ensureVisibility(var5);
      }
   }

   public void setPlayer(ГЕ var1) {
      this.player = var1;
   }
}
