package sg;

import java.util.Random;
import java.util.function.LongFunction;

class 4Й implements LongFunction {
   long field_241367_b_;
   long field_241368_c_;
   int field_241369_d_;
   Random field_241366_a_;

   public boolean func_241371_b_(long var1) {
      return var1 - this.field_241367_b_ < 400L;
   }

   @Override
   public String toString() {
      return "RetryMarker{, previousAttemptAt="
         + this.field_241367_b_
         + ", nextScheduledAttemptAt="
         + this.field_241368_c_
         + ", currentDelay="
         + this.field_241369_d_
         + "}";
   }

   public boolean func_241372_c_(long var1) {
      return var1 >= this.field_241368_c_;
   }

   public void func_241370_a_(long var1) {
      this.field_241367_b_ = var1;
      int var3 = this.field_241369_d_ + this.field_241366_a_.nextInt(40) + 40;
      this.field_241369_d_ = Math.min(var3, 400);
      this.field_241368_c_ = var1 + (long)this.field_241369_d_;
   }

   _Й/* $VF was: 4Й*/(Random var1, long var2) {
      this.field_241366_a_ = var1;
      this.func_241370_a_(var2);
   }
}
