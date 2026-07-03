package sg;

import java.util.Random;

public class 6В extends 必х implements Ж弟, Ж0 {
   static 9Ы SHAPE;

   public static void 必ц() {
      SHAPE = Лм.makeCuboidShape(4.0, 9.0, 4.0, 12.0, 16.0, 12.0);
   }

   @Override
   protected boolean canGrowIn(йщ var1) {
      return ъь.isAir(var1);
   }

   @Override
   protected Лм getBodyPlantBlock() {
      return Рщ.WEEPING_VINES_PLANT;
   }

   @Override
   protected int getGrowthAmount(Random var1) {
      return ъь.getGrowthAmount(var1);
   }

   public _В/* $VF was: 6В*/(щя$ф var1) {
      super(var1, 弟l.DOWN, SHAPE, false, 0.1);
   }
}
