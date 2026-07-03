package sg;

public class в extends жЭ {
   public в(Фа var1, м2... var2) {
      super(var1, 3Ы.ARMOR_HEAD, var2);
   }

   @Override
   public int getMinEnchantability(int var1) {
      return 10 * var1;
   }

   @Override
   public int getMaxEnchantability(int var1) {
      return this.getMinEnchantability(var1) + 30;
   }

   @Override
   public int getMaxLevel() {
      return 3;
   }
}
