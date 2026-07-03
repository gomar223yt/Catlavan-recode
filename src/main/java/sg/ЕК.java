package sg;

import java.util.Random;

public class ЕК extends Лм implements Ж弟 {
   public void onEndFalling(Вг var1, цМ var2, йщ var3, йщ var4, ЗК var5) {
   }

   @Override
   public void onBlockAdded(йщ var1, Вг var2, цМ var3, йщ var4, boolean var5) {
      var2.getPendingBlockTicks().scheduleTick(var3, this, this.getFallDelay());
   }

   @Override
   public void animateTick(йщ var1, Вг var2, цМ var3, Random var4) {
      if (var4.nextInt(16) == 0) {
         цМ var5 = var3.down();
         if (canFallThrough(var2.getBlockState(var5))) {
            double var6 = (double)var3.getX() + var4.nextDouble();
            double var8 = (double)var3.getY() - 0.05;
            double var10 = (double)var3.getZ() + var4.nextDouble();
            var2.addParticle(new ыП(ъН.FALLING_DUST, var1), var6, var8, var10, 0.0, 0.0, 0.0);
         }
      }
   }

   public int getDustColor(йщ var1, O0 var2, цМ var3) {
      return -16777216;
   }

   @Override
   public йщ updatePostPlacement(йщ var1, 弟l var2, йщ var3, 西Б var4, цМ var5, цМ var6) {
      var4.getPendingBlockTicks().scheduleTick(var5, this, this.getFallDelay());
      return super.updatePostPlacement(var1, var2, var3, var4, var5, var6);
   }

   public void onBroken(Вг var1, цМ var2, ЗК var3) {
   }

   public ЕК(щя$ф var1) {
      super(var1);
   }

   protected int getFallDelay() {
      return 2;
   }

   public static boolean canFallThrough(йщ var0) {
      щЩ var1 = var0.getMaterial();
      return var0.isAir() || var0.isIn(Еи.FIRE) || var1.isLiquid() || var1.isReplaceable();
   }

   protected void onStartFalling(ЗК var1) {
   }

   @Override
   public void tick(йщ var1, Oм var2, цМ var3, Random var4) {
      if (canFallThrough(var2.getBlockState(var3.down())) && var3.getY() >= 0) {
         ЗК var5 = new ЗК(var2, (double)var3.getX() + 0.5, (double)var3.getY(), (double)var3.getZ() + 0.5, var2.getBlockState(var3));
         this.onStartFalling(var5);
         var2.addEntity(var5);
      }
   }
}
