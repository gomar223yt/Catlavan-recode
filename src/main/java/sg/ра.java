package sg;

import java.util.Random;

public class ра extends Лм implements Ж弟 {
   protected ра(щя$ф var1) {
      super(var1);
   }

   @Override
   public void onBlockAdded(йщ var1, Вг var2, цМ var3, йщ var4, boolean var5) {
      if (var2.getDimensionType().isUltrawarm()) {
         var2.setBlockState(var3, Рщ.SPONGE.getDefaultState(), 3);
         var2.playEvent(2009, var3, 0);
         var2.playSound((М3)null, var3, фы.BLOCK_FIRE_EXTINGUISH, А衣.BLOCKS, 1.0F, (1.0F + var2.getRandom().nextFloat() * 0.2F) * 0.7F);
      }
   }

   @Override
   public void animateTick(йщ var1, Вг var2, цМ var3, Random var4) {
      弟l var5 = 弟l.getRandomDirection(var4);
      if (var5 != 弟l.UP) {
         цМ var6 = var3.offset(var5);
         йщ var7 = var2.getBlockState(var6);
         if (!var1.isSolid() || !var7.isSolidSide(var2, var6, var5.getOpposite())) {
            double var8 = (double)var3.getX();
            double var10 = (double)var3.getY();
            double var12 = (double)var3.getZ();
            if (var5 == 弟l.DOWN) {
               var10 -= 0.05;
               var8 += var4.nextDouble();
               var12 += var4.nextDouble();
            } else {
               var10 += var4.nextDouble() * 0.8;
               if (var5.getAxis() == 弟l$ы.X) {
                  var12 += var4.nextDouble();
                  if (var5 == 弟l.EAST) {
                     var8++;
                  } else {
                     var8 += 0.05;
                  }
               } else {
                  var8 += var4.nextDouble();
                  if (var5 == 弟l.SOUTH) {
                     var12++;
                  } else {
                     var12 += 0.05;
                  }
               }
            }

            var2.addParticle(ъН.DRIPPING_WATER, var8, var10, var12, 0.0, 0.0, 0.0);
         }
      }
   }
}
