package sg;

import java.util.Optional;
import java.util.Random;

public abstract class ял extends ЩЗ implements Ж弟, Ж0 {
   弟l growthDirection;
   boolean breaksInWater;

   protected ял(щя$ф var1, 弟l var2, 9Ы var3, boolean var4) {
      super(var1, var2, var3, var4);
   }

   @Override
   public мЕ getItem(O0 var1, цМ var2, йщ var3) {
      return new мЕ(this.getTopPlantBlock());
   }

   @Override
   protected Лм getBodyPlantBlock() {
      return this;
   }

   @Override
   public boolean isReplaceable(йщ var1, Рм var2) {
      boolean var3 = super.isReplaceable(var1, var2);
      return var3 && var2.getItem().getItem() == this.getTopPlantBlock().asItem() ? false : var3;
   }

   @Override
   public void grow(Oм var1, Random var2, цМ var3, йщ var4) {
      Optional var5 = this.nextGrowPosition(var1, var3, var4);
      if (var5.isPresent()) {
         йщ var6 = var1.getBlockState((цМ)var5.get());
         ((必х)var6.getBlock()).grow(var1, var2, (цМ)var5.get(), var6);
      }
   }

   @Override
   public boolean canUseBonemeal(Вг var1, Random var2, цМ var3, йщ var4) {
      return true;
   }

   @Override
   public йщ updatePostPlacement(йщ var1, 弟l var2, йщ var3, 西Б var4, цМ var5, цМ var6) {
      if (var2 == this.growthDirection.getOpposite() && !var1.isValidPosition(var4, var5)) {
         var4.getPendingBlockTicks().scheduleTick(var5, this, 1);
      }

      必х var7 = this.getTopPlantBlock();
      if (var2 == this.growthDirection) {
         Лм var8 = var3.getBlock();
         if (var8 != this && var8 != var7) {
            return var7.grow(var4);
         }
      }

      if (this.breaksInWater) {
         var4.getPendingFluidTicks().scheduleTick(var5, яЙ.WATER, яЙ.WATER.getTickRate(var4));
      }

      return super.updatePostPlacement(var1, var2, var3, var4, var5, var6);
   }

   @Override
   public boolean canGrow(O0 var1, цМ var2, йщ var3, boolean var4) {
      Optional var5 = this.nextGrowPosition(var1, var2, var3);
      return var5.isPresent() && this.getTopPlantBlock().canGrowIn(var1.getBlockState(((цМ)var5.get()).offset(this.growthDirection)));
   }

   private Optional nextGrowPosition(O0 var1, цМ var2, йщ var3) {
      цМ var4 = var2;

      Лм var5;
      do {
         var4 = var4.offset(this.growthDirection);
         var5 = var1.getBlockState(var4).getBlock();
      } while (var5 == var3.getBlock());

      return var5 == this.getTopPlantBlock() ? Optional.of(var4) : Optional.empty();
   }
}
