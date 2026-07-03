package sg;

import com.mojang.serialization.Codec;
import java.util.Random;
import java.util.stream.Stream;

public class 8ю extends ыу {
   public Stream func_241857_a(9Б var1, Random var2, ФЧ var3, цМ var4) {
      if (var2.nextInt(var3.chance) == 0) {
         int var5 = var2.nextInt(16) + var4.getX();
         int var6 = var2.nextInt(16) + var4.getZ();
         int var7 = var2.nextInt(var1.func_242891_a());
         return Stream.of(new цМ(var5, var7, var6));
      } else {
         return Stream.empty();
      }
   }

   public _ю/* $VF was: 8ю*/(Codec var1) {
      super(var1);
   }
}
