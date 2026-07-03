package catlavan.config;

import S5iauy.Xe8;
import catlavan.util.ItemEntry;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import sg.西ж;

public class AutoBuyConfigManager {
   String KEY_STATE;
   String KEY_MAX_PRICE;
   String KEY_SELL_PRICE;
   String KEY_MIN_COUNT;
   Gson GSON;
   String FILE_EXTENSION_FILTER;
   static String BASE_DIR_NAME = "catlavan//auto_buy";
   File baseDir = new File(西ж.getInstance().gameDir, BASE_DIR_NAME);
   String FILE_EXT;
   String KEY_STATE_LOAD;
   String KEY_MAX_PRICE_LOAD;
   String KEY_SELL_PRICE_LOAD;
   String KEY_MIN_COUNT_CHECK;
   String KEY_MIN_COUNT_LOAD;
   String KEY_MIN_COUNT_GET;

   public void method5389(String var1, List var2) {
      JsonObject var3 = new JsonObject();

      for (ItemEntry var5 : var2) {
         JsonObject var6 = new JsonObject();
         var6.addProperty(KEY_STATE, var5.ФИ);
         var6.addProperty(KEY_MAX_PRICE, var5.value);
         var6.addProperty(KEY_SELL_PRICE, var5.3Ф);
         var6.addProperty(KEY_MIN_COUNT, var5.3ы);
         var3.add(var5.name, var6);
      }

      Path var7 = this.method6112(var1);
      Files.createDirectories(var7.getParent());
      Files.writeString(var7, GSON.toJson(var3));
   }

   public static void initGson() {
      GSON = new GsonBuilder().setPrettyPrinting().create();
   }

   public List listProfiles() {
      ArrayList var1 = new ArrayList();
      if (!this.baseDir.exists()) {
         return var1;
      } else {
         File[] var2 = this.baseDir.listFiles((var0, var1x) -> var1x.endsWith(FILE_EXTENSION_FILTER));
         if (var2 != null) {
            for (File var6 : var2) {
               String var7 = var6.getName().replace(FILE_EXT, "");
               var1.add(var7);
            }
         }

         return var1;
      }
   }

   public void loadProfile(String var1, List var2) {
      Path var3 = this.method6112(var1);
      if (Files.exists(var3)) {
         String var4 = Files.readString(var3);
         JsonObject var5 = (JsonObject)GSON.fromJson(var4, JsonObject.class);

         for (ItemEntry var7 : var2) {
            if (var5.has(var7.name)) {
               JsonObject var8 = var5.getAsJsonObject(var7.name);
               var7.ФИ = var8.get(KEY_STATE_LOAD).getAsBoolean();
               var7.value = var8.get(KEY_MAX_PRICE_LOAD).getAsInt();
               var7.3Ф = var8.get(KEY_SELL_PRICE_LOAD).getAsInt();
               if (var8.has(KEY_MIN_COUNT_CHECK) && !var8.get(KEY_MIN_COUNT_LOAD).isJsonNull()) {
                  var7.3ы = var8.get(KEY_MIN_COUNT_GET).getAsInt();
               }
            }
         }
      }
   }

   private Path method6112(String var1) {
      return Path.of(this.baseDir.getAbsolutePath(), Xe8.зф<"makeConcatWithConstants">(var1));
   }

   public void deleteProfile(String var1) {
      Files.deleteIfExists(this.method6112(var1));
   }

   static {
      щЪ = "\u0001.catlavan";
   }
}
