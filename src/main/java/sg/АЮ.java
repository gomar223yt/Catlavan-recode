package sg;

public class АЮ extends жЭ {
   int damageType;
   int[] LEVEL_COST_SPAN;
   String[] DAMAGE_NAMES;
   int[] MIN_COST;
   int[] LEVEL_COST;

   public АЮ(Фа var1, int var2, м2... var3) {
      super(var1, 3Ы.WEAPON, var3);
      this.damageType = var2;
   }

   @Override
   public int getMaxEnchantability(int var1) {
      return this.getMinEnchantability(var1) + LEVEL_COST_SPAN[this.damageType];
   }

   @Override
   public boolean canApply(мЕ var1) {
      return var1.getItem() instanceof Чх ? true : super.canApply(var1);
   }

   public static void е2() {
      DAMAGE_NAMES = new String[]{"all", "undead", "arthropods"};
      MIN_COST = new int[]{1, 5, 5};
      LEVEL_COST = new int[]{11, 8, 8};
      LEVEL_COST_SPAN = new int[]{20, 20, 20};
   }

   @Override
   public void onEntityDamaged(ск var1, ЪЮ var2, int var3) {
      if (var2 instanceof ск) {
         ск var4 = (ск)var2;
         if (this.damageType == 2 && var4.getCreatureAttribute() == lе.ARTHROPOD) {
            int var5 = 20 + var1.getRNG().nextInt(10 * var3);
            var4.addPotionEffect(new хЛ(кЕ.SLOWNESS, var5, 3));
         }
      }
   }

   @Override
   public boolean canApplyTogether(жЭ var1) {
      return !(var1 instanceof АЮ);
   }

   @Override
   public float calcDamageByCreature(int var1, lе var2) {
      if (this.damageType == 0) {
         return 1.0F + (float)Math.max(0, var1 - 1) * 0.5F;
      } else if (this.damageType == 1 && var2 == lе.UNDEAD) {
         return (float)var1 * 2.5F;
      } else {
         return this.damageType == 2 && var2 == lе.ARTHROPOD ? (float)var1 * 2.5F : 0.0F;
      }
   }

   @Override
   public int getMinEnchantability(int var1) {
      return MIN_COST[this.damageType] + (var1 - 1) * LEVEL_COST[this.damageType];
   }

   @Override
   public int getMaxLevel() {
      return 5;
   }
}
