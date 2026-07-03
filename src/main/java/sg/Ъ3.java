package sg;

import java.util.Random;

class Ъ3 implements Цж {
   int emeraldCount;
   мЕ sellingItem;
   int sellingItemCount;
   int maxUses;
   int xpValue;
   float priceMultiplier;

   public Ъ3(мЕ var1, int var2, int var3, int var4, int var5) {
      this(var1, var2, var3, var4, var5, 0.05F);
   }

   @Override
   public зК getOffer(ЪЮ var1, Random var2) {
      return new зК(
         new мЕ(оТ.EMERALD, this.emeraldCount), new мЕ(this.sellingItem.getItem(), this.sellingItemCount), this.maxUses, this.xpValue, this.priceMultiplier
      );
   }

   public Ъ3(ф9 var1, int var2, int var3, int var4) {
      this(new мЕ(var1), var2, var3, 12, var4);
   }

   public Ъ3(мЕ var1, int var2, int var3, int var4, int var5, float var6) {
      this.sellingItem = var1;
      this.emeraldCount = var2;
      this.sellingItemCount = var3;
      this.maxUses = var4;
      this.xpValue = var5;
      this.priceMultiplier = var6;
   }

   public Ъ3(Лм var1, int var2, int var3, int var4, int var5) {
      this(new мЕ(var1), var2, var3, var4, var5);
   }

   public Ъ3(ф9 var1, int var2, int var3, int var4, int var5) {
      this(new мЕ(var1), var2, var3, var4, var5);
   }
}
