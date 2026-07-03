package sg;

import com.google.common.collect.ImmutableSet;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.function.Supplier;
import java.util.stream.Collectors;

public class Iъ extends Щы implements Supplier {
   @Override
   protected void update(Oм var1, ск var2) {
      List var3 = var1.getPlayers()
         .stream()
         .filter(诶А.NOT_SPECTATING)
         .filter(var1x -> var2.isEntityInRange(var1x, 16.0))
         .sorted(Comparator.comparingDouble(var2::getDistanceSq))
         .collect(Collectors.toList());
      ЭО var4 = var2.getBrain();
      var4.setMemory(кы.NEAREST_PLAYERS, var3);
      List var5 = var3.stream().filter(var1x -> canAttackTarget(var2, var1x)).collect(Collectors.toList());
      var4.setMemory(кы.NEAREST_VISIBLE_PLAYER, var5.isEmpty() ? null : (М3)var5.get(0));
      Optional var6 = var5.stream().filter(诶А.CAN_HOSTILE_AI_TARGET).findFirst();
      var4.setMemory(кы.NEAREST_VISIBLE_TARGETABLE_PLAYER, var6);
   }

   @Override
   public Set getUsedMemories() {
      return ImmutableSet.of(кы.NEAREST_PLAYERS, кы.NEAREST_VISIBLE_PLAYER, кы.NEAREST_VISIBLE_TARGETABLE_PLAYER);
   }
}
