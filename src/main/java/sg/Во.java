package sg;

import com.google.common.collect.ImmutableSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.function.Supplier;

public class Во extends Щы implements Supplier {
   protected void update(Oм var1, вЮ var2) {
      var2.getBrain().getMemory(кы.VISIBLE_MOBS).ifPresent(var2x -> this.addMemory(var2, var2x));
   }

   private void addMemory(вЮ var1, List var2) {
      Optional var3 = var2.stream().filter(var1x -> var1x.getType() == var1.getType()).map(var0 -> (вЮ)var0).filter(var0 -> !var0.isChild()).findFirst();
      var1.getBrain().setMemory(кы.NEAREST_VISIBLE_ADULT, var3);
   }

   @Override
   public Set getUsedMemories() {
      return ImmutableSet.of(кы.NEAREST_VISIBLE_ADULT, кы.VISIBLE_MOBS);
   }
}
