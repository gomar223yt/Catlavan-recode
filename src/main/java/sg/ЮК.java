package sg;

import java.util.Random;

class ЮК implements Цж {
   lЭ effect;
   int duration;
   int xpValue;
   float priceMultiplier;

   public ЮК(lЭ var1, int var2, int var3) {
      this.effect = var1;
      this.duration = var2;
      this.xpValue = var3;
      this.priceMultiplier = 0.05F;
   }

   @Override
   public зК getOffer(ЪЮ var1, Random var2) {
      мЕ var3 = new мЕ(оТ.SUSPICIOUS_STEW, 1);
      8l.addEffect(var3, this.effect, this.duration);
      return new зК(new мЕ(оТ.EMERALD, 1), var3, 12, this.xpValue, this.priceMultiplier);
   }
}
