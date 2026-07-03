package sg;

import java.util.Random;

public class О弟 extends Йк implements Ж弟, Ж0 {
   static тФ BEETROOT_AGE;
   static 9Ы[] SHAPE;

   public О弟(щя$ф var1) {
      super(var1);
   }

   @Override
   public тФ getAgeProperty() {
      return BEETROOT_AGE;
   }

   @Override
   public void randomTick(йщ var1, Oм var2, цМ var3, Random var4) {
      if (var4.nextInt(3) != 0) {
         super.randomTick(var1, var2, var3, var4);
      }
   }

   @Override
   protected Ж弟 getSeedsItem() {
      return оТ.BEETROOT_SEEDS;
   }

   @Override
   public 9Ы getShape(йщ var1, O0 var2, цМ var3, 弟н var4) {
      return SHAPE[var1.get(this.getAgeProperty())];
   }

   public static void Iщ() {
      BEETROOT_AGE = Бм.AGE_0_3;
      SHAPE = new 9Ы[]{
         Лм.makeCuboidShape(0.0, 0.0, 0.0, 16.0, 2.0, 16.0),
         Лм.makeCuboidShape(0.0, 0.0, 0.0, 16.0, 4.0, 16.0),
         Лм.makeCuboidShape(0.0, 0.0, 0.0, 16.0, 6.0, 16.0),
         Лм.makeCuboidShape(0.0, 0.0, 0.0, 16.0, 8.0, 16.0)
      };
   }

   @Override
   public int getMaxAge() {
      return 3;
   }

   @Override
   protected void fillStateContainer(4ч$ф var1) {
      var1.add(BEETROOT_AGE);
   }

   @Override
   protected int getBonemealAgeIncrease(Вг var1) {
      return super.getBonemealAgeIncrease(var1) / 3;
   }
}
