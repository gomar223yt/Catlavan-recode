package sg;

import com.google.common.collect.ImmutableMap;
import java.util.Optional;
import java.util.function.ToDoubleFunction;

public class О9 extends Юо implements ToDoubleFunction {
   int hidingDuration;
   int field_220538_b;
   int hidingDistance;

   @Override
   protected void startExecuting(Oм var1, ск var2, long var3) {
      ЭО var5 = var2.getBrain();
      Optional var6 = var5.getMemory(кы.HEARD_BELL_TIME);
      boolean var7 = (Long)var6.get() + 300L <= var3;
      if (this.hidingDuration <= this.field_220538_b && !var7) {
         цМ var8 = ((ъ5)var5.getMemory(кы.HIDING_PLACE).get()).getPos();
         if (var8.withinDistance(var2.getPosition(), (double)this.hidingDistance)) {
            this.hidingDuration++;
         }
      } else {
         var5.removeMemory(кы.HEARD_BELL_TIME);
         var5.removeMemory(кы.HIDING_PLACE);
         var5.updateActivity(var1.getDayTime(), var1.getGameTime());
         this.hidingDuration = 0;
      }
   }

   public О9(int var1, int var2) {
      super(ImmutableMap.of(кы.HIDING_PLACE, ро.VALUE_PRESENT, кы.HEARD_BELL_TIME, ро.VALUE_PRESENT));
      this.field_220538_b = var1 * 20;
      this.hidingDuration = 0;
      this.hidingDistance = var2;
   }
}
