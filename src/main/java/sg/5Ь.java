package sg;

public class 5Ь extends жЭ {
   @Override
   public int getMaxLevel() {
      return 3;
   }

   @Override
   public boolean canApplyTogether(жЭ var1) {
      return super.canApplyTogether(var1) && var1 != Пъ.SILK_TOUCH;
   }

   protected _Ь/* $VF was: 5Ь*/(Фа var1, 3Ы var2, м2... var3) {
      super(var1, var2, var3);
   }

   @Override
   public int getMinEnchantability(int var1) {
      return 15 + (var1 - 1) * 9;
   }

   @Override
   public int getMaxEnchantability(int var1) {
      return super.getMinEnchantability(var1) + 50;
   }
}
