package sg;

class м西 extends лщ implements мж {
   лщ behaviourDefaultDispenseItem = new лщ();

   @Override
   protected void playDispenseSound(ь_ var1) {
      var1.getWorld().playEvent(1000, var1.getBlockPos(), 0);
   }

   @Override
   public мЕ dispenseStack(ь_ var1, мЕ var2) {
      弟l var3 = (弟l)var1.getBlockState().get(О.FACING);
      Oм var4 = var1.getWorld();
      double var5 = var1.getX() + (double)var3.getXOffset() * 1.125;
      double var7 = Math.floor(var1.getY()) + (double)var3.getYOffset();
      double var9 = var1.getZ() + (double)var3.getZOffset() * 1.125;
      цМ var11 = var1.getBlockPos().offset(var3);
      йщ var12 = var4.getBlockState(var11);
      ЯO var13 = var12.getBlock() instanceof гl ? (ЯO)var12.get(((гl)var12.getBlock()).getShapeProperty()) : ЯO.NORTH_SOUTH;
      double var14;
      if (var12.isIn(Еи.RAILS)) {
         if (var13.isAscending()) {
            var14 = 0.6;
         } else {
            var14 = 0.1;
         }
      } else {
         if (!var12.isAir() || !var4.getBlockState(var11.down()).isIn(Еи.RAILS)) {
            return this.behaviourDefaultDispenseItem.dispense(var1, var2);
         }

         йщ var16 = var4.getBlockState(var11.down());
         ЯO var17 = var16.getBlock() instanceof гl ? (ЯO)var16.get(((гl)var16.getBlock()).getShapeProperty()) : ЯO.NORTH_SOUTH;
         if (var3 != 弟l.DOWN && var17.isAscending()) {
            var14 = -0.4;
         } else {
            var14 = -0.9;
         }
      }

      Ьй var18 = Ьй.create(var4, var5, var7 + var14, var9, ((2д)var2.getItem()).minecartType);
      if (var2.hasDisplayName()) {
         var18.setCustomName(var2.getDisplayName());
      }

      var4.addEntity(var18);
      var2.shrink(1);
      return var2;
   }
}
