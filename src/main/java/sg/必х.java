package sg;

import java.util.Random;

public abstract class 必х extends ЩЗ implements Ж弟, Ж0 {
   double growthChance;
   4ч stateContainer;
   static тФ AGE;
   弟l growthDirection;
   boolean breaksInWater;

   protected 必х(щя$ф var1, 弟l var2, 9Ы var3, boolean var4, double var5) {
      super(var1, var2, var3, var4);
      this.growthChance = var5;
      this.setDefaultState((йщ)((йщ)this.stateContainer.getBaseState()).with(AGE, Integer.valueOf(0)));
   }

   @Override
   public йщ updatePostPlacement(йщ var1, 弟l var2, йщ var3, 西Б var4, цМ var5, цМ var6) {
      if (var2 == this.growthDirection.getOpposite() && !var1.isValidPosition(var4, var5)) {
         var4.getPendingBlockTicks().scheduleTick(var5, this, 1);
      }

      if (var2 != this.growthDirection || !var3.isIn(this) && !var3.isIn(this.getBodyPlantBlock())) {
         if (this.breaksInWater) {
            var4.getPendingFluidTicks().scheduleTick(var5, яЙ.WATER, яЙ.WATER.getTickRate(var4));
         }

         return super.updatePostPlacement(var1, var2, var3, var4, var5, var6);
      } else {
         return this.getBodyPlantBlock().getDefaultState();
      }
   }

   @Override
   public boolean canUseBonemeal(Вг var1, Random var2, цМ var3, йщ var4) {
      return true;
   }

   @Override
   public boolean ticksRandomly(йщ var1) {
      return (Integer)var1.get(AGE) < 25;
   }

   @Override
   protected void fillStateContainer(4ч$ф var1) {
      var1.add(AGE);
   }

   public static void Эй() {
      AGE = Бм.AGE_0_25;
   }

   @Override
   protected 必х getTopPlantBlock() {
      return this;
   }

   protected abstract int getGrowthAmount(Random var1);

   @Override
   public boolean canGrow(O0 var1, цМ var2, йщ var3, boolean var4) {
      return this.canGrowIn(var1.getBlockState(var2.offset(this.growthDirection)));
   }

   protected abstract boolean canGrowIn(йщ var1);

   @Override
   public йщ grow(西Б var1) {
      return (йщ)this.getDefaultState().with(AGE, Integer.valueOf(var1.getRandom().nextInt(25)));
   }

   @Override
   public void grow(Oм var1, Random var2, цМ var3, йщ var4) {
      цМ var5 = var3.offset(this.growthDirection);
      int var6 = Math.min((Integer)var4.get(AGE) + 1, 25);
      int var7 = this.getGrowthAmount(var2);

      for (int var8 = 0; var8 < var7 && this.canGrowIn(var1.getBlockState(var5)); var8++) {
         var1.setBlockState(var5, (йщ)var4.with(AGE, Integer.valueOf(var6)));
         var5 = var5.offset(this.growthDirection);
         var6 = Math.min(var6 + 1, 25);
      }
   }

   @Override
   public void randomTick(йщ var1, Oм var2, цМ var3, Random var4) {
      if ((Integer)var1.get(AGE) < 25 && var4.nextDouble() < this.growthChance) {
         цМ var5 = var3.offset(this.growthDirection);
         if (this.canGrowIn(var2.getBlockState(var5))) {
            var2.setBlockState(var5, (йщ)var1.func_235896_a_(AGE));
         }
      }
   }
}
