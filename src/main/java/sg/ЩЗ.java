package sg;

import java.util.Random;

public abstract class ЩЗ extends Лм implements Ж弟 {
   弟l growthDirection;
   9Ы shape;
   boolean breaksInWater;

   protected abstract 必х getTopPlantBlock();

   protected ЩЗ(щя$ф var1, 弟l var2, 9Ы var3, boolean var4) {
      super(var1);
      this.growthDirection = var2;
      this.shape = var3;
      this.breaksInWater = var4;
   }

   protected abstract Лм getBodyPlantBlock();

   @Override
   public йщ getStateForPlacement(Рм var1) {
      йщ var2 = var1.getWorld().getBlockState(var1.getPos().offset(this.growthDirection));
      return !var2.isIn(this.getTopPlantBlock()) && !var2.isIn(this.getBodyPlantBlock())
         ? this.grow(var1.getWorld())
         : this.getBodyPlantBlock().getDefaultState();
   }

   @Override
   public void tick(йщ var1, Oм var2, цМ var3, Random var4) {
      if (!var1.isValidPosition(var2, var3)) {
         var2.destroyBlock(var3, true);
      }
   }

   @Override
   public 9Ы getShape(йщ var1, O0 var2, цМ var3, 弟н var4) {
      return this.shape;
   }

   protected boolean canGrowOn(Лм var1) {
      return true;
   }

   @Override
   public boolean isValidPosition(йщ var1, да var2, цМ var3) {
      цМ var4 = var3.offset(this.growthDirection.getOpposite());
      йщ var5 = var2.getBlockState(var4);
      Лм var6 = var5.getBlock();
      return !this.canGrowOn(var6)
         ? false
         : var6 == this.getTopPlantBlock() || var6 == this.getBodyPlantBlock() || var5.isSolidSide(var2, var4, this.growthDirection);
   }

   public йщ grow(西Б var1) {
      return this.getDefaultState();
   }
}
