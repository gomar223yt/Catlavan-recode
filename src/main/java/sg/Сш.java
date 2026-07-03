package sg;

class Сш extends Ы衣 implements мж {
   @Override
   public мЕ dispenseStack(ь_ var1, мЕ var2) {
      цМ var3 = var1.getBlockPos().offset((弟l)var1.getBlockState().get(О.FACING));

      for (衣0 var5 : var1.getWorld().getEntitiesWithinAABB(衣0.class, new эл(var3), var0 -> var0.isAlive() && !var0.hasChest())) {
         if (var5.isTame() && var5.replaceItemInInventory(499, var2)) {
            var2.shrink(1);
            this.setSuccessful(true);
            return var2;
         }
      }

      return super.dispenseStack(var1, var2);
   }
}
