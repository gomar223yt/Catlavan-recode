package sg;

import java.util.Random;

public class пШ extends lа implements Ж弟, 6ь, Оз, 4l {
   Лм deadBlock;
   ъо WATERLOGGED;

   protected пШ(Лм var1, щя$ф var2) {
      super(var2);
      this.deadBlock = var1;
   }

   @Override
   public void onBlockAdded(йщ var1, Вг var2, цМ var3, йщ var4, boolean var5) {
      this.updateIfDry(var1, var2, var3);
   }

   @Override
   public void tick(йщ var1, Oм var2, цМ var3, Random var4) {
      if (!isInWater(var1, var2, var3)) {
         var2.setBlockState(var3, (йщ)this.deadBlock.getDefaultState().with(WATERLOGGED, Boolean.valueOf(false)), 2);
      }
   }

   @Override
   public йщ updatePostPlacement(йщ var1, 弟l var2, йщ var3, 西Б var4, цМ var5, цМ var6) {
      if (var2 == 弟l.DOWN && !var1.isValidPosition(var4, var5)) {
         return Рщ.AIR.getDefaultState();
      } else {
         this.updateIfDry(var1, var4, var5);
         if ((Boolean)var1.get(WATERLOGGED)) {
            var4.getPendingFluidTicks().scheduleTick(var5, яЙ.WATER, яЙ.WATER.getTickRate(var4));
         }

         return super.updatePostPlacement(var1, var2, var3, var4, var5, var6);
      }
   }
}
