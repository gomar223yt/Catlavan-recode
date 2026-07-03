package sg;

import java.util.Random;

public class ОН extends тЛ implements Ж弟, Ж0, Оз {
   9Ы SHAPE;

   public static void _衣х/* $VF was: 2衣х*/() {
      SHAPE = Лм.makeCuboidShape(2.0, 0.0, 2.0, 14.0, 12.0, 14.0);
   }

   @Override
   protected boolean isValidGround(йщ var1, O0 var2, цМ var3) {
      return var1.isSolidSide(var2, var3, 弟l.UP) && !var1.isIn(Рщ.MAGMA_BLOCK);
   }

   @Override
   public boolean canContainFluid(O0 var1, цМ var2, йщ var3, Хц var4) {
      return false;
   }

   @Override
   public йщ updatePostPlacement(йщ var1, 弟l var2, йщ var3, 西Б var4, цМ var5, цМ var6) {
      йщ var7 = super.updatePostPlacement(var1, var2, var3, var4, var5, var6);
      if (!var7.isAir()) {
         var4.getPendingFluidTicks().scheduleTick(var5, яЙ.WATER, яЙ.WATER.getTickRate(var4));
      }

      return var7;
   }

   @Override
   public йщ getStateForPlacement(Рм var1) {
      Сй var2 = var1.getWorld().getFluidState(var1.getPos());
      return var2.isTagged(оI.WATER) && var2.getLevel() == 8 ? super.getStateForPlacement(var1) : null;
   }

   @Override
   public void grow(Oм var1, Random var2, цМ var3, йщ var4) {
      йщ var5 = Рщ.TALL_SEAGRASS.getDefaultState();
      йщ var6 = (йщ)var5.with(ъ弟.HALF, Ч_.UPPER);
      цМ var7 = var3.up();
      if (var1.getBlockState(var7).isIn(Рщ.WATER)) {
         var1.setBlockState(var3, var5, 2);
         var1.setBlockState(var7, var6, 2);
      }
   }

   @Override
   public boolean canGrow(O0 var1, цМ var2, йщ var3, boolean var4) {
      return true;
   }

   @Override
   public boolean canUseBonemeal(Вг var1, Random var2, цМ var3, йщ var4) {
      return true;
   }

   protected ОН(щя$ф var1) {
      super(var1);
   }

   @Override
   public 9Ы getShape(йщ var1, O0 var2, цМ var3, 弟н var4) {
      return SHAPE;
   }

   @Override
   public Сй getFluidState(йщ var1) {
      return яЙ.WATER.getStillFluidState(false);
   }

   @Override
   public boolean receiveFluid(西Б var1, цМ var2, йщ var3, Сй var4) {
      return false;
   }
}
