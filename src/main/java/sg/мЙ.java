package sg;

public class мЙ extends жЭ {
   @Override
   public int getMaxLevel() {
      return 1;
   }

   @Override
   public int getMaxEnchantability(int var1) {
      return 50;
   }

   @Override
   public int getMinEnchantability(int var1) {
      return 20;
   }

   public мЙ(Фа var1, м2... var2) {
      super(var1, 3Ы.BOW, var2);
   }

   @Override
   public boolean canApplyTogether(жЭ var1) {
      return var1 instanceof ЫЮ ? false : super.canApplyTogether(var1);
   }
}
