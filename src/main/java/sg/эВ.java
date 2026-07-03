package sg;

import java.util.EnumSet;

public class эВ extends др {
   0Ф entity;

   @Override
   public boolean shouldExecute() {
      return this.entity.isInWater() && this.entity.func_233571_b_(оI.WATER) > this.entity.func_233579_cu_() || this.entity.isInLava();
   }

   @Override
   public void tick() {
      if (this.entity.getRNG().nextFloat() < 0.8F) {
         this.entity.getJumpController().setJumping();
      }
   }

   public эВ(0Ф var1) {
      this.entity = var1;
      this.setMutexFlags(EnumSet.of(др$西.JUMP));
      var1.getNavigator().setCanSwim(true);
   }
}
