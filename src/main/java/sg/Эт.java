package sg;

import java.util.Random;

public class Эт extends __ implements Ж弟 {
   public Эт(щя$ф var1) {
      super(var1);
   }

   @Override
   public void animateTick(йщ var1, Вг var2, цМ var3, Random var4) {
      super.animateTick(var1, var2, var3, var4);
      if (var4.nextInt(10) == 0) {
         var2.addParticle(
            ъН.MYCELIUM, (double)var3.getX() + var4.nextDouble(), (double)var3.getY() + 1.1, (double)var3.getZ() + var4.nextDouble(), 0.0, 0.0, 0.0
         );
      }
   }
}
