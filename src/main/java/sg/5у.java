package sg;

import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

class 5у implements Цж {
   мЕ potionStack;
   int emeraldCount;
   int maxUses;
   int xpValue;
   ф9 buyingItem;
   int buyingItemCount;
   int potionCount;
   float priceMultiplier;

   public _у/* $VF was: 5у*/(ф9 var1, int var2, ф9 var3, int var4, int var5, int var6, int var7) {
      this.potionStack = new мЕ(var3);
      this.emeraldCount = var5;
      this.maxUses = var6;
      this.xpValue = var7;
      this.buyingItem = var1;
      this.buyingItemCount = var2;
      this.potionCount = var4;
      this.priceMultiplier = 0.05F;
   }

   @Override
   public зК getOffer(ЪЮ var1, Random var2) {
      мЕ var3 = new мЕ(оТ.EMERALD, this.emeraldCount);
      List var4 = 2У.POTION.stream().filter(var0 -> !var0.getEffects().isEmpty() && ыВ.isBrewablePotion(var0)).collect(Collectors.toList());
      хи var5 = (хи)var4.get(var2.nextInt(var4.size()));
      мЕ var6 = Ьь.addPotionToItemStack(new мЕ(this.potionStack.getItem(), this.potionCount), var5);
      return new зК(var3, new мЕ(this.buyingItem, this.buyingItemCount), var6, this.maxUses, this.xpValue, this.priceMultiplier);
   }
}
