package sg;

import java.util.Random;

public class 8н extends еЭ implements Ж弟, 6ь, Оз, 4l {
   Лм deadBlock;
   ъо WATERLOGGED;
   ОП FACING;

   protected _н/* $VF was: 8н*/(Лм var1, щя$ф var2) {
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
         var2.setBlockState(var3, (йщ)((йщ)this.deadBlock.getDefaultState().with(WATERLOGGED, Boolean.valueOf(false))).with(FACING, (弟l)var1.get(FACING)), 2);
      }
   }

   @Override
   public йщ updatePostPlacement(йщ var1, 弟l var2, йщ var3, 西Б var4, цМ var5, цМ var6) {
      if (var2.getOpposite() == var1.get(FACING) && !var1.isValidPosition(var4, var5)) {
         return Рщ.AIR.getDefaultState();
      } else {
         if ((Boolean)var1.get(WATERLOGGED)) {
            var4.getPendingFluidTicks().scheduleTick(var5, яЙ.WATER, яЙ.WATER.getTickRate(var4));
         }

         this.updateIfDry(var1, var4, var5);
         return super.updatePostPlacement(var1, var2, var3, var4, var5, var6);
      }
   }
}
