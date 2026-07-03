package sg;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class 1П extends Юо implements Predicate {
   西й field_220417_c;
   к8 field_220419_e = new к8();
   ФO field_220418_d;
   Set field_220416_b;

   @Override
   protected void startExecuting(Oм var1, ск var2, long var3) {
      this.field_220417_c.func_220628_a(this.field_220419_e);
      this.field_220418_d.func_220630_a(this.field_220419_e, var1, var2, var3);
   }

   @Override
   protected boolean shouldContinueExecuting(Oм var1, ск var2, long var3) {
      return this.field_220419_e
         .func_220655_b()
         .filter(var0 -> var0.getStatus() == Юо$西.RUNNING)
         .anyMatch(var4 -> var4.shouldContinueExecuting(var1, var2, var3));
   }

   @Override
   public String toString() {
      Set var1 = this.field_220419_e.func_220655_b().filter(var0 -> var0.getStatus() == Юо$西.RUNNING).collect(Collectors.toSet());
      return "(" + this.getClass().getSimpleName() + "): " + var1;
   }

   @Override
   protected void updateTask(Oм var1, ск var2, long var3) {
      this.field_220419_e.func_220655_b().filter(var0 -> var0.getStatus() == Юо$西.RUNNING).forEach(var4 -> var4.tick(var1, var2, var3));
   }

   @Override
   protected void resetTask(Oм var1, ск var2, long var3) {
      this.field_220419_e.func_220655_b().filter(var0 -> var0.getStatus() == Юо$西.RUNNING).forEach(var4 -> var4.stop(var1, var2, var3));
      this.field_220416_b.forEach(var2.getBrain()::removeMemory);
   }

   public _П/* $VF was: 1П*/(Map var1, Set var2, 西й var3, ФO var4, List var5) {
      super(var1);
      this.field_220416_b = var2;
      this.field_220417_c = var3;
      this.field_220418_d = var4;
      var5.forEach(var1x -> this.field_220419_e.func_226313_a_((Юо)var1x.getFirst(), (Integer)var1x.getSecond()));
   }

   @Override
   protected boolean isTimedOut(long var1) {
      return false;
   }
}
