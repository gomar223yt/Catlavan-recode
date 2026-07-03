package sg;

public class I西 extends жЭ {
   public I西(Фа var1, м2... var2) {
      super(var1, 3Ы.CROSSBOW, var2);
   }

   @Override
   public int getMinEnchantability(int var1) {
      return 20;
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
   public boolean canApplyTogether(жЭ var1) {
      return super.canApplyTogether(var1) && var1 != Пъ.PIERCING;
   }
}
