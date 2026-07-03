package sg;

import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.Optional;
import java.util.Set;
import java.util.function.Supplier;

public class ыР extends Щы implements Supplier {
   protected void update(Oм var1, р5 var2) {
      ЭО var3 = var2.getBrain();
      var3.setMemory(кы.NEAREST_REPELLENT, this.findNearestRepellent(var1, var2));
      Optional var4 = Optional.empty();
      int var5 = 0;
      ArrayList var6 = Lists.newArrayList();

      for (ск var8 : var3.getMemory(кы.VISIBLE_MOBS).orElse(Lists.newArrayList())) {
         if (var8 instanceof пф && !var8.isChild()) {
            var5++;
            if (!var4.isPresent()) {
               var4 = Optional.of((пф)var8);
            }
         }

         if (var8 instanceof р5 && !var8.isChild()) {
            var6.add((р5)var8);
         }
      }

      var3.setMemory(кы.NEAREST_VISIBLE_ADULT_PIGLIN, var4);
      var3.setMemory(кы.NEAREST_VISIBLE_ADULT_HOGLINS, var6);
      var3.setMemory(кы.VISIBLE_ADULT_PIGLIN_COUNT, var5);
      var3.setMemory(кы.VISIBLE_ADULT_HOGLIN_COUNT, var6.size());
   }

   private Optional findNearestRepellent(Oм var1, р5 var2) {
      return цМ.getClosestMatchingPosition(var2.getPosition(), 8, 4, var1x -> var1.getBlockState(var1x).isIn(Еи.HOGLIN_REPELLENTS));
   }

   @Override
   public Set getUsedMemories() {
      return ImmutableSet.of(
         кы.VISIBLE_MOBS,
         кы.NEAREST_REPELLENT,
         кы.NEAREST_VISIBLE_ADULT_PIGLIN,
         кы.NEAREST_VISIBLE_ADULT_HOGLINS,
         кы.VISIBLE_ADULT_PIGLIN_COUNT,
         кы.VISIBLE_ADULT_HOGLIN_COUNT,
         new кы[0]
      );
   }
}
