package sg;

class 2Х extends лщ implements мж {
   @Override
   protected мЕ dispenseStack(ь_ var1, мЕ var2) {
      Oм var3 = var1.getWorld();
      цМ var4 = var1.getBlockPos().offset((弟l)var1.getBlockState().get(О.FACING));
      рэ var5 = new рэ(var3, (double)var4.getX() + 0.5, (double)var4.getY(), (double)var4.getZ() + 0.5, (ск)null);
      var3.addEntity(var5);
      var3.playSound((М3)null, var5.getPosX(), var5.getPosY(), var5.getPosZ(), фы.ENTITY_TNT_PRIMED, А衣.BLOCKS, 1.0F, 1.0F);
      var2.shrink(1);
      return var2;
   }
}
