package sg;

import com.mojang.serialization.Codec;

public class 9В extends Гь implements МЖ {
   @Override
   public Гь$西 getStartFactory() {
      return дг::new;
   }

   protected boolean func_230363_a_(Га var1, Чщ var2, long var3, Ъ9 var5, int var6, int var7, 1У var8, ъС var9, ЧП var10) {
      for (1У var12 : var2.getBiomes(var6 * 16 + 9, var1.func_230356_f_(), var7 * 16 + 9, 32)) {
         if (!var12.getGenerationSettings().hasStructure(this)) {
            return false;
         }
      }

      return true;
   }

   public _В/* $VF was: 9В*/(Codec var1) {
      super(var1);
   }

   @Override
   protected boolean func_230365_b_() {
      return false;
   }
}
