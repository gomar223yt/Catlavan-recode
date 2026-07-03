package sg;

import com.google.common.collect.ImmutableMap;
import java.util.Optional;
import java.util.function.Predicate;

public class гЬ extends Юо implements Predicate {
   public гЬ() {
      super(ImmutableMap.of(кы.POTENTIAL_JOB_SITE, ро.VALUE_PRESENT));
   }

   protected void startExecuting(Oм var1, йИ var2, long var3) {
      ъ5 var5 = (ъ5)var2.getBrain().getMemory(кы.POTENTIAL_JOB_SITE).get();
      var2.getBrain().removeMemory(кы.POTENTIAL_JOB_SITE);
      var2.getBrain().setMemory(кы.JOB_SITE, var5);
      var1.setEntityState(var2, (byte)14);
      if (var2.getVillagerData().getProfession() == СХ.NONE) {
         ОЮ var6 = var1.getServer();
         Optional.ofNullable(var6.getWorld(var5.getDimension()))
            .flatMap(var1x -> var1x.getPointOfInterestManager().getType(var5.getPos()))
            .flatMap(var0 -> 2У.VILLAGER_PROFESSION.stream().filter(var1x -> var1x.getPointOfInterest() == var0).findFirst())
            .ifPresent(var2x -> {
               var2.setVillagerData(var2.getVillagerData().withProfession(var2x));
               var2.resetBrain(var1);
            });
      }
   }

   protected boolean shouldExecute(Oм var1, йИ var2) {
      цМ var3 = ((ъ5)var2.getBrain().getMemory(кы.POTENTIAL_JOB_SITE).get()).getPos();
      return var3.withinDistance(var2.getPositionVec(), 2.0) || var2.shouldAssignProfessionOnSpawn();
   }
}
