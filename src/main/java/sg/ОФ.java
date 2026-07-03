package sg;

public class ОФ extends ф9 implements Ж弟 {
   @Override
   public float getDestroySpeed(мЕ var1, йщ var2) {
      if (!var2.isIn(Рщ.COBWEB) && !var2.isIn(Еи.LEAVES)) {
         return var2.isIn(Еи.WOOL) ? 5.0F : super.getDestroySpeed(var1, var2);
      } else {
         return 15.0F;
      }
   }

   public ОФ(ф9$西 var1) {
      super(var1);
   }

   @Override
   public boolean canHarvestBlock(йщ var1) {
      return var1.isIn(Рщ.COBWEB) || var1.isIn(Рщ.REDSTONE_WIRE) || var1.isIn(Рщ.TRIPWIRE);
   }

   @Override
   public boolean onBlockDestroyed(мЕ var1, Вг var2, йщ var3, цМ var4, ск var5) {
      if (!var2.isRemote && !var3.getBlock().isIn(Еи.FIRE)) {
         var1.damageItem(1, var5, var0 -> var0.sendBreakAnimation(м2.MAINHAND));
      }

      return !var3.isIn(Еи.LEAVES)
            && !var3.isIn(Рщ.COBWEB)
            && !var3.isIn(Рщ.GRASS)
            && !var3.isIn(Рщ.FERN)
            && !var3.isIn(Рщ.DEAD_BUSH)
            && !var3.isIn(Рщ.VINE)
            && !var3.isIn(Рщ.TRIPWIRE)
            && !var3.isIn(Еи.WOOL)
         ? super.onBlockDestroyed(var1, var2, var3, var4, var5)
         : true;
   }
}
