package sg;

public class лщ implements мж {
   protected мЕ dispenseStack(ь_ var1, мЕ var2) {
      弟l var3 = (弟l)var1.getBlockState().get(О.FACING);
      зВ var4 = О.getDispensePosition(var1);
      мЕ var5 = var2.split(1);
      doDispense(var1.getWorld(), var5, 6, var3, var4);
      return var2;
   }

   @Override
   public final мЕ dispense(ь_ var1, мЕ var2) {
      мЕ var3 = this.dispenseStack(var1, var2);
      this.playDispenseSound(var1);
      this.spawnDispenseParticles(var1, (弟l)var1.getBlockState().get(О.FACING));
      return var3;
   }

   public static void doDispense(Вг var0, мЕ var1, int var2, 弟l var3, зВ var4) {
      double var5 = var4.getX();
      double var7 = var4.getY();
      double var9 = var4.getZ();
      if (var3.getAxis() == 弟l$ы.Y) {
         var7 -= 0.125;
      } else {
         var7 -= 0.15625;
      }

      нр var11 = new нр(var0, var5, var7, var9, var1);
      double var12 = var0.rand.nextDouble() * 0.1 + 0.2;
      var11.setMotion(
         var0.rand.nextGaussian() * 0.0075F * (double)var2 + (double)var3.getXOffset() * var12,
         var0.rand.nextGaussian() * 0.0075F * (double)var2 + 0.2F,
         var0.rand.nextGaussian() * 0.0075F * (double)var2 + (double)var3.getZOffset() * var12
      );
      var0.addEntity(var11);
   }

   protected void spawnDispenseParticles(ь_ var1, 弟l var2) {
      var1.getWorld().playEvent(2000, var1.getBlockPos(), var2.getIndex());
   }

   protected void playDispenseSound(ь_ var1) {
      var1.getWorld().playEvent(1000, var1.getBlockPos(), 0);
   }
}
