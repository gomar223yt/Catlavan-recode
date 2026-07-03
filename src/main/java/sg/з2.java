package sg;

import com.google.common.collect.ImmutableList;
import com.mojang.serialization.Codec;
import java.util.List;
import java.util.function.Function;

public class з2 extends 1Э implements Function {
   List PILLAGE_OUTPOST_ENEMIES;

   public з2(Codec var1) {
      super(var1, 0, true, true);
   }

   public static void уМ() {
      PILLAGE_OUTPOST_ENEMIES = ImmutableList.of(new д6$ф(1Х.PILLAGER, 1, 1, 1));
   }

   @Override
   public List getSpawnList() {
      return PILLAGE_OUTPOST_ENEMIES;
   }

   protected boolean func_230363_a_(Га var1, Чщ var2, long var3, Ъ9 var5, int var6, int var7, 1У var8, ъС var9, кА var10) {
      int var11 = var6 >> 4;
      int var12 = var7 >> 4;
      var5.setSeed((long)(var11 ^ var12 << 4) ^ var3);
      var5.nextInt();
      return var5.nextInt(5) != 0 ? false : !this.func_242782_a(var1, var3, var5, var6, var7);
   }

   private boolean func_242782_a(Га var1, long var2, Ъ9 var4, int var5, int var6) {
      у7 var7 = var1.func_235957_b_().func_236197_a_(Гь.field_236381_q_);
      if (var7 == null) {
         return false;
      } else {
         for (int var8 = var5 - 10; var8 <= var5 + 10; var8++) {
            for (int var9 = var6 - 10; var9 <= var6 + 10; var9++) {
               ъС var10 = Гь.field_236381_q_.func_236392_a_(var7, var2, var4, var8, var9);
               if (var8 == var10.x && var9 == var10.z) {
                  return true;
               }
            }
         }

         return false;
      }
   }
}
