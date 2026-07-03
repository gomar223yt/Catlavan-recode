package sg;

import java.util.EnumSet;
import java.util.function.Predicate;

class Жп extends др implements Predicate {
   int nextRandomizeTime;
   05 slime;
   float chosenDegrees;

   @Override
   public void tick() {
      if (--this.nextRandomizeTime <= 0) {
         this.nextRandomizeTime = 40 + this.slime.getRNG().nextInt(60);
         this.chosenDegrees = (float)this.slime.getRNG().nextInt(360);
      }

      ((ЦЫ)this.slime.getMoveHelper()).setDirection(this.chosenDegrees, false);
   }

   @Override
   public boolean shouldExecute() {
      return this.slime.getAttackTarget() == null
         && (05.access$000(this.slime) || this.slime.isInWater() || this.slime.isInLava() || this.slime.isPotionActive(кЕ.LEVITATION))
         && this.slime.getMoveHelper() instanceof ЦЫ;
   }

   public Жп(05 var1) {
      this.slime = var1;
      this.setMutexFlags(EnumSet.of(др$西.LOOK));
   }
}
