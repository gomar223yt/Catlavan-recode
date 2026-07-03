package sg;

import com.google.common.collect.ImmutableSet;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.function.Supplier;

public class 6I extends Щы implements Supplier {
   protected void update(Oм var1, 0Ф var2) {
      ЭО var3 = var2.getBrain();
      List var4 = var1.getEntitiesWithinAABB(нр.class, var2.getBoundingBox().grow(8.0, 4.0, 8.0), var0 -> true);
      var4.sort(Comparator.comparingDouble(var2::getDistanceSq));
      Optional var5 = var4.stream()
         .filter(var1x -> var2.func_230293_i_(var1x.getItem()))
         .filter(var1x -> var1x.isEntityInRange(var2, 9.0))
         .filter(var2::canEntityBeSeen)
         .findFirst();
      var3.setMemory(кы.NEAREST_VISIBLE_WANTED_ITEM, var5);
   }

   @Override
   public Set getUsedMemories() {
      return ImmutableSet.of(кы.NEAREST_VISIBLE_WANTED_ITEM);
   }
}
