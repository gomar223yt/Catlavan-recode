package sg;

public abstract class НЮ extends лщ implements мж {
   @Override
   protected void playDispenseSound(ь_ var1) {
      var1.getWorld().playEvent(1002, var1.getBlockPos(), 0);
   }

   protected abstract Щ7 getProjectileEntity(Вг var1, зВ var2, мЕ var3);

   protected float getProjectileVelocity() {
      return 1.1F;
   }

   protected float getProjectileInaccuracy() {
      return 6.0F;
   }

   @Override
   public мЕ dispenseStack(ь_ var1, мЕ var2) {
      Oм var3 = var1.getWorld();
      зВ var4 = О.getDispensePosition(var1);
      弟l var5 = (弟l)var1.getBlockState().get(О.FACING);
      Щ7 var6 = this.getProjectileEntity(var3, var4, var2);
      var6.shoot(
         (double)var5.getXOffset(),
         (double)((float)var5.getYOffset() + 0.1F),
         (double)var5.getZOffset(),
         this.getProjectileVelocity(),
         this.getProjectileInaccuracy()
      );
      var3.addEntity(var6);
      var2.shrink(1);
      return var2;
   }
}
