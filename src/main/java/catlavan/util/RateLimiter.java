package catlavan.util;

import java.util.concurrent.ThreadFactory;

public final class RateLimiter implements ThreadFactory {
   static boolean active = false;
   float defaultRate;
   static float currentRate = 10.0F;
   static long lastNanoTime = 0L;
   static double nanosPerSecond = 1.0E9;

   public static void reset() {
      active = false;
      currentRate = defaultRate;
      lastNanoTime = 0L;
   }

   public static boolean canProceed() {
      if (!active) {
         lastNanoTime = 0L;
         return true;
      } else {
         long var0 = System.nanoTime();
         long var2 = (long)(nanosPerSecond / (double)Math.max(1.0F, currentRate));
         if (lastNanoTime != 0L && var0 - lastNanoTime < var2) {
            return false;
         } else {
            lastNanoTime = var0;
            return true;
         }
      }
   }

   private RateLimiter() {
   }
}
