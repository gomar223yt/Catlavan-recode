package sg;

import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Lists;
import java.util.List;
import java.util.Set;
import java.util.function.Supplier;
import java.util.stream.Collectors;

public class с必 extends Щы implements Supplier {
   private boolean isVillagerChild(ск var1) {
      return var1.getType() == 1Х.VILLAGER && var1.isChild();
   }

   private List getVisibleVillagerChildren(ск var1) {
      return this.getVisibleEntities(var1).stream().filter(this::isVillagerChild).collect(Collectors.toList());
   }

   @Override
   public Set getUsedMemories() {
      return ImmutableSet.of(кы.VISIBLE_VILLAGER_BABIES);
   }

   @Override
   protected void update(Oм var1, ск var2) {
      var2.getBrain().setMemory(кы.VISIBLE_VILLAGER_BABIES, this.getVisibleVillagerChildren(var2));
   }

   private List getVisibleEntities(ск var1) {
      return var1.getBrain().getMemory(кы.VISIBLE_MOBS).orElse(Lists.newArrayList());
   }
}
