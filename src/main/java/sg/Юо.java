package sg;

import it.unimi.dsi.fastutil.longs.Long2LongFunction;
import it.unimi.dsi.fastutil.longs.Long2LongMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.Function;
import java.util.function.LongUnaryOperator;

public abstract class Юо implements Function, it.unimi.dsi.fastutil.Function, LongUnaryOperator, Long2LongFunction, Map, Long2LongMap {
   Юо$西 status = Юо$西.STOPPED;
   int durationMin;
   int durationMax;
   long stopTime;
   Map requiredMemoryState;

   public final boolean start(Oм var1, ск var2, long var3) {
      if (this.hasRequiredMemories(var2) && this.shouldExecute(var1, var2)) {
         this.status = Юо$西.RUNNING;
         int var5 = this.durationMin + var1.getRandom().nextInt(this.durationMax + 1 - this.durationMin);
         this.stopTime = var3 + (long)var5;
         this.startExecuting(var1, var2, var3);
         return true;
      } else {
         return false;
      }
   }

   public final void tick(Oм var1, ск var2, long var3) {
      if (!this.isTimedOut(var3) && this.shouldContinueExecuting(var1, var2, var3)) {
         this.updateTask(var1, var2, var3);
      } else {
         this.stop(var1, var2, var3);
      }
   }

   protected void resetTask(Oм var1, ск var2, long var3) {
   }

   protected void startExecuting(Oм var1, ск var2, long var3) {
   }

   protected boolean isTimedOut(long var1) {
      return var1 > this.stopTime;
   }

   public Юо(Map var1, int var2) {
      this(var1, var2, var2);
   }

   protected boolean shouldContinueExecuting(Oм var1, ск var2, long var3) {
      return false;
   }

   protected boolean shouldExecute(Oм var1, ск var2) {
      return true;
   }

   public final void stop(Oм var1, ск var2, long var3) {
      this.status = Юо$西.STOPPED;
      this.resetTask(var1, var2, var3);
   }

   @Override
   public String toString() {
      return this.getClass().getSimpleName();
   }

   public Юо$西 getStatus() {
      return this.status;
   }

   protected void updateTask(Oм var1, ск var2, long var3) {
   }

   private boolean hasRequiredMemories(ск var1) {
      for (Entry var3 : this.requiredMemoryState.entrySet()) {
         кы var4 = (кы)var3.getKey();
         ро var5 = (ро)var3.getValue();
         if (!var1.getBrain().hasMemory(var4, var5)) {
            return false;
         }
      }

      return true;
   }

   public Юо(Map var1, int var2, int var3) {
      this.durationMin = var2;
      this.durationMax = var3;
      this.requiredMemoryState = var1;
   }

   public Юо(Map var1) {
      this(var1, 60);
   }
}
