package sg;

import java.util.Locale;
import java.util.Random;

class Oл implements Цж {
   Гь structureName;
   цю mapDecorationType;
   int count;
   int maxUses;
   int xpValue;

   @Override
   public зК getOffer(ЪЮ var1, Random var2) {
      if (!(var1.world instanceof Oм)) {
         return null;
      } else {
         Oм var3 = (Oм)var1.world;
         цМ var4 = var3.func_241117_a_(this.structureName, var1.getPosition(), 100, true);
         if (var4 != null) {
            мЕ var5 = OД.setupNewMap(var3, var4.getX(), var4.getZ(), (byte)2, true, true);
            OД.func_226642_a_(var3, var5);
            м4.addTargetDecoration(var5, var4, "+", this.mapDecorationType);
            var5.setDisplayName(new йа("filled_map." + this.structureName.getStructureName().toLowerCase(Locale.ROOT)));
            return new зК(new мЕ(оТ.EMERALD, this.count), new мЕ(оТ.COMPASS), var5, this.maxUses, this.xpValue, 0.2F);
         } else {
            return null;
         }
      }
   }

   public Oл(int var1, Гь var2, цю var3, int var4, int var5) {
      this.count = var1;
      this.structureName = var2;
      this.mapDecorationType = var3;
      this.maxUses = var4;
      this.xpValue = var5;
   }
}
