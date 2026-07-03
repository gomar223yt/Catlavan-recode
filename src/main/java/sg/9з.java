package sg;

public class 9з extends жЭ {
   @Override
   public int getMaxEnchantability(int var1) {
      return this.getMinEnchantability(var1) + 25;
   }

   public _з/* $VF was: 9з*/(Фа var1, м2... var2) {
      super(var1, 3Ы.BOW, var2);
   }

   @Override
   public int getMinEnchantability(int var1) {
      return 12 + (var1 - 1) * 20;
   }

   @Override
   public int getMaxLevel() {
      return 2;
   }
}
