package sg;

import com.google.common.collect.ImmutableMap;
import java.util.function.Predicate;

public class Ых extends Юо implements Predicate {
   СХ field_233929_b_;

   private boolean func_233931_a_(йИ var1) {
      return var1.getBrain().getMemory(кы.JOB_SITE).isPresent();
   }

   private static йИ func_233932_a_(йИ var0, йИ var1) {
      йИ var2;
      йИ var3;
      if (var0.getXp() > var1.getXp()) {
         var2 = var0;
         var3 = var1;
      } else {
         var2 = var1;
         var3 = var0;
      }

      var3.getBrain().removeMemory(кы.JOB_SITE);
      return var2;
   }

   private boolean func_233934_a_(ъ5 var1, Гш var2, йИ var3) {
      return this.func_233931_a_(var3)
         && var1.equals(var3.getBrain().getMemory(кы.JOB_SITE).get())
         && this.func_233930_a_(var2, var3.getVillagerData().getProfession());
   }

   private boolean func_233930_a_(Гш var1, СХ var2) {
      return var2.getPointOfInterest().getPredicate().test(var1);
   }

   public Ых(СХ var1) {
      super(ImmutableMap.of(кы.JOB_SITE, ро.VALUE_PRESENT, кы.MOBS, ро.VALUE_PRESENT));
      this.field_233929_b_ = var1;
   }

   protected void startExecuting(Oм var1, йИ var2, long var3) {
      ъ5 var5 = (ъ5)var2.getBrain().getMemory(кы.JOB_SITE).get();
      var1.getPointOfInterestManager()
         .getType(var5.getPos())
         .ifPresent(var3x -> Ьи.getNearbyVillagers(var2, var3xx -> this.func_233934_a_(var5, var3x, var3xx)).reduce(var2, Ых::func_233932_a_));
   }
}
