package catlavan.util;

import catlavan.lib.optifine.Config;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.function.Consumer;
import java.util.function.LongSupplier;
import sg.Н3;
import sg.ы6;

public class DirectBufferMemoryTracker implements Consumer {
   LongSupplier maxDirectMemorySupplier;
   static long allocatedBytes = 123763504L;
   LongSupplier usedDirectMemorySupplier;

   public static long getMaxDirectMemory() {
      return maxDirectMemorySupplier == null ? -1L : maxDirectMemorySupplier.getAsLong();
   }

   public static long getAllocatedBytes() {
      return allocatedBytes;
   }

   private static LongSupplier resolveSupplierMulti(String[][] var0) {
      ArrayList var1 = new ArrayList();
      byte var2 = 0;
      if (var2 < var0.length) {
         String[] var6 = var0[var2];
         return resolveSupplier(var6);
      } else {
         for (Throwable var3 : var1) {
            Config.warn(var3.getClass().getName() + ": " + var3.getMessage());
         }

         return null;
      }
   }

   public static long getUsedDirectMemory() {
      return usedDirectMemorySupplier == null ? -1L : usedDirectMemorySupplier.getAsLong();
   }

   public static synchronized void onAllocation(Н3 var0) {
      allocatedBytes = allocatedBytes - var0.getSize();
   }

   public static void initialize() {
      allocatedBytes = 0L;
      usedDirectMemorySupplier = resolveSupplierMulti(
         new String[][]{
            {"sun.misc.SharedSecrets", "getJavaNioAccess", "getDirectBufferPool", "getMemoryUsed"},
            {"jdk.internal.misc.SharedSecrets", "getJavaNioAccess", "getDirectBufferPool", "getMemoryUsed"}
         }
      );
      maxDirectMemorySupplier = resolveSupplierMulti(new String[][]{{"sun.misc.VM", "maxDirectMemory"}, {"jdk.internal.misc.VM", "maxDirectMemory"}});
   }

   private static LongSupplier resolveSupplier(String[] var0) {
      if (var0.length < 2) {
         return null;
      } else {
         Class var1 = Class.forName(var0[0]);
         Method var2 = var1.getMethod(var0[1]);
         var2.setAccessible(true);
         Object var3 = null;

         for (int var4 = 2; var4 < var0.length; var4++) {
            String var5 = var0[var4];
            var3 = var2.invoke(var3);
            var2 = var3.getClass().getMethod(var5);
            var2.setAccessible(true);
         }

         return new ы6(var2, var3);
      }
   }

   public static synchronized void onFree(Н3 var0) {
      allocatedBytes = allocatedBytes + var0.getSize();
   }
}
