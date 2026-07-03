package sg;

class ЮЗ extends Ы衣 implements мж {
   @Override
   protected мЕ dispenseStack(ь_ var1, мЕ var2) {
      цМ var3 = var1.getBlockPos().offset((弟l)var1.getBlockState().get(О.FACING));

      for (У6 var5 : var1.getWorld().getEntitiesWithinAABB(У6.class, new эл(var3), var0 -> var0.isAlive() && var0.func_230276_fq_())) {
         if (var5.isArmor(var2) && !var5.func_230277_fr_() && var5.isTame()) {
            var5.replaceItemInInventory(401, var2.split(1));
            this.setSuccessful(true);
            return var2;
         }
      }

      return super.dispenseStack(var1, var2);
   }
}
