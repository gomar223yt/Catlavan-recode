package sg;

import java.util.EnumSet;
import java.util.function.Predicate;

public class ЮЬ extends др implements Predicate {
   Гл creature;
   double speed;
   int executionChance;
   boolean field_234053_h_;
   double x;
   double y;
   double z;
   boolean mustUpdate;

   public ЮЬ(Гл var1, double var2, int var4, boolean var5) {
      this.creature = var1;
      this.speed = var2;
      this.executionChance = var4;
      this.field_234053_h_ = var5;
      this.setMutexFlags(EnumSet.of(др$西.MOVE));
   }

   public void setExecutionChance(int var1) {
      this.executionChance = var1;
   }

   @Override
   public void startExecuting() {
      this.creature.getNavigator().tryMoveToXYZ(this.x, this.y, this.z, this.speed);
   }

   @Override
   public void resetTask() {
      this.creature.getNavigator().clearPath();
      super.resetTask();
   }

   public ЮЬ(Гл var1, double var2, int var4) {
      this(var1, var2, var4, true);
   }

   @Override
   public boolean shouldExecute() {
      if (this.creature.isBeingRidden()) {
         return false;
      } else {
         if (!this.mustUpdate) {
            if (this.field_234053_h_ && this.creature.getIdleTime() >= 100) {
               return false;
            }

            if (this.creature.getRNG().nextInt(this.executionChance) != 0) {
               return false;
            }
         }

         Ды var1 = this.getPosition();
         if (var1 == null) {
            return false;
         } else {
            this.x = var1.x;
            this.y = var1.y;
            this.z = var1.z;
            this.mustUpdate = false;
            return true;
         }
      }
   }

   public ЮЬ(Гл var1, double var2) {
      this(var1, var2, 120);
   }

   public void makeUpdate() {
      this.mustUpdate = true;
   }

   protected Ды getPosition() {
      return е7.findRandomTarget(this.creature, 10, 7);
   }

   @Override
   public boolean shouldContinueExecuting() {
      return !this.creature.getNavigator().noPath() && !this.creature.isBeingRidden();
   }
}
