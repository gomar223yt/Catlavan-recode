package sg;

import catlavan.config.SettingNode;
import catlavan.event.EventBus;
import java.util.Random;
import java.util.Map.Entry;

public class Ъе extends жЭ {
   @Override
   public int getMaxEnchantability(int var1) {
      return super.getMinEnchantability(var1) + 50;
   }

   @Override
   public void onUserHurt(ск var1, ЪЮ var2, int var3) {
      Random var4 = var1.getRNG();
      Entry var5 = ЯО.getRandomItemWithEnchantment(Пъ.THORNS, var1);
      if (shouldHit(var3, var4)) {
         float var6 = (float)getDamage(var3, var4);
         SettingNode var7 = new SettingNode(var1, var2, var3, var6);
         EventBus.post(var7);
         if (var7.isCancelled()) {
            return;
         }

         var6 = var7.getScale();
         if (var2 != null) {
            var2.attackEntityFrom(ЪЭ.causeThornsDamage(var1), var6);
         }

         if (var5 != null) {
            ((мЕ)var5.getValue()).damageItem(2, var1, var1x -> var1x.sendBreakAnimation((м2)var5.getKey()));
         }
      }
   }

   public static boolean shouldHit(int var0, Random var1) {
      return var0 <= 0 ? false : var1.nextFloat() < 0.15F * (float)var0;
   }

   @Override
   public int getMinEnchantability(int var1) {
      return 10 + 20 * (var1 - 1);
   }

   public static int getDamage(int var0, Random var1) {
      return var0 > 10 ? var0 - 10 : 1 + var1.nextInt(4);
   }

   public Ъе(Фа var1, м2... var2) {
      super(var1, 3Ы.ARMOR_CHEST, var2);
   }

   @Override
   public int getMaxLevel() {
      return 3;
   }

   @Override
   public boolean canApply(мЕ var1) {
      return var1.getItem() instanceof _Ь ? true : super.canApply(var1);
   }
}
