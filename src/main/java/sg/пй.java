package sg;

public class пй extends жЭ {
   @Override
   public int getMinEnchantability(int var1) {
      return 1 + (var1 - 1) * 10;
   }

   @Override
   public int getMaxLevel() {
      return 5;
   }

   public пй(Фа var1, м2... var2) {
      super(var1, 3Ы.BOW, var2);
   }

   @Override
   public int getMaxEnchantability(int var1) {
      return this.getMinEnchantability(var1) + 15;
   }
}
