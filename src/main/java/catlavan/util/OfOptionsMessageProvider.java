package catlavan.util;

import catlavan.lib.optifine.Config;
import sg.Жl;
import sg.Оь;
import sg.СТ;
import sg.Т6;
import sg.Х6;
import sg.Цф;
import sg.аЖ;
import sg.й7;
import sg.йа;
import sg.м6;
import sg.щЖ;

public class OfOptionsMessageProvider implements Жl, Цф, й7, м6 {
   public static String getOptionString(Оь var0, double var1) {
      String var3 = Х6.format(var0.getResourceKey()) + ": ";
      if (var0 == Оь.AO_LEVEL) {
         return var1 == 0.0 ? var3 + Х6.format("options.off") : var3 + (int)(var1 * 100.0) + "%";
      } else if (var0 == Оь.MIPMAP_TYPE) {
         int var7 = (int)var1;
         switch (var7) {
            case 0:
               return var3 + OptiFineLanguageManager.translate("of.options.mipmap.nearest");
            case 1:
               return var3 + OptiFineLanguageManager.translate("of.options.mipmap.linear");
            case 2:
               return var3 + OptiFineLanguageManager.translate("of.options.mipmap.bilinear");
            case 3:
               return var3 + OptiFineLanguageManager.translate("of.options.mipmap.trilinear");
            default:
               return var3 + "of.options.mipmap.nearest";
         }
      } else if (var0 == Оь.AA_LEVEL) {
         int var6 = (int)var1;
         String var5 = "";
         if (var6 != Config.getAaLevel()) {
            var5 = " (" + OptiFineLanguageManager.translate("of.general.restart") + ")";
         }

         return var6 == 0 ? var3 + OptiFineLanguageManager.getOffName() + var5 : var3 + var6 + var5;
      } else if (var0 == Оь.AF_LEVEL) {
         int var4 = (int)var1;
         return var4 == 1 ? var3 + OptiFineLanguageManager.getOffName() : var3 + var4;
      } else {
         return null;
      }
   }

   public static щЖ getOptionComponent(Оь var0, double var1) {
      if (var0 == Оь.RENDER_DISTANCE) {
         return var0.getGenericValueComponent(new йа("options.chunks", (int)var1));
      } else if (var0 == Оь.MIPMAP_LEVELS) {
         if (var1 >= 4.0) {
            return var0.getGenericValueComponent(new йа("of.general.max"));
         } else {
            return (щЖ)(var1 == 0.0 ? СТ.getComposedOptionMessage(var0.getBaseMessageTranslation(), false) : var0.getMessageWithValue((int)var1));
         }
      } else if (var0 == Оь.BIOME_BLEND_RADIUS) {
         int var4 = (int)var1 * 2 + 1;
         return var0.getGenericValueComponent(new йа("options.biomeBlendRadius." + var4));
      } else {
         String var3 = getOptionString(var0, var1);
         return var3 != null ? new аЖ(var3) : null;
      }
   }

   public static boolean hasCustomMessage(Т6 var0) {
      щЖ var1 = getOptionComponent(var0, 0.0);
      return var1 != null;
   }
}
