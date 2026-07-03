package sg;

import com.google.common.collect.Lists;
import it.unimi.dsi.fastutil.ints.Int2ObjectAVLTreeMap;
import java.util.List;
import java.util.function.Consumer;

public class 4э implements Consumer {
   List dutyTimes = Lists.newArrayList();
   int index;

   private void sortDutyTimes() {
      Int2ObjectAVLTreeMap var1 = new Int2ObjectAVLTreeMap();
      this.dutyTimes.forEach(var1x -> {
         Рь var2 = (Рь)var1.put(var1x.getDuration(), var1x);
      });
      this.dutyTimes.clear();
      this.dutyTimes.addAll(var1.values());
      this.index = 0;
   }

   public float updateActiveDutyTime(int var1) {
      if (this.dutyTimes.size() <= 0) {
         return 0.0F;
      } else {
         Рь var2 = (Рь)this.dutyTimes.get(this.index);
         Рь var3 = (Рь)this.dutyTimes.get(this.dutyTimes.size() - 1);
         boolean var4 = var1 < var2.getDuration();
         int var5 = var4 ? 0 : this.index;
         float var6 = var4 ? var3.getActive() : var2.getActive();

         for (int var7 = var5; var7 < this.dutyTimes.size(); var7++) {
            Рь var8 = (Рь)this.dutyTimes.get(var7);
            if (var8.getDuration() > var1) {
               break;
            }

            this.index = var7;
            var6 = var8.getActive();
         }

         return var6;
      }
   }

   public 4э addDutyTime(int var1, float var2) {
      this.dutyTimes.add(new Рь(var1, var2));
      this.sortDutyTimes();
      return this;
   }
}
