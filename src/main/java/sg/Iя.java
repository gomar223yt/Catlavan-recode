package sg;

import com.google.common.collect.ImmutableMap;
import java.util.function.Predicate;

public class Iя extends Юо implements Predicate {
   float field_225445_a;
   int field_225446_b;

   protected boolean shouldExecute(Oм var1, йИ var2) {
      return !var1.isVillage(var2.getPosition());
   }

   public Iя(float var1, int var2) {
      super(ImmutableMap.of(кы.WALK_TARGET, ро.VALUE_ABSENT));
      this.field_225445_a = var1;
      this.field_225446_b = var2;
   }

   protected void startExecuting(Oм var1, йИ var2, long var3) {
      М1 var5 = var1.getPointOfInterestManager();
      int var6 = var5.sectionsToVillage(Гд.from(var2.getPosition()));
      Ды var7 = null;

      for (int var8 = 0; var8 < 5; var8++) {
         Ды var9 = е7.func_221024_a(var2, 15, 7, var1x -> (double)(-var1.sectionsToVillage(Гд.from(var1x))));
         if (var9 != null) {
            int var10 = var5.sectionsToVillage(Гд.from(new цМ(var9)));
            if (var10 < var6) {
               var7 = var9;
               break;
            }

            if (var10 == var6) {
               var7 = var9;
            }
         }
      }

      if (var7 != null) {
         var2.getBrain().setMemory(кы.WALK_TARGET, new lИ(var7, this.field_225445_a, this.field_225446_b));
      }
   }
}
