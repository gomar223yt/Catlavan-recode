package sg;

class l0 extends лщ implements мж {
   @Override
   public мЕ dispenseStack(ь_ var1, мЕ var2) {
      弟l var3 = (弟l)var1.getBlockState().get(О.FACING);
      па var4 = new па(var1.getWorld(), var2, var1.getX(), var1.getY(), var1.getX(), true);
      мж.dispenseEntity(var1, var4, var3);
      var4.shoot((double)var3.getXOffset(), (double)var3.getYOffset(), (double)var3.getZOffset(), 0.5F, 1.0F);
      var1.getWorld().addEntity(var4);
      var2.shrink(1);
      return var2;
   }

   @Override
   protected void playDispenseSound(ь_ var1) {
      var1.getWorld().playEvent(1004, var1.getBlockPos(), 0);
   }
}
