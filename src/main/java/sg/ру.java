package sg;

import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

class ру implements Цж {
   int xpValue;

   @Override
   public зК getOffer(ЪЮ var1, Random var2) {
      List var3 = 2У.ENCHANTMENT.stream().filter(жЭ::canVillagerTrade).collect(Collectors.toList());
      жЭ var4 = (жЭ)var3.get(var2.nextInt(var3.size()));
      int var5 = УХ.nextInt(var2, var4.getMinLevel(), var4.getMaxLevel());
      мЕ var6 = 必ы.getEnchantedItemStack(new юе(var4, var5));
      int var7 = 2 + var2.nextInt(5 + var5 * 10) + 3 * var5;
      if (var4.isTreasureEnchantment()) {
         var7 *= 2;
      }

      if (var7 > 64) {
         var7 = 64;
      }

      return new зК(new мЕ(оТ.EMERALD, var7), new мЕ(оТ.BOOK), var6, 12, this.xpValue, 0.2F);
   }

   public ру(int var1) {
      this.xpValue = var1;
   }
}
