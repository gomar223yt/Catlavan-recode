package sg;

public class Жг extends жЭ {
   @Override
   public boolean isTreasureEnchantment() {
      return true;
   }

   public Жг(Фа var1, м2... var2) {
      super(var1, 3Ы.WEARABLE, var2);
   }

   @Override
   public int getMaxEnchantability(int var1) {
      return 50;
   }

   @Override
   public int getMaxLevel() {
      return 1;
   }

   @Override
   public boolean isCurse() {
      return true;
   }

   @Override
   public int getMinEnchantability(int var1) {
      return 25;
   }
}
