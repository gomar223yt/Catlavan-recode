package sg;

import java.util.EnumSet;
import java.util.function.Predicate;

class э extends др implements Predicate {
   05 slime;

   public э(05 var1) {
      this.slime = var1;
      this.setMutexFlags(EnumSet.of(др$西.JUMP, др$西.MOVE));
      var1.getNavigator().setCanSwim(true);
   }

   @Override
   public boolean shouldExecute() {
      return (this.slime.isInWater() || this.slime.isInLava()) && this.slime.getMoveHelper() instanceof ЦЫ;
   }

   @Override
   public void tick() {
      if (this.slime.getRNG().nextFloat() < 0.8F) {
         this.slime.getJumpController().setJumping();
      }

      ((ЦЫ)this.slime.getMoveHelper()).setSpeed(1.2);
   }
}
