package sg;

import java.util.EnumSet;
import java.util.function.Function;

public class у0 extends др implements Function {
   Гл creature;
   double randPosX;
   double randPosY;
   double randPosZ;
   double speed;
   boolean running;

   @Override
   public void startExecuting() {
      this.creature.getNavigator().tryMoveToXYZ(this.randPosX, this.randPosY, this.randPosZ, this.speed);
      this.running = true;
   }

   public boolean isRunning() {
      return this.running;
   }

   public у0(Гл var1, double var2) {
      this.creature = var1;
      this.speed = var2;
      this.setMutexFlags(EnumSet.of(др$西.MOVE));
   }

   protected цМ getRandPos(O0 var1, ЪЮ var2, int var3, int var4) {
      цМ var5 = var2.getPosition();
      int var6 = var5.getX();
      int var7 = var5.getY();
      int var8 = var5.getZ();
      float var9 = (float)(var3 * var3 * var4 * 2);
      цМ var10 = null;
      цМ$Л var11 = new цМ$Л();

      for (int var12 = var6 - var3; var12 <= var6 + var3; var12++) {
         for (int var13 = var7 - var4; var13 <= var7 + var4; var13++) {
            for (int var14 = var8 - var3; var14 <= var8 + var3; var14++) {
               var11.setPos(var12, var13, var14);
               if (var1.getFluidState(var11).isTagged(оI.WATER)) {
                  float var15 = (float)((var12 - var6) * (var12 - var6) + (var13 - var7) * (var13 - var7) + (var14 - var8) * (var14 - var8));
                  if (var15 < var9) {
                     var9 = var15;
                     var10 = new цМ(var11);
                  }
               }
            }
         }
      }

      return var10;
   }

   @Override
   public boolean shouldContinueExecuting() {
      return !this.creature.getNavigator().noPath();
   }

   @Override
   public boolean shouldExecute() {
      if (this.creature.getRevengeTarget() == null && !this.creature.isBurning()) {
         return false;
      } else {
         if (this.creature.isBurning()) {
            цМ var1 = this.getRandPos(this.creature.world, this.creature, 5, 4);
            if (var1 != null) {
               this.randPosX = (double)var1.getX();
               this.randPosY = (double)var1.getY();
               this.randPosZ = (double)var1.getZ();
               return true;
            }
         }

         return this.findRandomPosition();
      }
   }

   protected boolean findRandomPosition() {
      Ды var1 = е7.findRandomTarget(this.creature, 5, 4);
      if (var1 == null) {
         return false;
      } else {
         this.randPosX = var1.x;
         this.randPosY = var1.y;
         this.randPosZ = var1.z;
         return true;
      }
   }

   @Override
   public void resetTask() {
      this.running = false;
   }
}
