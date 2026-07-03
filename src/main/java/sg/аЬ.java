package sg;

import com.google.common.collect.ImmutableMap;
import java.util.Optional;

public class аЬ extends Юо {
   кы field_220565_a;
   float field_242305_e;
   int field_220567_c;
   long field_220566_b;

   public аЬ(кы var1, float var2, int var3) {
      super(ImmutableMap.of(кы.WALK_TARGET, ро.REGISTERED, var1, ро.VALUE_PRESENT));
      this.field_220565_a = var1;
      this.field_242305_e = var2;
      this.field_220567_c = var3;
   }

   protected void startExecuting(Oм var1, Гл var2, long var3) {
      if (var3 > this.field_220566_b) {
         Optional var5 = Optional.ofNullable(е7.getLandPos(var2, 8, 6));
         var2.getBrain().setMemory(кы.WALK_TARGET, var5.map(var1x -> new lИ(var1x, this.field_242305_e, 1)));
         this.field_220566_b = var3 + 180L;
      }
   }

   protected boolean shouldExecute(Oм var1, Гл var2) {
      Optional var3 = var2.getBrain().getMemory(this.field_220565_a);
      return var3.isPresent()
         && var1.getDimensionKey() == ((ъ5)var3.get()).getDimension()
         && ((ъ5)var3.get()).getPos().withinDistance(var2.getPositionVec(), (double)this.field_220567_c);
   }
}
