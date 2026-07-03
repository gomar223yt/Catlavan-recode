package catlavan.util;

import java.util.function.Supplier;

public class ColorUtil3 implements Supplier {
   static float RED_DIVISOR = 255.0F;
   static float GREEN_DIVISOR = 255.0F;
   static float BLUE_DIVISOR = 255.0F;
   static float ALPHA_DIVISOR = 255.0F;

   public static int getRed(int var0) {
      return var0 >> 16 & 0xFF;
   }

   public static int packARGB(int var0, int var1, int var2, int var3) {
      return var3 << 24 | var0 << 16 | var1 << 8 | var2;
   }

   public static int getBlue(int var0) {
      return var0 & 0xFF;
   }

   public static int getGreen(int var0) {
      return var0 >> 8 & 0xFF;
   }

   public static int getAlpha(int var0) {
      return var0 >> 24 & 0xFF;
   }

   public static float[] toFloatArray(int var0) {
      return new float[]{
         (float)(var0 >> 16 & 0xFF) / RED_DIVISOR,
         (float)(var0 >> 8 & 0xFF) / GREEN_DIVISOR,
         (float)(var0 & 0xFF) / BLUE_DIVISOR,
         (float)(var0 >> 24 & 0xFF) / ALPHA_DIVISOR
      };
   }
}
