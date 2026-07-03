package sg;

import com.mojang.serialization.Codec;
import java.lang.constant.Constable;
import java.util.Random;
import java.util.stream.Stream;

public class жв extends аЪ implements Constable, Comparable, НO {
   public жв(Codec var1) {
      super(var1);
   }

   public Stream getPositions(Random var1, ач var2, цМ var3) {
      int var4 = var3.getX();
      int var5 = var3.getZ();
      int var6 = var1.nextInt(var1.nextInt(var1.nextInt(var2.field_242815_e - var2.field_242814_d) + var2.field_242813_c) + var2.field_242813_c);
      return Stream.of(new цМ(var4, var6, var5));
   }
}
