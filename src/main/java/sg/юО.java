package sg;

public class юО implements AutoCloseable {
   public static int getGreen(int var0) {
      return var0 >> 8 & 0xFF;
   }

   public static int blendColors(int var0, int var1) {
      return packColor(
         getAlpha(var0) * getAlpha(var1) / 255, getRed(var0) * getRed(var1) / 255, getGreen(var0) * getGreen(var1) / 255, getBlue(var0) * getBlue(var1) / 255
      );
   }

   public static int getAlpha(int var0) {
      return var0 >>> 24;
   }

   public static int getRed(int var0) {
      return var0 >> 16 & 0xFF;
   }

   public static int packColor(int var0, int var1, int var2, int var3) {
      return var0 << 24 | var1 << 16 | var2 << 8 | var3;
   }

   public static int getBlue(int var0) {
      return var0 & 0xFF;
   }
}
