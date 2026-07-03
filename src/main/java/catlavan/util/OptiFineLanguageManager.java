package catlavan.util;

import catlavan.lib.optifine.Config;
import catlavan.lib.voicechat.VoicechatLoggerExtension;
import com.google.common.base.Splitter;
import com.google.common.collect.Iterables;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.regex.Pattern;
import org.apache.commons.io.Charsets;
import org.apache.commons.io.IOUtils;
import sg.Ж诶;
import sg.Йу;
import sg.Х6;
import sg.ЩС;
import sg.Ьо;
import sg.до;
import sg.йа;

public class OptiFineLanguageManager implements VoicechatLoggerExtension {
   static Splitter KEY_VALUE_SPLITTER;
   static Pattern FORMAT_PATTERN;

   public static String translate(String var0) {
      return Х6.format(var0);
   }

   public static String getFastGraphicsName() {
      return Х6.format("options.graphics.fast");
   }

   private static void loadFromResourcePack(Ж诶 var0, String[] var1, Map var2) {
      for (int var3 = 0; var3 < var1.length; var3++) {
         String var4 = var1[var3];
         до var5 = new до(var4);
         if (var0.resourceExists(ЩС.CLIENT_RESOURCES, var5)) {
            InputStream var6 = var0.getResourceStream(ЩС.CLIENT_RESOURCES, var5);
            if (var6 != null) {
               loadFromInputStream(var6, var2);
            }
         }
      }
   }

   public static void loadFromResourceManager(Йу var0, String var1, Map var2) {
      String var3 = "optifine/lang/" + var1 + ".lang";
      до var4 = new до(var3);
      Ьо var5 = var0.getResource(var4);
      InputStream var6 = var5.getInputStream();
      loadFromInputStream(var6, var2);
   }

   public static void reloadLanguages() {
      HashMap var0 = new HashMap();
      ArrayList var1 = new ArrayList();
      String var2 = "optifine/lang/";
      String var3 = "en_us";
      String var4 = ".lang";
      var1.add(var2 + var3 + var4);
      if (!Config.getGameSettings().language.equals(var3)) {
         var1.add(var2 + Config.getGameSettings().language + var4);
      }

      String[] var5 = var1.toArray(new String[var1.size()]);
      loadFromResourcePack(Config.getVanillaPack(), var5, var0);
      Ж诶[] var6 = Config.getEnabledResourcePacks();

      for (int var7 = 0; var7 < var6.length; var7++) {
         Ж诶 var8 = var6[var7];
         loadFromResourcePack(var8, var5, var0);
      }
   }

   public static йа createTranslationTextComponent(String var0) {
      return new йа(var0);
   }

   public static String getOffName() {
      return Х6.format("options.off");
   }

   public static String getFancyGraphicsName() {
      return Х6.format("options.graphics.fancy");
   }

   public static String method4002() {
      return Х6.format("options.on");
   }

   public static void loadFromInputStream(InputStream var0, Map var1) {
      Iterator var2 = IOUtils.readLines(var0, Charsets.UTF_8).iterator();
      var0.close();

      while (var2.hasNext()) {
         String var3 = (String)var2.next();
         if (!var3.isEmpty() && var3.charAt(0) != '#') {
            String[] var4 = (String[])Iterables.toArray(KEY_VALUE_SPLITTER.split(var3), String.class);
            if (var4 != null && var4.length == 2) {
               String var5 = var4[0];
               String var6 = FORMAT_PATTERN.matcher(var4[1]).replaceAll("%$1s");
               var1.put(var5, var6);
            }
         }
      }
   }

   public static void initSplitterAndPattern() {
      KEY_VALUE_SPLITTER = Splitter.on('=').limit(2);
      FORMAT_PATTERN = Pattern.compile("%(\\d+\\$)?[\\d\\.]*[df]");
   }

   public static String translateOrDefault(String var0, String var1) {
      String var2 = Х6.format(var0);
      return var2 != null && !var2.equals(var0) ? var2 : var1;
   }

   public static String getDefaultGeneratorName() {
      return Х6.format("generator.default");
   }
}
