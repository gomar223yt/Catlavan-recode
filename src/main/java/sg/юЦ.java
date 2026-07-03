package sg;

public class юЦ extends ф9 implements Ж弟 {
   кЪ tier;

   public юЦ(кЪ var1, ф9$西 var2) {
      super(var2.defaultMaxDamage(var1.getMaxUses()));
      this.tier = var1;
   }

   public кЪ getTier() {
      return this.tier;
   }

   @Override
   public boolean getIsRepairable(мЕ var1, мЕ var2) {
      return this.tier.getRepairMaterial().test(var2) || super.getIsRepairable(var1, var2);
   }

   @Override
   public int getItemEnchantability() {
      return this.tier.getEnchantability();
   }
}
