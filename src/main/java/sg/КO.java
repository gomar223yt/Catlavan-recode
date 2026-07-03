package sg;

import com.google.common.collect.ImmutableMap;
import java.util.function.Predicate;

public class КO extends Юо implements Predicate {
   Predicate field_233906_b_;
   int field_233907_c_;
   float field_233908_d_;

   private нр func_233909_a_(ск var1) {
      return (нр)var1.getBrain().getMemory(кы.NEAREST_VISIBLE_WANTED_ITEM).get();
   }

   @Override
   protected boolean shouldExecute(Oм var1, ск var2) {
      return this.field_233906_b_.test(var2) && this.func_233909_a_(var2).isEntityInRange(var2, (double)this.field_233907_c_);
   }

   @Override
   protected void startExecuting(Oм var1, ск var2, long var3) {
      Ьи.setTargetEntity(var2, this.func_233909_a_(var2), this.field_233908_d_, 0);
   }

   public КO(Predicate var1, float var2, boolean var3, int var4) {
      super(
         ImmutableMap.of(
            кы.LOOK_TARGET, ро.REGISTERED, кы.WALK_TARGET, var3 ? ро.REGISTERED : ро.VALUE_ABSENT, кы.NEAREST_VISIBLE_WANTED_ITEM, ро.VALUE_PRESENT
         )
      );
      this.field_233906_b_ = var1;
      this.field_233907_c_ = var4;
      this.field_233908_d_ = var2;
   }

   public КO(float var1, boolean var2, int var3) {
      this(var0 -> true, var1, var2, var3);
   }
}
