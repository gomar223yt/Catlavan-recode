package sg;

import java.util.List;
import java.util.Random;
import java.util.function.Function;

public class цВ implements Function {
   public static int getTotalWeight(List var0) {
      int var1 = 0;
      int var2 = 0;

      for (int var3 = var0.size(); var2 < var3; var2++) {
         цВ$西 var4 = (цВ$西)var0.get(var2);
         var1 += var4.itemWeight;
      }

      return var1;
   }

   public static цВ$西 getRandomItem(Random var0, List var1, int var2) {
      if (var2 <= 0) {
         throw (IllegalArgumentException)诶У.pauseDevMode(new IllegalArgumentException());
      } else {
         int var3 = var0.nextInt(var2);
         return getRandomItem(var1, var3);
      }
   }

   public static цВ$西 getRandomItem(List var0, int var1) {
      int var2 = 0;

      for (int var3 = var0.size(); var2 < var3; var2++) {
         цВ$西 var4 = (цВ$西)var0.get(var2);
         var1 -= var4.itemWeight;
         if (var1 < 0) {
            return var4;
         }
      }

      return (цВ$西)null;
   }

   public static цВ$西 getRandomItem(Random var0, List var1) {
      return getRandomItem(var0, var1, getTotalWeight(var1));
   }
}
