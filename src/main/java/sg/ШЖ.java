package sg;

import java.util.EnumSet;
import java.util.function.Predicate;

class ШЖ extends др implements Predicate {
   05 slime;

   @Override
   public boolean shouldExecute() {
      return !this.slime.isPassenger();
   }

   public ШЖ(05 var1) {
      this.slime = var1;
      this.setMutexFlags(EnumSet.of(др$西.JUMP, др$西.MOVE));
   }

   @Override
   public void tick() {
      ((ЦЫ)this.slime.getMoveHelper()).setSpeed(1.0);
   }
}
