package sg;

import com.google.common.collect.ImmutableList;
import com.mojang.serialization.Codec;
import java.util.List;

public class л6 extends Гь implements МЖ {
   List MONUMENT_ENEMIES;

   @Override
   public Гь$西 getStartFactory() {
      return 2б::new;
   }

   protected boolean func_230363_a_(Га var1, Чщ var2, long var3, Ъ9 var5, int var6, int var7, 1У var8, ъС var9, ЧП var10) {
      for (1У var12 : var2.getBiomes(var6 * 16 + 9, var1.func_230356_f_(), var7 * 16 + 9, 16)) {
         if (!var12.getGenerationSettings().hasStructure(this)) {
            return false;
         }
      }

      for (1У var14 : var2.getBiomes(var6 * 16 + 9, var1.func_230356_f_(), var7 * 16 + 9, 29)) {
         if (var14.getCategory() != 1У$ы.OCEAN && var14.getCategory() != 1У$ы.RIVER) {
            return false;
         }
      }

      return true;
   }

   public л6(Codec var1) {
      super(var1);
   }

   @Override
   public List getSpawnList() {
      return MONUMENT_ENEMIES;
   }

   @Override
   protected boolean func_230365_b_() {
      return false;
   }

   public static void _1/* $VF was: 21*/() {
      MONUMENT_ENEMIES = ImmutableList.of(new д6$ф(1Х.GUARDIAN, 1, 2, 4));
   }
}
