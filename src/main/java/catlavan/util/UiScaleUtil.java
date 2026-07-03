package catlavan.util;

import sg.УХ;
import sg.пЪ;
import sg.西ж;

public final class UiScaleUtil implements McContextHolder {
   static float BASE_HEIGHT = 1440.0F;

   private UiScaleUtil() {
   }

   public static float getScale() {
      пЪ var0 = 西ж.getInstance().getMainWindow();
      if (var0 == null) {
         return 2.0F;
      } else {
         float var1 = (float)var0.getFramebufferHeight() / BASE_HEIGHT * 2.0F;
         return УХ.clamp(var1, 1.0F, 2.0F);
      }
   }

   static {
      3Ж = 0.0F;
      3К = 0.0F;
      3т = 0.0F;
   }
}
