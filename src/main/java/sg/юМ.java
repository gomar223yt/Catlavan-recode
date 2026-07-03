package sg;

import com.mojang.serialization.Codec;
import java.util.Random;

public class юМ extends Аю implements МЖ {
   public цМ getNearbyPos(Random var1, цМ var2, Й诶 var3) {
      return var2.add(
         var1.nextInt(var3.xSpread) - var1.nextInt(var3.xSpread),
         var1.nextInt(var3.ySpread) - var1.nextInt(var3.ySpread),
         var1.nextInt(var3.zSpread) - var1.nextInt(var3.zSpread)
      );
   }

   public int getFlowerCount(Й诶 var1) {
      return var1.tryCount;
   }

   public йщ getFlowerToPlace(Random var1, цМ var2, Й诶 var3) {
      return var3.stateProvider.getBlockState(var1, var2);
   }

   public boolean isValidPosition(西Б var1, цМ var2, Й诶 var3) {
      return !var3.blacklist.contains(var1.getBlockState(var2));
   }

   public юМ(Codec var1) {
      super(var1);
   }
}
