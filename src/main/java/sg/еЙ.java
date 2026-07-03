package sg;

import java.util.Random;

public class еЙ extends Дб implements Ж弟 {
   Random random;

   @Override
   public ащ onItemRightClick(Вг var1, М3 var2, ф var3) {
      var1.playSound(
         (М3)null, var2.getPosX(), var2.getPosY(), var2.getPosZ(), фы.ENTITY_SPLASH_POTION_THROW, А衣.PLAYERS, 0.5F, 0.4F / (random.nextFloat() * 0.4F + 0.8F)
      );
      return super.onItemRightClick(var1, var2, var3);
   }

   public еЙ(ф9$西 var1) {
      super(var1);
   }
}
