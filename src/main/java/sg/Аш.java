package sg;

import java.util.List;
import java.util.function.Consumer;

public class Аш extends др implements Consumer {
   0Ф field_241383_a_;
   int revengeTimer;
   boolean field_241384_b_;

   @Override
   public boolean shouldExecute() {
      return this.field_241383_a_.world.getGameRules().getBoolean(вЯ.UNIVERSAL_ANGER) && this.shouldGetRevengeOnPlayer();
   }

   private List func_241389_h_() {
      double var1 = this.field_241383_a_.getAttributeValue(Эч.FOLLOW_RANGE);
      эл var3 = эл.fromVector(this.field_241383_a_.getPositionVec()).grow(var1, 10.0, var1);
      return this.field_241383_a_.world.getLoadedEntitiesWithinAABB(this.field_241383_a_.getClass(), var3);
   }

   @Override
   public void startExecuting() {
      this.revengeTimer = this.field_241383_a_.getRevengeTimer();
      ((Iж)this.field_241383_a_).func_241355_J__();
      if (this.field_241384_b_) {
         this.func_241389_h_().stream().filter(var1 -> var1 != this.field_241383_a_).map(var0 -> (Iж)var0).forEach(Iж::func_241355_J__);
      }

      super.startExecuting();
   }

   private boolean shouldGetRevengeOnPlayer() {
      return this.field_241383_a_.getRevengeTarget() != null
         && this.field_241383_a_.getRevengeTarget().getType() == 1Х.PLAYER
         && this.field_241383_a_.getRevengeTimer() > this.revengeTimer;
   }

   public Аш(0Ф var1, boolean var2) {
      this.field_241383_a_ = var1;
      this.field_241384_b_ = var2;
   }
}
