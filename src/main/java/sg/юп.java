package sg;

import catlavan.lib.optifine.Config;
import catlavan.util.Reflector;
import catlavan.util.StringUtil;
import de.maxhenkel.voicechat.net.Packet;
import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Properties;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

public class юп implements Packet {
   private static String[] _/* $VF was: 9*/(File var0, String var1, String[] var2, String[] var3) {
      ArrayList var4 = new ArrayList();
      String var5 = "assets/minecraft/";
      File[] var6 = var0.listFiles();
      if (var6 == null) {
         return new String[0];
      } else {
         for (int var7 = 0; var7 < var6.length; var7++) {
            File var8 = var6[var7];
            if (var8.isFile()) {
               String var13 = var1 + var8.getName();
               if (var13.startsWith(var5)) {
                  var13 = var13.substring(var5.length());
                  if (StringUtil.startsWithAny(var13, var2) && StringUtil.endsWithAny(var13, var3)) {
                     if (!А(var13)) {
                        Config.warn("Skipping non-lowercase path: " + var13);
                     } else {
                        var4.add(var13);
                     }
                  }
               }
            } else if (var8.isDirectory()) {
               String var9 = var1 + var8.getName() + "/";
               String[] var10 = 9(var8, var9, var2, var3);

               for (int var11 = 0; var11 < var10.length; var11++) {
                  String var12 = var10[var11];
                  var4.add(var12);
               }
            }
         }

         return var4.toArray(new String[var4.size()]);
      }
   }

   public static Properties _/* $VF was: 9*/(String var0, String var1) {
      до var2 = new до(var0);
      InputStream var3 = Config.openResourceStream(var2);
      if (var3 == null) {
         return null;
      } else {
         诶ы var4 = new 诶ы();
         var4.load(var3);
         var3.close();
         Config.log(var1 + ": Loading " + var0);
         return var4;
      }
   }

   public static Properties _/* $VF was: 9*/(InputStream var0, String var1) {
      if (var0 == null) {
         return null;
      } else {
         诶ы var2 = new 诶ы();
         var2.load(var0);
         var0.close();
         return var2;
      }
   }

   public static String[] _/* $VF was: 9*/(String var0, String var1) {
      return 9(new String[]{var0}, new String[]{var1});
   }

   public static String[] _/* $VF was: 9*/(Ж诶 var0, String[] var1, String[] var2, String[] var3) {
      if (var0 instanceof е9) {
         return 9(var0, var3);
      } else {
         if (var0 instanceof Ыю) {
            Ж诶 var4 = (Ж诶)Reflector.getField(var0, Reflector.field_Lsg24);
            if (var4 == null) {
               Config.warn("LegacyResourcePackWrapper base resource pack not found: " + var0);
               return new String[0];
            }

            var0 = var4;
         }

         if (var0 instanceof чи) {
            Ж诶 var6 = (Ж诶)Reflector.getField(var0, Reflector.languageManagerLanguagesField);
            if (var6 == null) {
               Config.warn("LegacyResourcePackWrapperV4 base resource pack not found: " + var0);
               return new String[0];
            }

            var0 = var6;
         }

         if (!(var0 instanceof чй)) {
            Config.warn("Unknown resource pack type: " + var0);
            return new String[0];
         } else {
            чй var7 = (чй)var0;
            File var5 = var7.file;
            if (var5 == null) {
               return new String[0];
            } else if (var5.isDirectory()) {
               return 9(var5, "", var1, var2);
            } else if (var5.isFile()) {
               return 9(var5, var1, var2);
            } else {
               Config.warn("Unknown resource pack file: " + var5);
               return new String[0];
            }
         }
      }
   }

   private static String[] _/* $VF was: 9*/(File var0, String[] var1, String[] var2) {
      ArrayList var3 = new ArrayList();
      String var4 = "assets/minecraft/";
      ZipFile var5 = new ZipFile(var0);
      Enumeration var6 = var5.entries();

      while (var6.hasMoreElements()) {
         ZipEntry var7 = (ZipEntry)var6.nextElement();
         String var8 = var7.getName();
         if (var8.startsWith(var4)) {
            var8 = var8.substring(var4.length());
            if (StringUtil.startsWithAny(var8, var1) && StringUtil.endsWithAny(var8, var2)) {
               if (!А(var8)) {
                  Config.warn("Skipping non-lowercase path: " + var8);
               } else {
                  var3.add(var8);
               }
            }
         }
      }

      var5.close();
      return var3.toArray(new String[var3.size()]);
   }

   public static String[] _/* $VF was: 9*/(Ж诶 var0, String[] var1, String[] var2) {
      return 9(var0, var1, var2, (String[])null);
   }

   private static boolean А(String var0) {
      return var0.equals(var0.toLowerCase(Locale.ROOT));
   }

   public static String[] _/* $VF was: 9*/(String[] var0, String[] var1) {
      LinkedHashSet var2 = new LinkedHashSet();
      Ж诶[] var3 = Config.getEnabledResourcePacks();

      for (int var4 = 0; var4 < var3.length; var4++) {
         Ж诶 var5 = var3[var4];
         String[] var6 = 9(var5, var0, var1, (String[])null);
         var2.addAll(Arrays.asList(var6));
      }

      return var2.toArray(new String[var2.size()]);
   }

   private static String[] _/* $VF was: 9*/(Ж诶 var0, String[] var1) {
      if (var1 == null) {
         return new String[0];
      } else {
         ArrayList var2 = new ArrayList();

         for (int var3 = 0; var3 < var1.length; var3++) {
            String var4 = var1[var3];
            if (!А(var4)) {
               Config.warn("Skipping non-lowercase path: " + var4);
            } else {
               до var5 = new до(var4);
               if (var0.resourceExists(ЩС.CLIENT_RESOURCES, var5)) {
                  var2.add(var4);
               }
            }
         }

         return var2.toArray(new String[var2.size()]);
      }
   }

   public static String[] _/* $VF was: 9*/(Ж诶 var0, String var1, String var2, String[] var3) {
      return 9(var0, new String[]{var1}, new String[]{var2}, var3);
   }
}
