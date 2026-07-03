package sg;

public class лО extends жЭ {
   @Override
   public float calcDamageByCreature(int var1, lе var2) {
      return var2 == lе.WATER ? (float)var1 * 2.5F : 0.0F;
   }

   @Override
   public int getMaxEnchantability(int var1) {
      return this.getMinEnchantability(var1) + 20;
   }

   public лО(Фа var1, м2... var2) {
      super(var1, 3Ы.TRIDENT, var2);
   }

   @Override
   public int getMaxLevel() {
      return 5;
   }

   @Override
   public int getMinEnchantability(int var1) {
      return 1 + (var1 - 1) * 8;
   }
}
