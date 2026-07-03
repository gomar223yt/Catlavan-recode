package sg;

import java.util.List;
import java.util.Optional;

public class 90 implements 西I {
   ЪЮ entity;
   boolean eyePos;

   @Override
   public цМ getBlockPos() {
      return this.entity.getPosition();
   }

   @Override
   public Ды getPos() {
      return this.eyePos ? this.entity.getPositionVec().add(0.0, (double)this.entity.getEyeHeight(), 0.0) : this.entity.getPositionVec();
   }

   @Override
   public boolean isVisibleTo(ск var1) {
      if (!(this.entity instanceof ск)) {
         return true;
      } else {
         Optional var2 = var1.getBrain().getMemory(кы.VISIBLE_MOBS);
         return this.entity.isAlive() && var2.isPresent() && ((List)var2.get()).contains(this.entity);
      }
   }

   public _0/* $VF was: 90*/(ЪЮ var1, boolean var2) {
      this.entity = var1;
      this.eyePos = var2;
   }

   @Override
   public String toString() {
      return "EntityTracker for " + this.entity;
   }
}
