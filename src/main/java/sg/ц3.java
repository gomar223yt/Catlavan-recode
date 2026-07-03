package sg;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.function.Supplier;

public class ц3 extends Щы implements Supplier {
   @Override
   public Set getUsedMemories() {
      return ImmutableSet.of(кы.VISIBLE_MOBS, кы.NEAREST_VISIBLE_NEMESIS, кы.NEAREST_ADULT_PIGLINS);
   }

   @Override
   protected void update(Oм var1, ск var2) {
      ЭО var3 = var2.getBrain();
      Optional var4 = Optional.empty();
      ArrayList var5 = Lists.newArrayList();

      for (ск var7 : (List)var3.getMemory(кы.VISIBLE_MOBS).orElse(ImmutableList.of())) {
         if (var7 instanceof ЛЯ || var7 instanceof Вэ) {
            var4 = Optional.of((0Ф)var7);
            break;
         }
      }

      for (ск var9 : (List)var3.getMemory(кы.MOBS).orElse(ImmutableList.of())) {
         if (var9 instanceof фй && ((фй)var9).func_242337_eM()) {
            var5.add((фй)var9);
         }
      }

      var3.setMemory(кы.NEAREST_VISIBLE_NEMESIS, var4);
      var3.setMemory(кы.NEAREST_ADULT_PIGLINS, var5);
   }
}
