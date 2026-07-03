package sg;

public class Ч extends жЭ implements Ж弟 {
   public Ч(Фа var1, м2... var2) {
      super(var1, 3Ы.CROSSBOW, var2);
   }

   @Override
   public int getMinEnchantability(int var1) {
      return 12 + (var1 - 1) * 20;
   }

   @Override
   public int getMaxEnchantability(int var1) {
      return 50;
   }

   @Override
   public int getMaxLevel() {
      return 3;
   }
}
