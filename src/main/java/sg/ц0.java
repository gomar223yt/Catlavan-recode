package sg;

public class ц0 extends жЭ implements Ж弟 {
   public ц0(Фа var1, м2... var2) {
      super(var1, 3Ы.CROSSBOW, var2);
   }

   @Override
   public boolean canApplyTogether(жЭ var1) {
      return super.canApplyTogether(var1) && var1 != Пъ.MULTISHOT;
   }

   @Override
   public int getMinEnchantability(int var1) {
      return 1 + (var1 - 1) * 10;
   }

   @Override
   public int getMaxEnchantability(int var1) {
      return 50;
   }

   @Override
   public int getMaxLevel() {
      return 4;
   }
}
