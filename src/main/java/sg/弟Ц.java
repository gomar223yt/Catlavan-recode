package sg;

public class 弟Ц extends жЭ {
   @Override
   public int getMaxLevel() {
      return 2;
   }

   protected 弟Ц(Фа var1, м2... var2) {
      super(var1, 3Ы.WEAPON, var2);
   }

   @Override
   public int getMinEnchantability(int var1) {
      return 5 + 20 * (var1 - 1);
   }

   @Override
   public int getMaxEnchantability(int var1) {
      return super.getMinEnchantability(var1) + 50;
   }
}
