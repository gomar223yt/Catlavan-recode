package sg;

import java.util.EnumSet;

public class ч2 extends лП {
   _Г cat;
   int field_203112_e;

   @Override
   protected int getRunDelay(Гл var1) {
      return 40;
   }

   public ч2(_Г var1, double var2, int var4) {
      super(var1, var2, var4, 6);
      this.cat = var1;
      this.field_203112_e = -2;
      this.setMutexFlags(EnumSet.of(др$西.JUMP, др$西.MOVE));
   }

   @Override
   public void resetTask() {
      super.resetTask();
      this.cat.func_213419_u(false);
   }

   @Override
   public void startExecuting() {
      super.startExecuting();
      this.cat.setSleeping(false);
   }

   @Override
   public void tick() {
      super.tick();
      this.cat.setSleeping(false);
      if (!this.getIsAboveDestination()) {
         this.cat.func_213419_u(false);
      } else if (!this.cat.func_213416_eg()) {
         this.cat.func_213419_u(true);
      }
   }

   @Override
   public boolean shouldExecute() {
      return this.cat.isTamed() && !this.cat.isSitting() && !this.cat.func_213416_eg() && super.shouldExecute();
   }

   @Override
   protected boolean shouldMoveTo(да var1, цМ var2) {
      return var1.isAirBlock(var2.up()) && var1.getBlockState(var2).getBlock().isIn(Еи.BEDS);
   }
}
