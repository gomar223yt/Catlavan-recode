package sg;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.Random;

class фу implements Цж {
   ф9 tradeItem;
   int price;
   int maxUses;
   int xpValue;

   private static П弟 getRandomDyeItem(Random var0) {
      return П弟.getItem(лЗ.byId(var0.nextInt(16)));
   }

   public фу(ф9 var1, int var2) {
      this(var1, var2, 12, 1);
   }

   public фу(ф9 var1, int var2, int var3, int var4) {
      this.tradeItem = var1;
      this.price = var2;
      this.maxUses = var3;
      this.xpValue = var4;
   }

   @Override
   public зК getOffer(ЪЮ var1, Random var2) {
      мЕ var3 = new мЕ(оТ.EMERALD, this.price);
      мЕ var4 = new мЕ(this.tradeItem);
      if (this.tradeItem instanceof _Ж) {
         ArrayList var5 = Lists.newArrayList();
         var5.add(getRandomDyeItem(var2));
         if (var2.nextFloat() > 0.7F) {
            var5.add(getRandomDyeItem(var2));
         }

         if (var2.nextFloat() > 0.8F) {
            var5.add(getRandomDyeItem(var2));
         }

         var4 = щЯ.dyeItem(var4, var5);
      }

      return new зК(var3, var4, this.maxUses, this.xpValue, 0.2F);
   }
}
