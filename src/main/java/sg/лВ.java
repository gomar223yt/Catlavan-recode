package sg;

import java.util.Random;

public class лВ extends 必х implements Ж弟, Ж0, Оз {
   static 9Ы SHAPE;

   protected лВ(щя$ф var1) {
      super(var1, 弟l.UP, SHAPE, true, 0.14);
   }

   @Override
   public boolean canContainFluid(O0 var1, цМ var2, йщ var3, Хц var4) {
      return false;
   }

   @Override
   protected Лм getBodyPlantBlock() {
      return Рщ.KELP_PLANT;
   }

   @Override
   protected boolean canGrowOn(Лм var1) {
      return var1 != Рщ.MAGMA_BLOCK;
   }

   @Override
   public Сй getFluidState(йщ var1) {
      return яЙ.WATER.getStillFluidState(false);
   }

   public static void вЩ() {
      SHAPE = Лм.makeCuboidShape(0.0, 0.0, 0.0, 16.0, 9.0, 16.0);
   }

   @Override
   public йщ getStateForPlacement(Рм var1) {
      Сй var2 = var1.getWorld().getFluidState(var1.getPos());
      return var2.isTagged(оI.WATER) && var2.getLevel() == 8 ? super.getStateForPlacement(var1) : null;
   }

   @Override
   public boolean receiveFluid(西Б var1, цМ var2, йщ var3, Сй var4) {
      return false;
   }

   @Override
   protected int getGrowthAmount(Random var1) {
      return 1;
   }

   @Override
   protected boolean canGrowIn(йщ var1) {
      return var1.isIn(Рщ.WATER);
   }
}
