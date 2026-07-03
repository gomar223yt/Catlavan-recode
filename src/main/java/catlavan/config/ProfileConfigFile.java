package catlavan.config;

import S5iauy.Xe8;
import catlavan.util.BiConsumerImpl;
import catlavan.util.ChatMessageUtil;
import catlavan.util.ColorTheme;
import com.google.gson.JsonObject;
import java.io.File;
import java.util.Arrays;
import java.util.function.Consumer;
import java.util.stream.Collectors;
import sg.ж诶;

public final class ProfileConfigFile implements Consumer {
   File file;
   String featuresKey;
   String featuresKeyAlt;
   String stylesKey;
   String stylesKeyAlt;
   String colorKey;
   String selectedKey;
   String separator;
   String loadedMessage;
   static String FEATURES_SECTION = "Features";
   static String COLOR_FIELD = ",";
   static String SELECTED_FIELD = "color";
   static String STYLES_SECTION = "selected";
   static String TIME_CHECK_KEY = "styles";
   static String TIME_FIELD = "time";
   static String OTHERS_SECTION = "time";
   static String FILE_SUFFIX = "Others";

   public File getFile() {
      return this.file;
   }

   public void loadConfig(JsonObject var1, String var2, boolean var3) {
      if (var1.has(featuresKey)) {
         JsonObject var4 = var1.getAsJsonObject(featuresKeyAlt);
         BiConsumerImpl.й.getModules().forEach(var2x -> {
            if (!var3 && var2x.isEnabled()) {
               var2x.setEnabled(false);
            }

            var2x.fromJson(var4.getAsJsonObject(var2x.name), var3);
         });
      }

      if (var1.has(stylesKey)) {
         JsonObject var11 = var1.getAsJsonObject(stylesKeyAlt);

         for (ColorTheme var6 : BiConsumerImpl.й.presets) {
            if (var11.has(var6.name)) {
               JsonObject var7 = var11.getAsJsonObject(var6.name);
               String var8 = var7.get(colorKey).getAsString();
               boolean var9 = var7.get(selectedKey).getAsBoolean();
               if (var9) {
                  BiConsumerImpl.й.setSelectedPreset(var6);
               }

               String[] var10 = var8.split(separator);
               var6.colors = Arrays.stream(var10).mapToInt(Integer::parseInt).toArray();
               System.out.println(loadedMessage);
            }
         }
      }

      ChatMessageUtil.sendPrefixedMessage(ж诶.RED + var2 + ж诶.RESET);
   }

   public ProfileConfigFile(String var1) {
      this.file = new File(ConfigManager.field_ioFile, Xe8.зН<"makeConcatWithConstants">(var1));
      if (!this.file.exists()) {
         this.file.createNewFile();
      }
   }

   public JsonObject toJson() {
      JsonObject var1 = new JsonObject();
      JsonObject var2 = new JsonObject();
      BiConsumerImpl.й.getModules().forEach(var1x -> var2.add(var1x.name, var1x.toJson()));
      var1.add(FEATURES_SECTION, var2);
      JsonObject var3 = new JsonObject();

      for (ColorTheme var5 : BiConsumerImpl.й.presets) {
         String var6 = Arrays.stream(var5.colors).mapToObj(String::valueOf).collect(Collectors.joining(COLOR_FIELD));
         JsonObject var7 = new JsonObject();
         var7.addProperty(SELECTED_FIELD, var6);
         var7.addProperty(STYLES_SECTION, BiConsumerImpl.й.getSelectedPreset() == var5);
         var3.add(var5.name, var7);
      }

      var1.add(TIME_CHECK_KEY, var3);
      JsonObject var8 = new JsonObject();
      if (!var8.has(TIME_FIELD)) {
         var8.addProperty(OTHERS_SECTION, System.currentTimeMillis());
      }

      var1.add(FILE_SUFFIX, var8);
      return var1;
   }

   static {
      РЙ = "\u0001.catlavan";
      Рь = "Конфигурация \u0001\u0001\u0001 успешно была загружена";
   }
}
