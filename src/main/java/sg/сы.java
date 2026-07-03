package sg;

class сы extends Ы衣 implements мж {
   @Override
   protected мЕ dispenseStack(ь_ var1, мЕ var2) {
      Oм var3 = var1.getWorld();
      цМ var4 = var1.getBlockPos().offset((弟l)var1.getBlockState().get(О.FACING));
      хЧ var5 = (хЧ)Рщ.CARVED_PUMPKIN;
      if (var3.isAirBlock(var4) && var5.canDispenserPlace(var3, var4)) {
         if (!var3.isRemote) {
            var3.setBlockState(var4, var5.getDefaultState(), 3);
         }

         var2.shrink(1);
         this.setSuccessful(true);
      } else {
         this.setSuccessful(_Ь.func_226626_a_(var1, var2));
      }

      return var2;
   }
}
