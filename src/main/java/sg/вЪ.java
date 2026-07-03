package sg;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.io.Files;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public abstract class вЪ implements AutoCloseable {
   File saveFile;
   Logger LOGGER;
   Gson field_232645_b_;
   Map values = Maps.newHashMap();

   public File getSaveFile() {
      return this.saveFile;
   }

   public static void Ф2() {
      LOGGER = LogManager.getLogger();
      field_232645_b_ = new GsonBuilder().setPrettyPrinting().create();
   }

   public void removeEntry(Object var1) {
      this.values.remove(this.getObjectKey(var1));
      this.writeChanges();
   }

   public void removeEntry(4Э var1) {
      this.removeEntry(var1.getValue());
   }

   public String[] getKeys() {
      return this.values.keySet().toArray(new String[this.values.size()]);
   }

   public void writeChanges() {
      JsonArray var1 = new JsonArray();
      this.values.values().stream().map(var0 -> (JsonObject)诶У.make(new JsonObject(), var0::onSerialization)).forEach(var1::add);
      BufferedWriter var2 = Files.newWriter(this.saveFile, StandardCharsets.UTF_8);
      field_232645_b_.toJson(var1, var2);
      if (var2 != null) {
         var2.close();
      }
   }

   public void readSavedFile() {
      if (this.saveFile.exists()) {
         BufferedReader var1 = Files.newReader(this.saveFile, StandardCharsets.UTF_8);
         JsonArray var2 = (JsonArray)field_232645_b_.fromJson(var1, JsonArray.class);
         this.values.clear();

         for (JsonElement var4 : var2) {
            JsonObject var5 = 必Ь.getJsonObject(var4, "entry");
            4Э var6 = this.createEntry(var5);
            if (var6.getValue() != null) {
               this.values.put(this.getObjectKey(var6.getValue()), var6);
            }
         }

         if (var1 != null) {
            var1.close();
         }
      }
   }

   public вЪ(File var1) {
      this.saveFile = var1;
   }

   public boolean isEmpty() {
      return this.values.size() < 1;
   }

   protected abstract 4Э createEntry(JsonObject var1);

   public void addEntry(4Э var1) {
      this.values.put(this.getObjectKey(var1.getValue()), var1);
      this.writeChanges();
   }

   public Collection getEntries() {
      return this.values.values();
   }

   public 4Э getEntry(Object var1) {
      this.removeExpired();
      return (4Э)this.values.get(this.getObjectKey(var1));
   }

   protected boolean hasEntry(Object var1) {
      return this.values.containsKey(this.getObjectKey(var1));
   }

   private void removeExpired() {
      ArrayList var1 = Lists.newArrayList();

      for (4Э var3 : this.values.values()) {
         if (var3.hasBanExpired()) {
            var1.add(var3.getValue());
         }
      }

      for (Object var5 : var1) {
         this.values.remove(this.getObjectKey(var5));
      }
   }

   protected String getObjectKey(Object var1) {
      return var1.toString();
   }
}
