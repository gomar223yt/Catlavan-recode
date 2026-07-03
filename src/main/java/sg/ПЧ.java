package sg;

import com.google.common.collect.ImmutableMap;

public class ПЧ extends Юо {
   protected boolean shouldContinueExecuting(Oм var1, 0Ф var2, long var3) {
      return var2.getBrain().getMemory(кы.LOOK_TARGET).filter(var1x -> var1x.isVisibleTo(var2)).isPresent();
   }

   protected void resetTask(Oм var1, 0Ф var2, long var3) {
      var2.getBrain().removeMemory(кы.LOOK_TARGET);
   }

   protected void updateTask(Oм var1, 0Ф var2, long var3) {
      var2.getBrain().getMemory(кы.LOOK_TARGET).ifPresent(var1x -> var2.getLookController().setLookPosition(var1x.getPos()));
   }

   public ПЧ(int var1, int var2) {
      super(ImmutableMap.of(кы.LOOK_TARGET, ро.VALUE_PRESENT), var1, var2);
   }
}
