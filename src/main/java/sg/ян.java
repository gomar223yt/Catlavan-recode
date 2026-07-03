package sg;

import java.util.Random;

public class ян extends Лм implements Ж弟 {
   public ян(щя$ф var1) {
      super(var1);
   }

   @Override
   public void animateTick(йщ var1, Вг var2, цМ var3, Random var4) {
      if (var4.nextInt(5) == 0) {
         弟l var5 = 弟l.getRandomDirection(var4);
         if (var5 != 弟l.UP) {
            цМ var6 = var3.offset(var5);
            йщ var7 = var2.getBlockState(var6);
            if (!var1.isSolid() || !var7.isSolidSide(var2, var6, var5.getOpposite())) {
               double var8 = var5.getXOffset() == 0 ? var4.nextDouble() : 0.5 + (double)var5.getXOffset() * 0.6;
               double var10 = var5.getYOffset() == 0 ? var4.nextDouble() : 0.5 + (double)var5.getYOffset() * 0.6;
               double var12 = var5.getZOffset() == 0 ? var4.nextDouble() : 0.5 + (double)var5.getZOffset() * 0.6;
               var2.addParticle(ъН.DRIPPING_OBSIDIAN_TEAR, (double)var3.getX() + var8, (double)var3.getY() + var10, (double)var3.getZ() + var12, 0.0, 0.0, 0.0);
            }
         }
      }
   }
}
