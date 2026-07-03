package sg;

class цр extends лщ implements мж {
   @Override
   public мЕ dispenseStack(ь_ var1, мЕ var2) {
      弟l var3 = (弟l)var1.getBlockState().get(О.FACING);
      1Х var4 = ((6Х)var2.getItem()).getType(var2.getTag());
      var4.spawn(var1.getWorld(), var2, (М3)null, var1.getBlockPos().offset(var3), Ар.DISPENSER, var3 != 弟l.UP, false);
      var2.shrink(1);
      return var2;
   }
}
