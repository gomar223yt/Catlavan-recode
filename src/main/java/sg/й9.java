package sg;

import com.google.common.collect.ImmutableList;
import com.mojang.serialization.Codec;
import java.util.List;
import java.util.function.Function;

public class й9 extends Гь implements Function {
   List field_202381_d;

   public й9(Codec var1) {
      super(var1);
   }

   public static void ЦО() {
      field_202381_d = ImmutableList.of(
         new д6$ф(1Х.BLAZE, 10, 2, 3),
         new д6$ф(1Х.ZOMBIFIED_PIGLIN, 5, 4, 4),
         new д6$ф(1Х.WITHER_SKELETON, 8, 5, 5),
         new д6$ф(1Х.SKELETON, 2, 5, 5),
         new д6$ф(1Х.MAGMA_CUBE, 3, 4, 4)
      );
   }

   protected boolean func_230363_a_(Га var1, Чщ var2, long var3, Ъ9 var5, int var6, int var7, 1У var8, ъС var9, ЧП var10) {
      return var5.nextInt(5) < 2;
   }

   @Override
   public Гь$西 getStartFactory() {
      return гЪ::new;
   }

   @Override
   public List getSpawnList() {
      return field_202381_d;
   }
}
