package catlavan.network;

import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.lang.constant.Constable;
import sg.Яы;

public class NetworkThrottleManager implements Constable, Comparable {
   static boolean enabled = true;
   static Int2ObjectOpenHashMap throttleMap;
   long lastCleanupTime;

   public static void tick() {
      enabled = true;
      if (!throttleMap.isEmpty()) {
         if (lastCleanupTime < 0L) {
            lastCleanupTime = System.currentTimeMillis();
         }

         if (System.currentTimeMillis() > lastCleanupTime + 3000L) {
            ObjectIterator var0 = throttleMap.values().iterator();

            while (var0.hasNext()) {
               Яы var1 = (Яы)var0.next();
               var1.л5();
            }

            lastCleanupTime = System.currentTimeMillis();
         }
      }
   }

   public static boolean method9423(int var0) {
      if (!enabled) {
         return true;
      } else {
         Яы var1 = getOrCreateEntry(var0);
         return var1.0у();
      }
   }

   private static Яы getOrCreateEntry(int var0) {
      Яы var1 = (Яы)throttleMap.get(var0);
      if (var1 == null) {
         var1 = new Яы(var0);
         throttleMap.put(var0, var1);
      }

      return var1;
   }

   public static void reset() {
      enabled = false;
      lastCleanupTime = -1L;
      throttleMap = new Int2ObjectOpenHashMap();
   }

   static {
      3 = 0L;
      юк = 0;
   }
}
