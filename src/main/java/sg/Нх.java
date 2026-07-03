package sg;

import java.util.function.Supplier;

public class Нх implements Supplier {
   static int[] foliageBuffer;

   public static int getBirch() {
      return 8431445;
   }

   public static int getSpruce() {
      return 6396257;
   }

   public static void сх() {
      foliageBuffer = new int[65536];
   }

   public static int get(double var0, double var2) {
      var2 *= var0;
      int var4 = (int)((1.0 - var0) * 255.0);
      int var5 = (int)((1.0 - var2) * 255.0);
      return foliageBuffer[var5 << 8 | var4];
   }

   public static void setFoliageBiomeColorizer(int[] var0) {
      foliageBuffer = var0;
   }

   public static int getDefault() {
      return 4764952;
   }
}
