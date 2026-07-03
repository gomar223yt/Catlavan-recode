package catlavan.render;

import catlavan.util.SynchronizedCounter;
import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;
import sg.lщ;

public class EasingManager implements BiConsumer {
   static Map easingMap;
   SynchronizedCounter lock;

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static float getEased(int var0, float var1, float var2, float var3) {
      Map var4 = easingMap;
      synchronized (easingMap){} // $VF: monitorenter 
      Integer var5 = var0;
      lщ var6 = (lщ)easingMap.get(var5);
      if (var6 == null) {
         var6 = new lщ(var1, var2, var3);
         easingMap.put(var5, var6);
      }

      float var10000 = var6.З(var1, var2, var3);
      // $VF: monitorexit
      return var10000;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void clearAll() {
      Map var0 = easingMap;
      synchronized (easingMap){} // $VF: monitorenter 
      easingMap.clear();
      // $VF: monitorexit
   }

   public static void init() {
      easingMap = new HashMap();
      lock = new SynchronizedCounter(1);
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static int getCount() {
      SynchronizedCounter var0 = lock;
      synchronized (lock){} // $VF: monitorenter 
      int var10000 = lock.getAndIncrement();
      // $VF: monitorexit
      return var10000;
   }
}
