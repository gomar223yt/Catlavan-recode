package sg;

public class Мц extends жЭ {
   @Override
   public int getMaxLevel() {
      return 3;
   }

   @Override
   public boolean canApplyTogether(жЭ var1) {
      return super.canApplyTogether(var1) && var1 != Пъ.FROST_WALKER;
   }

   @Override
   public int getMaxEnchantability(int var1) {
      return this.getMinEnchantability(var1) + 15;
   }

   @Override
   public int getMinEnchantability(int var1) {
      return var1 * 10;
   }

   public Мц(Фа var1, м2... var2) {
      super(var1, 3Ы.ARMOR_FEET, var2);
   }
}
