package sg;

import java.lang.constant.Constable;

public class из extends жЭ implements Constable, Comparable {
   弟В protectionType;

   @Override
   public int calcModifierDamage(int var1, ЪЭ var2) {
      if (var2.canHarmInCreative()) {
         return 0;
      } else if (this.protectionType == 弟В.ALL) {
         return var1;
      } else if (this.protectionType == 弟В.FIRE && var2.isFireDamage()) {
         return var1 * 2;
      } else if (this.protectionType == 弟В.FALL && var2 == ЪЭ.FALL) {
         return var1 * 3;
      } else if (this.protectionType == 弟В.EXPLOSION && var2.isExplosion()) {
         return var1 * 2;
      } else {
         return this.protectionType == 弟В.PROJECTILE && var2.isProjectile() ? var1 * 2 : 0;
      }
   }

   public из(Фа var1, 弟В var2, м2... var3) {
      super(var1, var2 == 弟В.FALL ? 3Ы.ARMOR_FEET : 3Ы.ARMOR, var3);
      this.protectionType = var2;
   }

   public static double getBlastDamageReduction(ск var0, double var1) {
      int var3 = ЯО.getMaxEnchantmentLevel(Пъ.BLAST_PROTECTION, var0);
      if (var3 > 0) {
         var1 -= (double)УХ.floor(var1 * (double)((float)var3 * 0.15F));
      }

      return var1;
   }

   public static int getFireTimeForEntity(ск var0, int var1) {
      int var2 = ЯО.getMaxEnchantmentLevel(Пъ.FIRE_PROTECTION, var0);
      if (var2 > 0) {
         var1 -= УХ.floor((float)var1 * (float)var2 * 0.15F);
      }

      return var1;
   }

   @Override
   public int getMaxLevel() {
      return 4;
   }

   @Override
   public int getMinEnchantability(int var1) {
      return this.protectionType.getMinimalEnchantability() + (var1 - 1) * this.protectionType.getEnchantIncreasePerLevel();
   }

   @Override
   public boolean canApplyTogether(жЭ var1) {
      if (var1 instanceof из) {
         из var2 = (из)var1;
         return this.protectionType == var2.protectionType ? false : this.protectionType == 弟В.FALL || var2.protectionType == 弟В.FALL;
      } else {
         return super.canApplyTogether(var1);
      }
   }

   @Override
   public int getMaxEnchantability(int var1) {
      return this.getMinEnchantability(var1) + this.protectionType.getEnchantIncreasePerLevel();
   }
}
