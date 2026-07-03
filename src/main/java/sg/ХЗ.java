package sg;

import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntMaps;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;

public class ХЗ implements Comparable {
   Object2IntMap statsData = Object2IntMaps.synchronize(new Object2IntOpenHashMap());

   public int getValue(Оы var1) {
      return this.statsData.getInt(var1);
   }

   public ХЗ() {
      this.statsData.defaultReturnValue(0);
   }

   public int getValue(Пщ var1, Object var2) {
      return var1.contains(var2) ? this.getValue(var1.get(var2)) : 0;
   }

   public void increment(М3 var1, Оы var2, int var3) {
      int var4 = (int)Math.min((long)this.getValue(var2) + (long)var3, 2147483647L);
      this.setValue(var1, var2, var4);
   }

   public void setValue(М3 var1, Оы var2, int var3) {
      this.statsData.put(var2, var3);
   }
}
