package sg;

import com.google.common.collect.ImmutableSet;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.function.Supplier;
import java.util.stream.Collectors;

public class Ая extends Щы implements Supplier {
   @Override
   public Set getUsedMemories() {
      return ImmutableSet.of(кы.MOBS, кы.VISIBLE_MOBS);
   }

   @Override
   protected void update(Oм var1, ск var2) {
      эл var3 = var2.getBoundingBox().grow(16.0, 16.0, 16.0);
      List var4 = var1.getEntitiesWithinAABB(ск.class, var3, var1x -> var1x != var2 && var1x.isAlive());
      var4.sort(Comparator.comparingDouble(var2::getDistanceSq));
      ЭО var5 = var2.getBrain();
      var5.setMemory(кы.MOBS, var4);
      var5.setMemory(кы.VISIBLE_MOBS, var4.stream().filter(var1x -> canAttackTarget(var2, var1x)).collect(Collectors.toList()));
   }
}
