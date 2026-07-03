package sg;

class Хь extends Ы衣 implements мж {
   @Override
   protected мЕ dispenseStack(ь_ var1, мЕ var2) {
      this.setSuccessful(true);
      Oм var3 = var1.getWorld();
      цМ var4 = var1.getBlockPos().offset((弟l)var1.getBlockState().get(О.FACING));
      if (!3Е.applyBonemeal(var2, var3, var4) && !3Е.growSeagrass(var2, var3, var4, (弟l)null)) {
         this.setSuccessful(false);
      } else if (!var3.isRemote) {
         var3.playEvent(2005, var4, 0);
      }

      return var2;
   }
}
