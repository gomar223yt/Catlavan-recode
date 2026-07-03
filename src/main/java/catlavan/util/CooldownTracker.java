package catlavan.util;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;

public class CooldownTracker implements Consumer {
   static Map lastFireTimes;

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static boolean tryFire(String var0, long var1) {
      Map var3 = lastFireTimes;
      synchronized (lastFireTimes){} // $VF: monitorenter 
      long var4 = System.currentTimeMillis();
      Long var6 = (Long)lastFireTimes.get(var0);
      if (var6 == null) {
         var6 = new Long(var4);
         lastFireTimes.put(var0, var6);
      }

      long var7 = var6;
      if (var4 < var7 + var1) {
         // $VF: monitorexit
         return false;
      } else {
         lastFireTimes.put(var0, new Long(var4));
         // $VF: monitorexit
         return true;
      }
   }

   public static void reset() {
      lastFireTimes = new HashMap();
   }
}
