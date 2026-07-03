package sg;

public class Ю2 extends жЭ {
   @Override
   public boolean canGenerateInLoot() {
      return false;
   }

   @Override
   public boolean canVillagerTrade() {
      return false;
   }

   @Override
   public int getMinEnchantability(int var1) {
      return var1 * 10;
   }

   @Override
   public int getMaxEnchantability(int var1) {
      return this.getMinEnchantability(var1) + 15;
   }

   @Override
   public boolean isTreasureEnchantment() {
      return true;
   }

   @Override
   public int getMaxLevel() {
      return 3;
   }

   public Ю2(Фа var1, м2... var2) {
      super(var1, 3Ы.ARMOR_FEET, var2);
   }
}
