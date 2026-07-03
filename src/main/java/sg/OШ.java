package sg;

public class OШ extends Ы衣 implements мж {
   private static boolean shear(Oм var0, цМ var1) {
      for (ск var3 : var0.getEntitiesWithinAABB(ск.class, new эл(var1), 诶А.NOT_SPECTATING)) {
         if (var3 instanceof к4) {
            к4 var4 = (к4)var3;
            if (var4.isShearable()) {
               var4.shear(А衣.BLOCKS);
               return true;
            }
         }
      }

      return false;
   }

   private static boolean shearComb(Oм var0, цМ var1) {
      йщ var2 = var0.getBlockState(var1);
      if (var2.isIn(Еи.BEEHIVES)) {
         int var3 = (Integer)var2.get(0I.HONEY_LEVEL);
         if (var3 >= 5) {
            var0.playSound((М3)null, var1, фы.BLOCK_BEEHIVE_SHEAR, А衣.BLOCKS, 1.0F, 1.0F);
            0I.dropHoneyComb(var0, var1);
            ((0I)var2.getBlock()).takeHoney(var0, var2, var1, (М3)null, еП.BEE_RELEASED);
            return true;
         }
      }

      return false;
   }

   @Override
   protected мЕ dispenseStack(ь_ var1, мЕ var2) {
      Oм var3 = var1.getWorld();
      if (!var3.isRemote()) {
         цМ var4 = var1.getBlockPos().offset((弟l)var1.getBlockState().get(О.FACING));
         this.setSuccessful(shearComb(var3, var4) || shear(var3, var4));
         if (this.isSuccessful() && var2.attemptDamageItem(1, var3.getRandom(), (ГЕ)null)) {
            var2.setCount(0);
         }
      }

      return var2;
   }
}
