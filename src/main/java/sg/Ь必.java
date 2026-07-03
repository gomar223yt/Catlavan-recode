package sg;

import com.google.common.collect.ImmutableMap;
import java.util.Optional;
import java.util.function.Predicate;

public class Ь必 extends Юо implements Predicate {
   кы field_220581_a;
   float field_242306_e;
   int field_220582_b;
   int field_220583_c;
   long field_220584_d;

   public Ь必(кы var1, float var2, int var3, int var4) {
      super(ImmutableMap.of(кы.WALK_TARGET, ро.REGISTERED, var1, ро.VALUE_PRESENT));
      this.field_220581_a = var1;
      this.field_242306_e = var2;
      this.field_220582_b = var3;
      this.field_220583_c = var4;
   }

   protected void startExecuting(Oм var1, Гл var2, long var3) {
      if (var3 > this.field_220584_d) {
         ЭО var5 = var2.getBrain();
         Optional var6 = var5.getMemory(this.field_220581_a);
         var6.ifPresent(var2x -> var5.setMemory(кы.WALK_TARGET, new lИ(var2x.getPos(), this.field_242306_e, this.field_220582_b)));
         this.field_220584_d = var3 + 80L;
      }
   }

   protected boolean shouldExecute(Oм var1, Гл var2) {
      Optional var3 = var2.getBrain().getMemory(this.field_220581_a);
      return var3.isPresent()
         && var1.getDimensionKey() == ((ъ5)var3.get()).getDimension()
         && ((ъ5)var3.get()).getPos().withinDistance(var2.getPositionVec(), (double)this.field_220583_c);
   }
}
