package catlavan.font;

import S5iauy.Xe8;
import catlavan.util.ResourceLoader;
import java.awt.image.BufferedImage;
import java.util.HashMap;
import sg.1ж;
import sg.26;
import sg.26$ж;
import sg.Ъх;
import sg.до;

public final class MsdfFontLoader implements Ъх, 1ж {
   String field_String;
   String imagePath;

   public FontGlyphAtlas load() {
      if (this.field_String != null && this.imagePath != null) {
         до var1 = new до(Xe8.гМ<"makeConcatWithConstants">(this.field_String));
         до var2 = new до(Xe8.гн<"makeConcatWithConstants">(this.imagePath));
         26 var3 = (26)ResourceLoader.loadJson(var1, 26.class);
         if (var3 != null && var3.ц() != null && var3.ц() != null && var3.Х() != null) {
            BufferedImage var4 = ResourceLoader.loadImage(var2);
            if (var4 == null) {
               return null;
            } else {
               float var5 = var3.ц().诶诶();
               float var6 = var3.ц().诶ы();
               HashMap var7 = new HashMap();

               for (26$ж var9 : var3.Х()) {
                  var7.put(var9.АР(), new FontGlyph(var9, var5, var6));
               }

               return new FontGlyphAtlas(var4, var3.ц(), var3.ц(), var7);
            }
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   public MsdfFontLoader withJsonPath(String var1) {
      this.field_String = var1;
      return this;
   }

   public MsdfFontLoader withImagePath(String var1) {
      this.imagePath = var1;
      return this;
   }

   static {
      юЬ7 = "catlavan/font/msdf/\u0001/font.json";
      юЬъ = "catlavan/font/msdf/\u0001/font.png";
   }
}
