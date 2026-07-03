package sg;

public class З弟 extends жЭ {
   @Override
   public boolean canApply(мЕ var1) {
      return var1.getItem() == оТ.SHEARS ? true : super.canApply(var1);
   }

   @Override
   public int getMinEnchantability(int var1) {
      return 1 + 10 * (var1 - 1);
   }

   @Override
   public int getMaxLevel() {
      return 5;
   }

   protected З弟(Фа var1, м2... var2) {
      super(var1, 3Ы.DIGGER, var2);
   }

   @Override
   public int getMaxEnchantability(int var1) {
      return super.getMinEnchantability(var1) + 50;
   }
}
