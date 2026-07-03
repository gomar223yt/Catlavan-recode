package sg;

import java.util.Random;

class ьл implements Цж {
   ф9 tradeItem;
   int count;
   int maxUses;
   int xpValue;
   float priceMultiplier;

   public ьл(Ж弟 var1, int var2, int var3, int var4) {
      this.tradeItem = var1.asItem();
      this.count = var2;
      this.maxUses = var3;
      this.xpValue = var4;
      this.priceMultiplier = 0.05F;
   }

   @Override
   public зК getOffer(ЪЮ var1, Random var2) {
      мЕ var3 = new мЕ(this.tradeItem, this.count);
      return new зК(var3, new мЕ(оТ.EMERALD), this.maxUses, this.xpValue, this.priceMultiplier);
   }
}
