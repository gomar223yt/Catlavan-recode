package catlavan.config;

import S5iauy.Xe8;
import catlavan.util.BiConsumerImpl;
import catlavan.util.McContextHolder;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.Deflater;
import java.util.zip.Inflater;
import sg.西ж;

public final class ConfigManager implements McContextHolder {
   String AUTO_CONFIG_NAME;
   static File field_ioFile;
   File configsDir;
   String AUTO_CONFIG_PROFILE;
   JsonParser jsonParser;
   String CONFIG_EXTENSION;
   static String AUTO_CONFIG_PATH = "\\catlavan\\configs\\AutoConfig.catlavan";
   String CONFIGS_DIR_PATH;

   public void loadConfig(String var1, boolean var2) {
      ProfileConfigFile var3 = this.findConfig(var1);
      if (var3 == null) {
         System.out.println(Xe8.Ее<"makeConcatWithConstants">(var1));
      } else {
         JsonElement var4 = readJsonFromFile(var3.getFile());
         if (var4 != null) {
            JsonObject var5 = var4.getAsJsonObject();
            var3.loadConfig(var5, var1, var2);
            if (BiConsumerImpl.й != null && BiConsumerImpl.й != null) {
               BiConsumerImpl.й.saveConfig(AUTO_CONFIG_NAME);
            }
         } else {
            this.saveConfig(var1);
         }
      }
   }

   public void deleteConfig(String var1) {
      if (var1 != null) {
         ProfileConfigFile var2 = this.findConfig(var1);
         if (var2 != null) {
            File var3 = var2.getFile();
            if (var3.exists()) {
               boolean var4 = var3.delete();
               if (!var4) {
                  System.out.println(Xe8.Ед<"makeConcatWithConstants">(var3.getAbsolutePath()));
               }
            }
         }
      }
   }

   private static byte[] decompress(byte[] var0) {
      if (var0.length == 0) {
         return var0;
      } else {
         Inflater var1 = new Inflater();
         var1.setInput(var0);
         ByteArrayOutputStream var2 = new ByteArrayOutputStream(var0.length);
         byte[] var3 = new byte[1024];

         while (!var1.finished()) {
            int var4 = var1.inflate(var3);
            var2.write(var3, 0, var4);
         }

         var2.close();
         var1.end();
         return var2.toByteArray();
      }
   }

   public void init() {
      if (!field_ioFile.exists()) {
         field_ioFile.mkdirs();
      } else if (this.configsDir.exists()) {
         this.loadConfig(AUTO_CONFIG_PROFILE, true);
      } else {
         this.configsDir.createNewFile();
      }
   }

   public void saveConfig(String var1) {
      ProfileConfigFile var2 = this.findConfig(var1);
      if (var2 == null) {
         var2 = new ProfileConfigFile(var1);
      }

      writeJsonAsync(var2.getFile(), var2.toJson());
   }

   private static byte[] compress(byte[] var0) {
      if (var0.length == 0) {
         return var0;
      } else {
         Deflater var1 = new Deflater();
         var1.setLevel(9);
         var1.setInput(var0);
         var1.finish();
         ByteArrayOutputStream var2 = new ByteArrayOutputStream(var0.length);
         byte[] var3 = new byte[1024];

         while (!var1.finished()) {
            int var4 = var1.deflate(var3);
            var2.write(var3, 0, var4);
         }

         var2.close();
         var1.end();
         return var2.toByteArray();
      }
   }

   public static JsonElement readJsonFromFile(File var0) {
      byte[] var1 = Files.readAllBytes(var0.toPath());
      byte[] var2 = decompress(var1);
      String var3 = new String(var2, 0, var2.length, StandardCharsets.UTF_8);
      return jsonParser.parse(var3);
   }

   public List listConfigs() {
      ArrayList var1 = new ArrayList();
      File[] var2 = field_ioFile.listFiles();
      if (var2 != null) {
         for (File var6 : var2) {
            if (var6.isFile()) {
               String var7 = var6.getName().substring(0, var6.getName().lastIndexOf(CONFIG_EXTENSION));
               var1.add(var7);
            }
         }
      }

      return var1;
   }

   public ConfigManager() {
      this.configsDir = new File(西ж.getInstance().gameDir, AUTO_CONFIG_PATH);
   }

   public ProfileConfigFile findConfig(String var1) {
      if (var1 == null) {
         return null;
      } else {
         return new File(field_ioFile, Xe8.ЕК<"makeConcatWithConstants">(var1)).exists() ? new ProfileConfigFile(var1) : null;
      }
   }

   public static void writeJsonAsync(File var0, JsonElement var1) {
      Thread var2 = new Thread(() -> {
         String var2x = new GsonBuilder().setPrettyPrinting().create().toJson(var1);
         byte[] var3 = var2x.getBytes(StandardCharsets.UTF_8);
         byte[] var4 = compress(var3);
         Files.write(var0.toPath(), var4);
      });
      var2.start();
   }

   public static void staticInit() {
      field_ioFile = new File(西ж.getInstance().gameDir, CONFIGS_DIR_PATH);
      jsonParser = new JsonParser();
   }

   static {
      юиц = "Конфиг \u0001 не был найден!";
      юиЗ = "\u0001.catlavan";
      юиь = "Не удалось удалить конфиг \u0001";
   }
}
