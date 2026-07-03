package sg;

import java.util.Random;

public abstract class 2Ж extends рЬ implements Ж弟 {
   ъо POWERED;
   ОП HORIZONTAL_FACING;
   static 9Ы SHAPE;

   protected void updateState(Вг var1, цМ var2, йщ var3) {
      if (!this.isLocked(var1, var2, var3)) {
         boolean var4 = (Boolean)var3.get(POWERED);
         boolean var5 = this.shouldBePowered(var1, var2, var3);
         if (var4 != var5 && !var1.getPendingBlockTicks().isTickPending(var2, this)) {
            7я var6 = 7я.HIGH;
            if (this.isFacingTowardsRepeater(var1, var2, var3)) {
               var6 = 7я.EXTREMELY_HIGH;
            } else if (var4) {
               var6 = 7я.VERY_HIGH;
            }

            var1.getPendingBlockTicks().scheduleTick(var2, this, this.getDelay(var3), var6);
         }
      }
   }

   protected int calculateInputStrength(Вг var1, цМ var2, йщ var3) {
      弟l var4 = (弟l)var3.get(HORIZONTAL_FACING);
      цМ var5 = var2.offset(var4);
      int var6 = var1.getRedstonePower(var5, var4);
      if (var6 >= 15) {
         return var6;
      } else {
         йщ var7 = var1.getBlockState(var5);
         return Math.max(var6, var7.isIn(Рщ.REDSTONE_WIRE) ? (Integer)var7.get(уФ.POWER) : 0);
      }
   }

   @Override
   public int getStrongPower(йщ var1, O0 var2, цМ var3, 弟l var4) {
      return var1.getWeakPower(var2, var3, var4);
   }

   public boolean isLocked(да var1, цМ var2, йщ var3) {
      return false;
   }

   @Override
   public йщ getStateForPlacement(Рм var1) {
      return (йщ)this.getDefaultState().with(HORIZONTAL_FACING, var1.getPlacementHorizontalFacing().getOpposite());
   }

   public static void Ил() {
      SHAPE = Лм.makeCuboidShape(0.0, 0.0, 0.0, 16.0, 2.0, 16.0);
      POWERED = Бм.POWERED;
   }

   @Override
   public void onBlockPlacedBy(Вг var1, цМ var2, йщ var3, ск var4, мЕ var5) {
      if (this.shouldBePowered(var1, var2, var3)) {
         var1.getPendingBlockTicks().scheduleTick(var2, this, 1);
      }
   }

   @Override
   public void neighborChanged(йщ var1, Вг var2, цМ var3, Лм var4, цМ var5, boolean var6) {
      if (var1.isValidPosition(var2, var3)) {
         this.updateState(var2, var3, var1);
      } else {
         ев var7 = this.isTileEntityProvider() ? var2.getTileEntity(var3) : null;
         spawnDrops(var1, var2, var3, var7);
         var2.removeBlock(var3, false);

         for (弟l var11 : 弟l.values()) {
            var2.notifyNeighborsOfStateChange(var3.offset(var11), this);
         }
      }
   }

   @Override
   public void onBlockAdded(йщ var1, Вг var2, цМ var3, йщ var4, boolean var5) {
      this.notifyNeighbors(var2, var3, var1);
   }

   protected int getActiveSignal(O0 var1, цМ var2, йщ var3) {
      return 15;
   }

   public static boolean isDiode(йщ var0) {
      return var0.getBlock() instanceof 2Ж;
   }

   protected abstract int getDelay(йщ var1);

   @Override
   public 9Ы getShape(йщ var1, O0 var2, цМ var3, 弟н var4) {
      return SHAPE;
   }

   protected int getPowerOnSides(да var1, цМ var2, йщ var3) {
      弟l var4 = (弟l)var3.get(HORIZONTAL_FACING);
      弟l var5 = var4.rotateY();
      弟l var6 = var4.rotateYCCW();
      return Math.max(this.getPowerOnSide(var1, var2.offset(var5), var5), this.getPowerOnSide(var1, var2.offset(var6), var6));
   }

   protected boolean shouldBePowered(Вг var1, цМ var2, йщ var3) {
      return this.calculateInputStrength(var1, var2, var3) > 0;
   }

   @Override
   public boolean isValidPosition(йщ var1, да var2, цМ var3) {
      return hasSolidSideOnTop(var2, var3.down());
   }

   @Override
   public void onReplaced(йщ var1, Вг var2, цМ var3, йщ var4, boolean var5) {
      if (!var5 && !var1.isIn(var4.getBlock())) {
         super.onReplaced(var1, var2, var3, var4, var5);
         this.notifyNeighbors(var2, var3, var1);
      }
   }

   protected void notifyNeighbors(Вг var1, цМ var2, йщ var3) {
      弟l var4 = (弟l)var3.get(HORIZONTAL_FACING);
      цМ var5 = var2.offset(var4.getOpposite());
      var1.neighborChanged(var5, this, var2);
      var1.notifyNeighborsOfStateExcept(var5, this, var4);
   }

   @Override
   public boolean canProvidePower(йщ var1) {
      return true;
   }

   protected boolean isAlternateInput(йщ var1) {
      return var1.canProvidePower();
   }

   @Override
   public int getWeakPower(йщ var1, O0 var2, цМ var3, 弟l var4) {
      if (!(Boolean)var1.get(POWERED)) {
         return 0;
      } else {
         return var1.get(HORIZONTAL_FACING) == var4 ? this.getActiveSignal(var2, var3, var1) : 0;
      }
   }

   @Override
   public void tick(йщ var1, Oм var2, цМ var3, Random var4) {
      if (!this.isLocked(var2, var3, var1)) {
         boolean var5 = (Boolean)var1.get(POWERED);
         boolean var6 = this.shouldBePowered(var2, var3, var1);
         if (var5 && !var6) {
            var2.setBlockState(var3, (йщ)var1.with(POWERED, Boolean.valueOf(false)), 2);
         } else if (!var5) {
            var2.setBlockState(var3, (йщ)var1.with(POWERED, Boolean.valueOf(true)), 2);
            if (!var6) {
               var2.getPendingBlockTicks().scheduleTick(var3, this, this.getDelay(var1), 7я.VERY_HIGH);
            }
         }
      }
   }

   protected int getPowerOnSide(да var1, цМ var2, 弟l var3) {
      йщ var4 = var1.getBlockState(var2);
      if (this.isAlternateInput(var4)) {
         if (var4.isIn(Рщ.REDSTONE_BLOCK)) {
            return 15;
         } else {
            return var4.isIn(Рщ.REDSTONE_WIRE) ? (Integer)var4.get(уФ.POWER) : var1.getStrongPower(var2, var3);
         }
      } else {
         return 0;
      }
   }

   protected _Ж/* $VF was: 2Ж*/(щя$ф var1) {
      super(var1);
   }

   public boolean isFacingTowardsRepeater(O0 var1, цМ var2, йщ var3) {
      弟l var4 = ((弟l)var3.get(HORIZONTAL_FACING)).getOpposite();
      йщ var5 = var1.getBlockState(var2.offset(var4));
      return isDiode(var5) && var5.get(HORIZONTAL_FACING) != var4;
   }
}
