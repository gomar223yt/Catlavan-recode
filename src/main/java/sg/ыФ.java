package sg;

import java.util.function.Predicate;

class ыФ extends Ки implements Predicate {
   _Г cat;

   @Override
   public boolean shouldContinueExecuting() {
      return !this.cat.isTamed() && super.shouldContinueExecuting();
   }

   public ыФ(_Г var1, Class var2, float var3, double var4, double var6) {
      super(var1, var2, var3, var4, var6, 诶А.CAN_AI_TARGET::test);
      this.cat = var1;
   }

   @Override
   public boolean shouldExecute() {
      return !this.cat.isTamed() && super.shouldExecute();
   }
}
