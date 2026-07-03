package sg;

public class ЫЮ extends жЭ implements Ж弟 {
   @Override
   public int getMaxEnchantability(int var1) {
      return this.getMinEnchantability(var1) + 50;
   }

   @Override
   public int getMinEnchantability(int var1) {
      return var1 * 25;
   }

   @Override
   public boolean isTreasureEnchantment() {
      return true;
   }

   @Override
   public int getMaxLevel() {
      return 1;
   }

   public ЫЮ(Фа var1, м2... var2) {
      super(var1, 3Ы.BREAKABLE, var2);
   }
}
