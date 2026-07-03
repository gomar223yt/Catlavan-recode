package sg;

import com.google.common.collect.ImmutableMap;
import java.util.function.Function;

public class йС extends Юо implements Function {
   float field_220543_a;
   int field_220544_b;

   public йС(float var1, int var2) {
      super(ImmutableMap.of(кы.WALK_TARGET, ро.VALUE_ABSENT, кы.LOOK_TARGET, ро.VALUE_PRESENT));
      this.field_220543_a = var1;
      this.field_220544_b = var2;
   }

   @Override
   protected void startExecuting(Oм var1, ск var2, long var3) {
      ЭО var5 = var2.getBrain();
      西I var6 = (西I)var5.getMemory(кы.LOOK_TARGET).get();
      var5.setMemory(кы.WALK_TARGET, new lИ(var6, this.field_220543_a, this.field_220544_b));
   }
}
