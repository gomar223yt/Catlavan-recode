package sg;

import com.google.common.collect.ImmutableMap;
import java.util.Optional;
import java.util.function.Predicate;

public class Ыь extends Юо implements Predicate {
   float field_234017_b_;

   private boolean func_234020_a_(йИ var1, цМ var2, Гш var3) {
      жИ var4 = var1.getNavigator().getPathToPos(var2, var3.getValidRange());
      return var4 != null && var4.reachesTarget();
   }

   private boolean func_234018_a_(Гш var1, йИ var2, цМ var3) {
      boolean var4 = var2.getBrain().getMemory(кы.POTENTIAL_JOB_SITE).isPresent();
      if (var4) {
         return false;
      } else {
         Optional var5 = var2.getBrain().getMemory(кы.JOB_SITE);
         СХ var6 = var2.getVillagerData().getProfession();
         if (var2.getVillagerData().getProfession() != СХ.NONE && var6.getPointOfInterest().getPredicate().test(var1)) {
            return !var5.isPresent() ? this.func_234020_a_(var2, var3, var1) : ((ъ5)var5.get()).getPos().equals(var3);
         } else {
            return false;
         }
      }
   }

   protected void startExecuting(Oм var1, йИ var2, long var3) {
      цМ var5 = ((ъ5)var2.getBrain().getMemory(кы.POTENTIAL_JOB_SITE).get()).getPos();
      Optional var6 = var1.getPointOfInterestManager().getType(var5);
      if (var6.isPresent()) {
         Ьи.getNearbyVillagers(var2, var3x -> this.func_234018_a_((Гш)var6.get(), var3x, var5))
            .findFirst()
            .ifPresent(var4 -> this.func_234022_a_(var1, var2, var4, var5, var4.getBrain().getMemory(кы.JOB_SITE).isPresent()));
      }
   }

   private void func_234019_a_(йИ var1) {
      var1.getBrain().removeMemory(кы.WALK_TARGET);
      var1.getBrain().removeMemory(кы.LOOK_TARGET);
      var1.getBrain().removeMemory(кы.POTENTIAL_JOB_SITE);
   }

   public Ыь(float var1) {
      super(ImmutableMap.of(кы.POTENTIAL_JOB_SITE, ро.VALUE_PRESENT, кы.JOB_SITE, ро.VALUE_ABSENT, кы.MOBS, ро.VALUE_PRESENT));
      this.field_234017_b_ = var1;
   }

   private void func_234022_a_(Oм var1, йИ var2, йИ var3, цМ var4, boolean var5) {
      this.func_234019_a_(var2);
      if (!var5) {
         Ьи.setTargetPosition(var3, var4, this.field_234017_b_, 1);
         var3.getBrain().setMemory(кы.POTENTIAL_JOB_SITE, ъ5.getPosition(var1.getDimensionKey(), var4));
         Э9.func_218801_c(var1, var4);
      }
   }

   protected boolean shouldExecute(Oм var1, йИ var2) {
      return var2.isChild() ? false : var2.getVillagerData().getProfession() == СХ.NONE;
   }
}
