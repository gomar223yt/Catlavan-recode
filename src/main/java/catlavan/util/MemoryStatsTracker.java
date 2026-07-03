package catlavan.util;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

public class MemoryStatsTracker implements Supplier {
   static long prevMemoryUsage = 660943312L;
   static boolean isGcOccurred = false;
   static long currentAllocRate = 54437625L;
   static long peakAllocRate = 53466421L;
   static long lastGcTime = 1781446789353L;
   static long peakMemoryAtGc = 474821072L;
   static List allocRateSamples;
   static long lastTickTime = 1781446792772L;
   static long avgAllocRate = 56165936L;
   long bytesPerUnit;

   private static long getUsedMemoryRaw() {
      Runtime var0 = Runtime.getRuntime();
      return var0.totalMemory() - var0.freeMemory();
   }

   public static void method2350() {
      long var0 = System.currentTimeMillis();
      long var2 = getUsedMemoryRaw();
      isGcOccurred = var2 < prevMemoryUsage;
      if (isGcOccurred) {
         peakAllocRate = currentAllocRate;
         lastGcTime = var0;
         peakMemoryAtGc = var2;
      }

      long var4 = var0 - lastGcTime;
      long var6 = var2 - peakMemoryAtGc;
      double var8 = (double)var4 / 1000.0;
      if (var6 >= 0L && var8 > 0.0) {
         currentAllocRate = (long)((double)var6 / var8);
         allocRateSamples.add(currentAllocRate);
         if (var0 / 1000L != lastTickTime / 1000L) {
            long var10 = 0L;

            for (Long var13 : allocRateSamples) {
               var10 += var13;
            }

            avgAllocRate = var10 / (long)allocRateSamples.size();
            allocRateSamples.clear();
         }
      }

      lastTickTime = var0;
      prevMemoryUsage = var2;
   }

   public static boolean isGcOccurred() {
      return isGcOccurred;
   }

   public static long getCurrentMemoryMb() {
      return peakMemoryAtGc / bytesPerUnit;
   }

   public static long getAvgAllocRateMb() {
      return avgAllocRate / bytesPerUnit;
   }

   public static long getLastGcTime() {
      return lastGcTime;
   }

   public static long getPeakAllocRateMb() {
      return peakAllocRate / bytesPerUnit;
   }

   public static long getCurrentAllocRateMb() {
      return currentAllocRate / bytesPerUnit;
   }

   public static void init() {
      lastGcTime = System.currentTimeMillis();
      peakMemoryAtGc = getUsedMemoryRaw();
      lastTickTime = lastGcTime;
      prevMemoryUsage = peakMemoryAtGc;
      isGcOccurred = false;
      currentAllocRate = 0L;
      avgAllocRate = 0L;
      allocRateSamples = new ArrayList();
      peakAllocRate = 0L;
      bytesPerUnit = 1048576L;
   }
}
