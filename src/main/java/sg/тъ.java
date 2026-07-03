package sg;

import com.google.common.collect.ImmutableMap;
import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;

public class тъ extends Юо implements Predicate {
   long field_220578_f;
   ъ5 field_220579_g;
   float field_220575_c;
   int field_220576_d;
   кы field_220573_a;
   кы field_220574_b;
   int field_220577_e;

   protected void startExecuting(Oм var1, йИ var2, long var3) {
      if (var3 > this.field_220578_f && this.field_220579_g != null) {
         var2.getBrain().setMemory(кы.WALK_TARGET, new lИ(this.field_220579_g.getPos(), this.field_220575_c, this.field_220576_d));
         this.field_220578_f = var3 + 100L;
      }
   }

   protected boolean shouldExecute(Oм var1, йИ var2) {
      Optional var3 = var2.getBrain().getMemory(this.field_220573_a);
      Optional var4 = var2.getBrain().getMemory(this.field_220574_b);
      if (var3.isPresent() && var4.isPresent()) {
         List var5 = (List)var3.get();
         if (!var5.isEmpty()) {
            this.field_220579_g = (ъ5)var5.get(var1.getRandom().nextInt(var5.size()));
            return this.field_220579_g != null
               && var1.getDimensionKey() == this.field_220579_g.getDimension()
               && ((ъ5)var4.get()).getPos().withinDistance(var2.getPositionVec(), (double)this.field_220577_e);
         }
      }

      return false;
   }

   public тъ(кы var1, float var2, int var3, int var4, кы var5) {
      super(ImmutableMap.of(кы.WALK_TARGET, ро.REGISTERED, var1, ро.VALUE_PRESENT, var5, ро.VALUE_PRESENT));
      this.field_220573_a = var1;
      this.field_220575_c = var2;
      this.field_220576_d = var3;
      this.field_220577_e = var4;
      this.field_220574_b = var5;
   }
}
