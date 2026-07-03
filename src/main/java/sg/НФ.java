package sg;

import com.google.common.collect.ImmutableMap;
import java.util.List;
import java.util.function.Predicate;

public class НФ extends Юо implements Predicate {
   Predicate field_220450_e;
   1Х field_220448_c;
   float field_220447_b;
   int field_220449_d;
   int field_220446_a;
   Predicate field_220451_f;
   кы field_220452_g;

   private boolean func_233913_a_(ск var1) {
      List var2 = (List)var1.getBrain().getMemory(кы.VISIBLE_MOBS).get();
      return var2.stream().anyMatch(this::func_233914_b_);
   }

   @Override
   protected void startExecuting(Oм var1, ск var2, long var3) {
      ЭО var5 = var2.getBrain();
      var5.getMemory(кы.VISIBLE_MOBS)
         .ifPresent(
            var3x -> var3x.stream()
                  .filter(var1xx -> this.field_220448_c.equals(var1xx.getType()))
                  .map(var0 -> (ск)var0)
                  .filter(var2xx -> var2xx.getDistanceSq(var2) <= (double)this.field_220449_d)
                  .filter(this.field_220450_e)
                  .findFirst()
                  .ifPresent(var2xx -> {
                     var5.setMemory(this.field_220452_g, var2xx);
                     var5.setMemory(кы.LOOK_TARGET, new 90(var2xx, true));
                     var5.setMemory(кы.WALK_TARGET, new lИ(new 90(var2xx, false), this.field_220447_b, this.field_220446_a));
                  })
         );
   }

   public static НФ func_220445_a(1Х var0, int var1, кы var2, float var3, int var4) {
      return new НФ(var0, var1, var0x -> true, var0x -> true, var2, var3, var4);
   }

   public НФ(1Х var1, int var2, Predicate var3, Predicate var4, кы var5, float var6, int var7) {
      super(ImmutableMap.of(кы.LOOK_TARGET, ро.REGISTERED, кы.WALK_TARGET, ро.VALUE_ABSENT, кы.VISIBLE_MOBS, ро.VALUE_PRESENT));
      this.field_220448_c = var1;
      this.field_220447_b = var6;
      this.field_220449_d = var2 * var2;
      this.field_220446_a = var7;
      this.field_220450_e = var4;
      this.field_220451_f = var3;
      this.field_220452_g = var5;
   }

   @Override
   protected boolean shouldExecute(Oм var1, ск var2) {
      return this.field_220451_f.test(var2) && this.func_233913_a_(var2);
   }

   private boolean func_233914_b_(ск var1) {
      return this.field_220448_c.equals(var1.getType()) && this.field_220450_e.test(var1);
   }
}
