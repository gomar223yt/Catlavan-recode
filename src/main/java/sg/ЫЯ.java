package sg;

public class ЫЯ extends жЭ {
   @Override
   public int getMaxEnchantability(int var1) {
      return this.getMinEnchantability(var1) + 40;
   }

   @Override
   public int getMaxLevel() {
      return 1;
   }

   @Override
   public int getMinEnchantability(int var1) {
      return 1;
   }

   public ЫЯ(Фа var1, м2... var2) {
      super(var1, 3Ы.ARMOR_HEAD, var2);
   }
}
