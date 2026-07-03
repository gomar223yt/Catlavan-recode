package sg;

import java.util.EnumSet;
import java.util.function.Consumer;

public abstract class др implements Consumer {
   EnumSet flags = EnumSet.noneOf(др$西.class);

   public void resetTask() {
   }

   public abstract boolean shouldExecute();

   public boolean shouldContinueExecuting() {
      return this.shouldExecute();
   }

   public void startExecuting() {
   }

   public boolean isPreemptible() {
      return true;
   }

   @Override
   public String toString() {
      return this.getClass().getSimpleName();
   }

   public void tick() {
   }

   public void setMutexFlags(EnumSet var1) {
      this.flags.clear();
      this.flags.addAll(var1);
   }

   public EnumSet getMutexFlags() {
      return this.flags;
   }
}
