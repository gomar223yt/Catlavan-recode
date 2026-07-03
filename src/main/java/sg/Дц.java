package sg;

import java.util.Random;

public class Дц extends тЛ implements Ж弟 {
   static тФ AGE;
   4ч stateContainer;
   9Ы[] SHAPES;

   @Override
   public void randomTick(йщ var1, Oм var2, цМ var3, Random var4) {
      int var5 = (Integer)var1.get(AGE);
      if (var5 < 3 && var4.nextInt(10) == 0) {
         var1 = (йщ)var1.with(AGE, Integer.valueOf(var5 + 1));
         var2.setBlockState(var3, var1, 2);
      }
   }

   @Override
   public boolean ticksRandomly(йщ var1) {
      return (Integer)var1.get(AGE) < 3;
   }

   @Override
   protected boolean isValidGround(йщ var1, O0 var2, цМ var3) {
      return var1.isIn(Рщ.SOUL_SAND);
   }

   protected Дц(щя$ф var1) {
      super(var1);
      this.setDefaultState((йщ)((йщ)this.stateContainer.getBaseState()).with(AGE, Integer.valueOf(0)));
   }

   @Override
   protected void fillStateContainer(4ч$ф var1) {
      var1.add(AGE);
   }

   public static void хч() {
      AGE = Бм.AGE_0_3;
      SHAPES = new 9Ы[]{
         Лм.makeCuboidShape(0.0, 0.0, 0.0, 16.0, 5.0, 16.0),
         Лм.makeCuboidShape(0.0, 0.0, 0.0, 16.0, 8.0, 16.0),
         Лм.makeCuboidShape(0.0, 0.0, 0.0, 16.0, 11.0, 16.0),
         Лм.makeCuboidShape(0.0, 0.0, 0.0, 16.0, 14.0, 16.0)
      };
   }

   @Override
   public 9Ы getShape(йщ var1, O0 var2, цМ var3, 弟н var4) {
      return SHAPES[var1.get(AGE)];
   }

   @Override
   public мЕ getItem(O0 var1, цМ var2, йщ var3) {
      return new мЕ(оТ.NETHER_WART);
   }
}
