package sg;

public class IВ extends жЭ {
   protected IВ(Фа var1, м2... var2) {
      super(var1, 3Ы.WEAPON, var2);
   }

   @Override
   public int getMaxLevel() {
      return 2;
   }

   @Override
   public int getMaxEnchantability(int var1) {
      return super.getMinEnchantability(var1) + 50;
   }

   @Override
   public int getMinEnchantability(int var1) {
      return 10 + 20 * (var1 - 1);
   }
}
