package sg;

import java.util.EnumSet;
import java.util.function.Predicate;

public class 衣э extends др implements Predicate {
   0Ф idleEntity;
   int idleTime;
   double lookX;
   double lookZ;

   public 衣э(0Ф var1) {
      this.idleEntity = var1;
      this.setMutexFlags(EnumSet.of(др$西.MOVE, др$西.LOOK));
   }

   @Override
   public void tick() {
      this.idleTime--;
      this.idleEntity
         .getLookController()
         .setLookPosition(this.idleEntity.getPosX() + this.lookX, this.idleEntity.getPosYEye(), this.idleEntity.getPosZ() + this.lookZ);
   }

   @Override
   public boolean shouldContinueExecuting() {
      return this.idleTime >= 0;
   }

   @Override
   public boolean shouldExecute() {
      return this.idleEntity.getRNG().nextFloat() < 0.02F;
   }

   @Override
   public void startExecuting() {
      double var1 = (Math.PI * 2) * this.idleEntity.getRNG().nextDouble();
      this.lookX = Math.cos(var1);
      this.lookZ = Math.sin(var1);
      this.idleTime = 20 + this.idleEntity.getRNG().nextInt(20);
   }
}
