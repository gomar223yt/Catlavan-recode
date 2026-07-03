package sg;

import com.google.common.collect.ImmutableMap;
import java.util.function.Function;

public class 8К extends Юо implements Function {
   float field_233958_c_;
   int field_233959_d_;
   Function field_233960_e_;
   кы field_233957_b_;

   public static 8К func_233965_b_(кы var0, float var1, int var2, boolean var3) {
      return new 8К(var0, var1, var2, var3, ЪЮ::getPositionVec);
   }

   protected void startExecuting(Oм var1, Гл var2, long var3) {
      func_233962_a_(var2, this.func_233961_a_(var2), this.field_233958_c_);
   }

   public static 8К func_233963_a_(кы var0, float var1, int var2, boolean var3) {
      return new 8К(var0, var1, var2, var3, Ды::copyCenteredHorizontally);
   }

   protected boolean shouldExecute(Oм var1, Гл var2) {
      return this.func_233964_b_(var2) ? false : var2.getPositionVec().isWithinDistanceOf(this.func_233961_a_(var2), (double)this.field_233959_d_);
   }

   private Ды func_233961_a_(Гл var1) {
      return (Ды)this.field_233960_e_.apply(var1.getBrain().getMemory(this.field_233957_b_).get());
   }

   private boolean func_233964_b_(Гл var1) {
      if (!var1.getBrain().hasMemory(кы.WALK_TARGET)) {
         return false;
      } else {
         lИ var2 = (lИ)var1.getBrain().getMemory(кы.WALK_TARGET).get();
         if (var2.getSpeed() != this.field_233958_c_) {
            return false;
         } else {
            Ды var3 = var2.getTarget().getPos().subtract(var1.getPositionVec());
            Ды var4 = this.func_233961_a_(var1).subtract(var1.getPositionVec());
            return var3.dotProduct(var4) < 0.0;
         }
      }
   }

   public _К/* $VF was: 8К*/(кы var1, float var2, int var3, boolean var4, Function var5) {
      super(ImmutableMap.of(кы.WALK_TARGET, var4 ? ро.REGISTERED : ро.VALUE_ABSENT, var1, ро.VALUE_PRESENT));
      this.field_233957_b_ = var1;
      this.field_233958_c_ = var2;
      this.field_233959_d_ = var3;
      this.field_233960_e_ = var5;
   }

   private static void func_233962_a_(Гл var0, Ды var1, float var2) {
      for (int var3 = 0; var3 < 10; var3++) {
         Ды var4 = е7.func_223548_b(var0, 16, 7, var1);
         if (var4 != null) {
            var0.getBrain().setMemory(кы.WALK_TARGET, new lИ(var4, var2, 0));
            return;
         }
      }
   }
}
