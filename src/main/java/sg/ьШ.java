package sg;

public class ьШ extends жЭ {
   @Override
   public int getMinEnchantability(int var1) {
      return 10 + var1 * 7;
   }

   public ьШ(Фа var1, м2... var2) {
      super(var1, 3Ы.TRIDENT, var2);
   }

   @Override
   public int getMaxLevel() {
      return 3;
   }

   @Override
   public boolean canApplyTogether(жЭ var1) {
      return super.canApplyTogether(var1) && var1 != Пъ.LOYALTY && var1 != Пъ.CHANNELING;
   }

   @Override
   public int getMaxEnchantability(int var1) {
      return 50;
   }
}
