package sg;

import java.util.Random;

class хШ implements Цж {
   мЕ sellingStack;
   int emeraldCount;
   int maxUses;
   int xpValue;
   float priceMultiplier;

   public хШ(ф9 var1, int var2, int var3, int var4, float var5) {
      this.sellingStack = new мЕ(var1);
      this.emeraldCount = var2;
      this.maxUses = var3;
      this.xpValue = var4;
      this.priceMultiplier = var5;
   }

   @Override
   public зК getOffer(ЪЮ var1, Random var2) {
      int var3 = 5 + var2.nextInt(15);
      мЕ var4 = ЯО.addRandomEnchantment(var2, new мЕ(this.sellingStack.getItem()), var3, false);
      int var5 = Math.min(this.emeraldCount + var3, 64);
      мЕ var6 = new мЕ(оТ.EMERALD, var5);
      return new зК(var6, var4, this.maxUses, this.xpValue, this.priceMultiplier);
   }

   public хШ(ф9 var1, int var2, int var3, int var4) {
      this(var1, var2, var3, var4, 0.05F);
   }
}
