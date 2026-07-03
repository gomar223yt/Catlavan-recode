package sg;

import java.util.Random;

public class чС extends жЭ {
   @Override
   public int getMaxLevel() {
      return 3;
   }

   @Override
   public boolean canApply(мЕ var1) {
      return var1.isDamageable() ? true : super.canApply(var1);
   }

   @Override
   public int getMinEnchantability(int var1) {
      return 5 + (var1 - 1) * 8;
   }

   public static boolean negateDamage(мЕ var0, int var1, Random var2) {
      return var0.getItem() instanceof _Ь && var2.nextFloat() < 0.6F ? false : var2.nextInt(var1 + 1) > 0;
   }

   @Override
   public int getMaxEnchantability(int var1) {
      return super.getMinEnchantability(var1) + 50;
   }

   protected чС(Фа var1, м2... var2) {
      super(var1, 3Ы.BREAKABLE, var2);
   }
}
