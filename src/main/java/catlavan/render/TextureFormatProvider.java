package catlavan.render;

import catlavan.lib.optifine.Config;
import catlavan.util.IntRectCallback;
import sg.1l;
import sg.гм;
import sg.тш;

public interface TextureFormatProvider extends AutoCloseable {
   boolean supports(1l var1);

   String getId();

   static TextureFormatProvider create() {
      if (!Config.isShaders()) {
         return null;
      } else {
         String var0 = гм.4("optifine/texture.properties", "format");
         if (var0 != null) {
            String[] var1 = Config.tokenize(var0, "/");
            String var2 = var1[0];
            String var3 = var1.length > 1 ? var1[1] : null;
            if (var2.equals("lab-pbr")) {
               return new тш(var3);
            } else {
               Config.warn("Unknown texture format: " + var0);
               return null;
            }
         } else {
            return null;
         }
      }
   }

   String getFormat();

   IntRectCallback getLayer(1l var1);
}
