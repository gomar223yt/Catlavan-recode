package sg;

import java.util.Map;
import java.util.Random;

class пГ implements Цж {
   Map villagerTypeItems;
   int count;
   int maxUses;
   int xpValue;

   @Override
   public зК getOffer(ЪЮ var1, Random var2) {
      if (var1 instanceof РЩ) {
         мЕ var3 = new мЕ((Ж弟)this.villagerTypeItems.get(((РЩ)var1).getVillagerData().getType()), this.count);
         return new зК(var3, new мЕ(оТ.EMERALD), this.maxUses, this.xpValue, 0.05F);
      } else {
         return null;
      }
   }

   public пГ(int var1, int var2, int var3, Map var4) {
      2У.VILLAGER_TYPE.stream().filter(var1x -> !var4.containsKey(var1x)).findAny().ifPresent(var0 -> {
         throw new IllegalStateException("Missing trade for villager type: " + 2У.VILLAGER_TYPE.getKey(var0));
      });
      this.villagerTypeItems = var4;
      this.count = var1;
      this.maxUses = var2;
      this.xpValue = var3;
   }
}
