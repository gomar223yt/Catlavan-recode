package sg;

public class тМ extends жЭ {
   @Override
   public int getMaxEnchantability(int var1) {
      return this.getMinEnchantability(var1) + 15;
   }

   public тМ(Фа var1, м2... var2) {
      super(var1, 3Ы.WEAPON, var2);
   }

   @Override
   public int getMinEnchantability(int var1) {
      return 5 + (var1 - 1) * 9;
   }

   public static float getSweepingDamageRatio(int var0) {
      return 1.0F - 1.0F / (float)(var0 + 1);
   }

   @Override
   public int getMaxLevel() {
      return 3;
   }
}
