package sg;

import com.mojang.serialization.Codec;
import java.lang.constant.Constable;
import java.util.Random;
import java.util.stream.Stream;

public class дl extends аЪ implements Constable, Comparable, НO {
   public дl(Codec var1) {
      super(var1);
   }

   public Stream getPositions(Random var1, ве var2, цМ var3) {
      int var4 = var2.baseline;
      int var5 = var2.spread;
      int var6 = var3.getX();
      int var7 = var3.getZ();
      int var8 = var1.nextInt(var5) + var1.nextInt(var5) - var5 + var4;
      return Stream.of(new цМ(var6, var8, var7));
   }
}
