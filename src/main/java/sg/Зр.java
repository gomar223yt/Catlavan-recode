package sg;

import com.mojang.serialization.Codec;
import java.util.Random;
import java.util.function.Function;

public class Зр extends Гь implements Function {
   @Override
   public Гь$西 getStartFactory() {
      return Ьэ::new;
   }

   @Override
   protected boolean func_230365_b_() {
      return false;
   }

   private static int getYPosForStructure(int var0, int var1, Га var2) {
      Random var3 = new Random((long)(var0 + var1 * 10387313));
      Х9 var4 = Х9.randomRotation(var3);
      byte var5 = 5;
      byte var6 = 5;
      if (var4 == Х9.CLOCKWISE_90) {
         var5 = -5;
      } else if (var4 == Х9.CLOCKWISE_180) {
         var5 = -5;
         var6 = -5;
      } else if (var4 == Х9.COUNTERCLOCKWISE_90) {
         var6 = -5;
      }

      int var7 = (var0 << 4) + 7;
      int var8 = (var1 << 4) + 7;
      int var9 = var2.getNoiseHeightMinusOne(var7, var8, 必Ч$西.WORLD_SURFACE_WG);
      int var10 = var2.getNoiseHeightMinusOne(var7, var8 + var6, 必Ч$西.WORLD_SURFACE_WG);
      int var11 = var2.getNoiseHeightMinusOne(var7 + var5, var8, 必Ч$西.WORLD_SURFACE_WG);
      int var12 = var2.getNoiseHeightMinusOne(var7 + var5, var8 + var6, 必Ч$西.WORLD_SURFACE_WG);
      return Math.min(Math.min(var9, var10), Math.min(var11, var12));
   }

   public Зр(Codec var1) {
      super(var1);
   }

   protected boolean func_230363_a_(Га var1, Чщ var2, long var3, Ъ9 var5, int var6, int var7, 1У var8, ъС var9, ЧП var10) {
      return getYPosForStructure(var6, var7, var1) >= 60;
   }
}
