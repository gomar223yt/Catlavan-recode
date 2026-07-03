package sg;

import com.mojang.serialization.Codec;

public class й必 extends Гь implements МЖ {
   protected boolean func_230363_a_(Га var1, Чщ var2, long var3, Ъ9 var5, int var6, int var7, 1У var8, ъС var9, 2 var10) {
      var5.setLargeFeatureSeed(var3, var6, var7);
      double var11 = (double)var10.probability;
      return var5.nextDouble() < var11;
   }

   public й必(Codec var1) {
      super(var1);
   }

   @Override
   public Гь$西 getStartFactory() {
      return юА::new;
   }
}
