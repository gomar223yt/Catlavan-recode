package sg;

import java.util.Random;

public class дO extends 必х implements Ж弟, Ж0 {
   static 9Ы SHAPE;

   @Override
   protected boolean canGrowIn(йщ var1) {
      return ъь.isAir(var1);
   }

   public дO(щя$ф var1) {
      super(var1, 弟l.UP, SHAPE, false, 0.1);
   }

   public static void _а/* $VF was: 8а*/() {
      SHAPE = Лм.makeCuboidShape(4.0, 0.0, 4.0, 12.0, 15.0, 12.0);
   }

   @Override
   protected Лм getBodyPlantBlock() {
      return Рщ.TWISTING_VINES_PLANT;
   }

   @Override
   protected int getGrowthAmount(Random var1) {
      return ъь.getGrowthAmount(var1);
   }
}
