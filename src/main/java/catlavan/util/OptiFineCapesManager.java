package catlavan.util;

import catlavan.lib.optifine.Config;
import catlavan.lib.optifine.TextureUtils;
import catlavan.social.CapeApplyRunnable;
import java.io.File;
import java.util.regex.Pattern;
import sg.Oй;
import sg.Иц;
import sg.Йл;
import sg.Н3;
import sg.Т3;
import sg.до;
import sg.сч;
import sg.цЩ;
import sg.西ж;

public class OptiFineCapesManager implements сч {
   static Pattern VALID_NAME_PATTERN;

   public static boolean isWiderThanTaller(Н3 var0, Н3 var1) {
      return var0.getWidth() > var1.getHeight();
   }

   public static void removeCape(Иц var0) {
      String var1 = var0.getNameClear();
      до var2 = new до("capeof/" + var1);
      цЩ var3 = Config.getTextureManager();
      Т3 var4 = var3.getTexture(var2);
      if (var4 instanceof Йл) {
         Йл var5 = (Йл)var4;
         var5.deleteGlTexture();
         var3.deleteTexture(var2);
      }

      var0.setLocationOfCape((до)null);
      var0.setElytraOfCape(false);
      loadCape(var0);
   }

   public static void loadCape(Иц var0) {
      String var1 = var0.getNameClear();
      if (var1 != null && !var1.isEmpty() && !var1.contains("\u0000") && VALID_NAME_PATTERN.matcher(var1).matches()) {
         String var2 = "http://s.optifine.net/capes/" + var1 + ".png";
         до var3 = new до("capeof/" + var1);
         цЩ var4 = 西ж.getInstance().getTextureManager();
         Т3 var5 = var4.getTexture(var3);
         if (var5 != null && var5 instanceof Oй) {
            Oй var6 = (Oй)var5;
            if (var6.imageFound != null) {
               if (var6.imageFound) {
                  var0.setLocationOfCape(var3);
                  if (var6.getProcessTask() instanceof CapeApplyRunnable) {
                     CapeApplyRunnable var10 = (CapeApplyRunnable)var6.getProcessTask();
                     var0.setElytraOfCape(var10.isElytra());
                  }
               }

               return;
            }
         }

         CapeApplyRunnable var9 = new CapeApplyRunnable(var0, var3);
         до var7 = TextureUtils.field_Lsg;
         Oй var8 = new Oй((File)null, var2, var7, false, var9);
         var8.pipeline = true;
         var4.loadTexture(var3, var8);
      }
   }

   public static Н3 scaleToPowerOfTwo(Н3 var0) {
      byte var1 = 64;
      byte var2 = 32;
      int var3 = var0.getWidth();

      for (int var4 = var0.getHeight(); var1 < var3 || var2 < var4; var2 *= 2) {
         var1 *= 2;
      }

      Н3 var5 = new Н3(var1, var2, true);
      var5.copyImageData(var0);
      var0.close();
      return var5;
   }

   public static void init() {
      VALID_NAME_PATTERN = Pattern.compile("[a-zA-Z0-9_]+");
   }
}
