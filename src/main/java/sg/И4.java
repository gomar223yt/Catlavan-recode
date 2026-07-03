package sg;

import java.util.Random;

public abstract class И4 extends Лм implements Ж弟 {
   static 9Ы PRESSED_AABB;
   static 9Ы UNPRESSED_AABB;
   эл PRESSURE_AABB;

   protected И4(щя$ф var1) {
      super(var1);
   }

   @Override
   public йщ updatePostPlacement(йщ var1, 弟l var2, йщ var3, 西Б var4, цМ var5, цМ var6) {
      return var2 == 弟l.DOWN && !var1.isValidPosition(var4, var5) ? Рщ.AIR.getDefaultState() : super.updatePostPlacement(var1, var2, var3, var4, var5, var6);
   }

   public static void ззВ() {
      PRESSED_AABB = Лм.makeCuboidShape(1.0, 0.0, 1.0, 15.0, 0.5, 15.0);
      UNPRESSED_AABB = Лм.makeCuboidShape(1.0, 0.0, 1.0, 15.0, 1.0, 15.0);
      PRESSURE_AABB = new эл(0.125, 0.0, 0.125, 0.875, 0.25, 0.875);
   }

   @Override
   public int getStrongPower(йщ var1, O0 var2, цМ var3, 弟l var4) {
      return var4 == 弟l.UP ? this.getRedstoneStrength(var1) : 0;
   }

   @Override
   public void tick(йщ var1, Oм var2, цМ var3, Random var4) {
      int var5 = this.getRedstoneStrength(var1);
      if (var5 > 0) {
         this.updateState(var2, var3, var1, var5);
      }
   }

   @Override
   public Б9 getPushReaction(йщ var1) {
      return Б9.DESTROY;
   }

   protected abstract йщ setRedstoneStrength(йщ var1, int var2);

   @Override
   public void onReplaced(йщ var1, Вг var2, цМ var3, йщ var4, boolean var5) {
      if (!var5 && !var1.isIn(var4.getBlock())) {
         if (this.getRedstoneStrength(var1) > 0) {
            this.updateNeighbors(var2, var3);
         }

         super.onReplaced(var1, var2, var3, var4, var5);
      }
   }

   protected abstract int computeRedstoneStrength(Вг var1, цМ var2);

   @Override
   public 9Ы getShape(йщ var1, O0 var2, цМ var3, 弟н var4) {
      return this.getRedstoneStrength(var1) > 0 ? PRESSED_AABB : UNPRESSED_AABB;
   }

   protected abstract void playClickOffSound(西Б var1, цМ var2);

   protected void updateState(Вг var1, цМ var2, йщ var3, int var4) {
      int var5 = this.computeRedstoneStrength(var1, var2);
      boolean var6 = var4 > 0;
      boolean var7 = var5 > 0;
      if (var4 != var5) {
         йщ var8 = this.setRedstoneStrength(var3, var5);
         var1.setBlockState(var2, var8, 2);
         this.updateNeighbors(var1, var2);
         var1.markBlockRangeForRenderUpdate(var2, var3, var8);
      }

      if (!var7 && var6) {
         this.playClickOffSound(var1, var2);
      } else if (var7 && !var6) {
         this.playClickOnSound(var1, var2);
      }

      if (var7) {
         var1.getPendingBlockTicks().scheduleTick(new цМ(var2), this, this.getPoweredDuration());
      }
   }

   @Override
   public void onEntityCollision(йщ var1, Вг var2, цМ var3, ЪЮ var4) {
      if (!var2.isRemote) {
         int var5 = this.getRedstoneStrength(var1);
         if (var5 == 0) {
            this.updateState(var2, var3, var1, var5);
         }
      }
   }

   @Override
   public int getWeakPower(йщ var1, O0 var2, цМ var3, 弟l var4) {
      return this.getRedstoneStrength(var1);
   }

   protected void updateNeighbors(Вг var1, цМ var2) {
      var1.notifyNeighborsOfStateChange(var2, this);
      var1.notifyNeighborsOfStateChange(var2.down(), this);
   }

   protected abstract int getRedstoneStrength(йщ var1);

   @Override
   public boolean canProvidePower(йщ var1) {
      return true;
   }

   @Override
   public boolean canSpawnInBlock() {
      return true;
   }

   protected int getPoweredDuration() {
      return 20;
   }

   protected abstract void playClickOnSound(西Б var1, цМ var2);

   @Override
   public boolean isValidPosition(йщ var1, да var2, цМ var3) {
      цМ var4 = var3.down();
      return hasSolidSideOnTop(var2, var4) || hasEnoughSolidSide(var2, var4, 弟l.UP);
   }
}
