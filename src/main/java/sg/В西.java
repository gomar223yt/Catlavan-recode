package sg;

import com.google.common.collect.ImmutableMap;

public class В西 extends Юо {
   float field_220590_b;

   public В西(float var1) {
      super(ImmutableMap.of());
      this.field_220590_b = var1;
   }

   protected void updateTask(Oм var1, 0Ф var2, long var3) {
      if (var2.getRNG().nextFloat() < this.field_220590_b) {
         var2.getJumpController().setJumping();
      }
   }

   protected boolean shouldExecute(Oм var1, 0Ф var2) {
      return var2.isInWater() && var2.func_233571_b_(оI.WATER) > var2.func_233579_cu_() || var2.isInLava();
   }

   protected boolean shouldContinueExecuting(Oм var1, 0Ф var2, long var3) {
      return this.shouldExecute(var1, var2);
   }
}
