package sg;

public class МЫ extends жЭ {
   @Override
   public int getMaxEnchantability(int var1) {
      return super.getMinEnchantability(var1) + 50;
   }

   protected МЫ(Фа var1, 3Ы var2, м2... var3) {
      super(var1, var2, var3);
   }

   @Override
   public int getMaxLevel() {
      return 3;
   }

   @Override
   public int getMinEnchantability(int var1) {
      return 15 + (var1 - 1) * 9;
   }
}
