package sg;

public class рП extends жЭ {
   @Override
   public int getMaxEnchantability(int var1) {
      return super.getMinEnchantability(var1) + 50;
   }

   @Override
   public int getMinEnchantability(int var1) {
      return 15;
   }

   @Override
   public int getMaxLevel() {
      return 1;
   }

   @Override
   public boolean canApplyTogether(жЭ var1) {
      return super.canApplyTogether(var1) && var1 != Пъ.FORTUNE;
   }

   protected рП(Фа var1, м2... var2) {
      super(var1, 3Ы.DIGGER, var2);
   }
}
