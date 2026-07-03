package sg;

public class ос extends лщ implements мж {
   лщ dispenseItemBehaviour = new лщ();
   Ь8 type;

   @Override
   public мЕ dispenseStack(ь_ var1, мЕ var2) {
      弟l var3 = (弟l)var1.getBlockState().get(О.FACING);
      Oм var4 = var1.getWorld();
      double var5 = var1.getX() + (double)((float)var3.getXOffset() * 1.125F);
      double var7 = var1.getY() + (double)((float)var3.getYOffset() * 1.125F);
      double var9 = var1.getZ() + (double)((float)var3.getZOffset() * 1.125F);
      цМ var11 = var1.getBlockPos().offset(var3);
      double var12;
      if (var4.getFluidState(var11).isTagged(оI.WATER)) {
         var12 = 1.0;
      } else {
         if (!var4.getBlockState(var11).isAir() || !var4.getFluidState(var11.down()).isTagged(оI.WATER)) {
            return this.dispenseItemBehaviour.dispense(var1, var2);
         }

         var12 = 0.0;
      }

      ьТ var14 = new ьТ(var4, var5, var7 + var12, var9);
      var14.setBoatType(this.type);
      var14.rotationYaw = var3.getHorizontalAngle();
      var4.addEntity(var14);
      var2.shrink(1);
      return var2;
   }

   @Override
   protected void playDispenseSound(ь_ var1) {
      var1.getWorld().playEvent(1000, var1.getBlockPos(), 0);
   }

   public ос(Ь8 var1) {
      this.type = var1;
   }
}
