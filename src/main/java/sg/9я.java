package sg;

import java.util.Random;

class 9я implements Цж {
   int emeraldCount;
   мЕ buyingItem;
   int buyingItemCount;
   мЕ sellingItem;
   int sellingItemCount;
   int maxUses;
   int xpValue;
   float priceMultiplier;

   @Override
   public зК getOffer(ЪЮ var1, Random var2) {
      return new зК(
         new мЕ(оТ.EMERALD, this.emeraldCount),
         new мЕ(this.buyingItem.getItem(), this.buyingItemCount),
         new мЕ(this.sellingItem.getItem(), this.sellingItemCount),
         this.maxUses,
         this.xpValue,
         this.priceMultiplier
      );
   }

   public _я/* $VF was: 9я*/(Ж弟 var1, int var2, int var3, ф9 var4, int var5, int var6, int var7) {
      this.buyingItem = new мЕ(var1);
      this.buyingItemCount = var2;
      this.emeraldCount = var3;
      this.sellingItem = new мЕ(var4);
      this.sellingItemCount = var5;
      this.maxUses = var6;
      this.xpValue = var7;
      this.priceMultiplier = 0.05F;
   }

   public _я/* $VF was: 9я*/(Ж弟 var1, int var2, ф9 var3, int var4, int var5, int var6) {
      this(var1, var2, 1, var3, var4, var5, var6);
   }
}
