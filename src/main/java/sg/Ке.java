package sg;

public class Ке extends жЭ {
   public Ке(Фа var1, м2... var2) {
      super(var1, 3Ы.TRIDENT, var2);
   }

   @Override
   public int getMaxLevel() {
      return 3;
   }

   @Override
   public int getMinEnchantability(int var1) {
      return 5 + var1 * 7;
   }

   @Override
   public boolean canApplyTogether(жЭ var1) {
      return super.canApplyTogether(var1);
   }

   @Override
   public int getMaxEnchantability(int var1) {
      return 50;
   }
}
