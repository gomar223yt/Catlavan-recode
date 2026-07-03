package sg;

class ч5 extends лщ implements мж {
   лщ defaultBehaviour = new лщ();

   @Override
   public мЕ dispenseStack(ь_ var1, мЕ var2) {
      Кш var3 = (Кш)var2.getItem();
      цМ var4 = var1.getBlockPos().offset((弟l)var1.getBlockState().get(О.FACING));
      Oм var5 = var1.getWorld();
      if (var3.tryPlaceContainedLiquid((М3)null, var5, var4, (8衣)null)) {
         var3.onLiquidPlaced(var5, var2, var4);
         return new мЕ(оТ.BUCKET);
      } else {
         return this.defaultBehaviour.dispense(var1, var2);
      }
   }
}
