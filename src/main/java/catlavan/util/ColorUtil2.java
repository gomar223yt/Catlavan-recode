package catlavan.util;

import sg.衣х;
import sg.西ж;

public class ColorUtil2 implements McContextHolder {
   float MAX_RED;
   float MAX_GREEN;
   float MAX_BLUE;
   static 西ж minecraft;
   static double GUI_SCALE_DIVISOR = 2.0;
   float MAX_ALPHA;

   public static int method9266(int var0) {
      return var0 & 0xFF;
   }

   public static float[] toFloatArray(int var0) {
      return new float[]{(float)getRed(var0) / MAX_RED, (float)getGreen(var0) / MAX_GREEN, (float)method9266(var0) / MAX_BLUE, getAlphaFloat(var0)};
   }

   public static int getRed(int var0) {
      return var0 >> 16 & 0xFF;
   }

   public static 衣х scaleToGui(float var0, float var1) {
      double var2 = minecraft.getMainWindow().getGuiScaleFactor() / GUI_SCALE_DIVISOR;
      return new 衣х((float)((double)var0 * var2), (float)((double)var1 * var2));
   }

   public static float getAlphaFloat(int var0) {
      return (float)getAlpha(var0) / MAX_ALPHA;
   }

   public static int getGreen(int var0) {
      return var0 >> 8 & 0xFF;
   }

   public static 衣х scaleToGuiInt(int var0, int var1) {
      return scaleToGui((float)var0, (float)var1);
   }

   public static int getAlpha(int var0) {
      return var0 >> 24 & 0xFF;
   }
}
