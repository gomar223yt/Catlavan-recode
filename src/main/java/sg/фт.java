package sg;

import com.google.common.collect.ImmutableMap;
import java.util.function.Predicate;

public class фт extends Юо implements Predicate {
   public фт() {
      super(ImmutableMap.of(кы.JOB_SITE, ро.VALUE_ABSENT));
   }

   protected boolean shouldExecute(Oм var1, йИ var2) {
      ОЫ var3 = var2.getVillagerData();
      return var3.getProfession() != СХ.NONE && var3.getProfession() != СХ.NITWIT && var2.getXp() == 0 && var3.getLevel() <= 1;
   }

   protected void startExecuting(Oм var1, йИ var2, long var3) {
      var2.setVillagerData(var2.getVillagerData().withProfession(СХ.NONE));
      var2.resetBrain(var1);
   }
}
