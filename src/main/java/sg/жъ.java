package sg;

class жъ extends Ы衣 implements мж {
   @Override
   public мЕ dispenseStack(ь_ var1, мЕ var2) {
      弟l var3 = (弟l)var1.getBlockState().get(О.FACING);
      цМ var4 = var1.getBlockPos().offset(var3);
      Oм var5 = var1.getWorld();
      йщ var6 = var5.getBlockState(var4);
      this.setSuccessful(true);
      if (var6.isIn(Рщ.RESPAWN_ANCHOR)) {
         if ((Integer)var6.get(БН.CHARGES) != 4) {
            БН.chargeAnchor(var5, var4, var6);
            var2.shrink(1);
         } else {
            this.setSuccessful(false);
         }

         return var2;
      } else {
         return super.dispenseStack(var1, var2);
      }
   }
}
