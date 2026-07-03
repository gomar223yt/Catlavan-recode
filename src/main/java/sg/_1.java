package sg;

class _1 extends лщ implements мж {
   @Override
   public мЕ dispenseStack(ь_ var1, мЕ var2) {
      弟l var3 = (弟l)var1.getBlockState().get(О.FACING);
      цМ var4 = var1.getBlockPos().offset(var3);
      Oм var5 = var1.getWorld();
      诶ч var6 = new 诶ч(var5, (double)var4.getX() + 0.5, (double)var4.getY(), (double)var4.getZ() + 0.5);
      1Х.applyItemNBT(var5, (М3)null, var6, var2.getTag());
      var6.rotationYaw = var3.getHorizontalAngle();
      var5.addEntity(var6);
      var2.shrink(1);
      return var2;
   }
}
