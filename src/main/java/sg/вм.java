package sg;

import java.lang.constant.Constable;
import java.util.EnumSet;

public class вм extends др implements Constable, Comparable {
   др inner;
   boolean running;
   int priority;

   @Override
   public void tick() {
      this.inner.tick();
   }

   @Override
   public void resetTask() {
      if (this.running) {
         this.running = false;
         this.inner.resetTask();
      }
   }

   public boolean isPreemptedBy(вм var1) {
      return this.isPreemptible() && var1.getPriority() < this.getPriority();
   }

   public др getGoal() {
      return this.inner;
   }

   @Override
   public int hashCode() {
      return this.inner.hashCode();
   }

   @Override
   public boolean isPreemptible() {
      return this.inner.isPreemptible();
   }

   public вм(int var1, др var2) {
      this.priority = var1;
      this.inner = var2;
   }

   @Override
   public void startExecuting() {
      if (!this.running) {
         this.running = true;
         this.inner.startExecuting();
      }
   }

   @Override
   public EnumSet getMutexFlags() {
      return this.inner.getMutexFlags();
   }

   public boolean isRunning() {
      return this.running;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else {
         return var1 != null && this.getClass() == var1.getClass() ? this.inner.equals(((вм)var1).inner) : false;
      }
   }

   @Override
   public boolean shouldExecute() {
      return this.inner.shouldExecute();
   }

   @Override
   public boolean shouldContinueExecuting() {
      return this.inner.shouldContinueExecuting();
   }

   public int getPriority() {
      return this.priority;
   }

   @Override
   public void setMutexFlags(EnumSet var1) {
      this.inner.setMutexFlags(var1);
   }
}
