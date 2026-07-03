package sg;

class нН extends Ы衣 implements мж {
   @Override
   protected мЕ dispenseStack(ь_ var1, мЕ var2) {
      Oм var3 = var1.getWorld();
      this.setSuccessful(true);
      弟l var4 = (弟l)var1.getBlockState().get(О.FACING);
      цМ var5 = var1.getBlockPos().offset(var4);
      йщ var6 = var3.getBlockState(var5);
      if (ТК.canLightBlock(var3, var5, var4)) {
         var3.setBlockState(var5, ТК.getFireForPlacement(var3, var5));
      } else if (НВ.canBeLit(var6)) {
         var3.setBlockState(var5, (йщ)var6.with(Бм.LIT, Boolean.valueOf(true)));
      } else if (var6.getBlock() instanceof ИI) {
         ИI.explode(var3, var5);
         var3.removeBlock(var5, false);
      } else {
         this.setSuccessful(false);
      }

      if (this.isSuccessful() && var2.attemptDamageItem(1, var3.rand, (ГЕ)null)) {
         var2.setCount(0);
      }

      return var2;
   }
}
