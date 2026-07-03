package sg;

public class Мо extends lЭ {
   double bonusPerLevel;

   @Override
   public double getAttributeModifierAmount(int var1, ЭШ var2) {
      return this.bonusPerLevel * (double)(var1 + 1);
   }

   protected Мо(АК var1, int var2, double var3) {
      super(var1, var2);
      this.bonusPerLevel = var3;
   }
}
