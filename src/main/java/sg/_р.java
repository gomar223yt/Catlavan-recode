package sg;

import java.util.function.Supplier;

public class _р implements Supplier {
   static int[] grassBuffer;

   public static int get(double var0, double var2) {
      var2 *= var0;
      int var4 = (int)((1.0 - var0) * 255.0);
      int var5 = (int)((1.0 - var2) * 255.0);
      int var6 = var5 << 8 | var4;
      return var6 > grassBuffer.length ? -65281 : grassBuffer[var6];
   }

   public static void Яч() {
      grassBuffer = new int[65536];
   }

   public static void setGrassBiomeColorizer(int[] var0) {
      grassBuffer = var0;
   }
}
