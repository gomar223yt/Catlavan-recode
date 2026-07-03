package sg;

import java.util.EnumSet;

public class Пы extends др {
   Тм tameable;
   да world;
   double followSpeed;
   诶М navigator;
   float minDist;
   float maxDist;
   boolean teleportToLeaves;
   ск owner;
   int timeToRecalcPath;
   float oldWaterCost;

   public Пы(Тм var1, double var2, float var4, float var5, boolean var6) {
      this.tameable = var1;
      this.world = var1.world;
      this.followSpeed = var2;
      this.navigator = var1.getNavigator();
      this.minDist = var4;
      this.maxDist = var5;
      this.teleportToLeaves = var6;
      this.setMutexFlags(EnumSet.of(др$西.MOVE, др$西.LOOK));
      if (!(var1.getNavigator() instanceof хЮ) && !(var1.getNavigator() instanceof ЮЖ)) {
         throw new IllegalArgumentException("Unsupported mob type for FollowOwnerGoal");
      }
   }

   private void tryToTeleportNearEntity() {
      цМ var1 = this.owner.getPosition();

      for (int var2 = 0; var2 < 10; var2++) {
         int var3 = this.getRandomNumber(-3, 3);
         int var4 = this.getRandomNumber(-1, 1);
         int var5 = this.getRandomNumber(-3, 3);
         boolean var6 = this.tryToTeleportToLocation(var1.getX() + var3, var1.getY() + var4, var1.getZ() + var5);
         if (var6) {
            return;
         }
      }
   }

   private boolean isTeleportFriendlyBlock(цМ var1) {
      lМ var2 = эЧ.func_237231_a_(this.world, var1.toMutable());
      if (var2 != lМ.WALKABLE) {
         return false;
      } else {
         йщ var3 = this.world.getBlockState(var1.down());
         if (!this.teleportToLeaves && var3.getBlock() instanceof ац) {
            return false;
         } else {
            цМ var4 = var1.subtract(this.tameable.getPosition());
            return this.world.hasNoCollisions(this.tameable, this.tameable.getBoundingBox().offset(var4));
         }
      }
   }

   @Override
   public void startExecuting() {
      this.timeToRecalcPath = 0;
      this.oldWaterCost = this.tameable.getPathPriority(lМ.WATER);
      this.tameable.setPathPriority(lМ.WATER, 0.0F);
   }

   private int getRandomNumber(int var1, int var2) {
      return this.tameable.getRNG().nextInt(var2 - var1 + 1) + var1;
   }

   @Override
   public boolean shouldContinueExecuting() {
      if (this.navigator.noPath()) {
         return false;
      } else {
         return this.tameable.isSitting() ? false : !(this.tameable.getDistanceSq(this.owner) <= (double)(this.maxDist * this.maxDist));
      }
   }

   private boolean tryToTeleportToLocation(int var1, int var2, int var3) {
      if (Math.abs((double)var1 - this.owner.getPosX()) < 2.0 && Math.abs((double)var3 - this.owner.getPosZ()) < 2.0) {
         return false;
      } else if (!this.isTeleportFriendlyBlock(new цМ(var1, var2, var3))) {
         return false;
      } else {
         this.tameable.setLocationAndAngles((double)var1 + 0.5, (double)var2, (double)var3 + 0.5, this.tameable.rotationYaw, this.tameable.rotationPitch);
         this.navigator.clearPath();
         return true;
      }
   }

   @Override
   public void resetTask() {
      this.owner = null;
      this.navigator.clearPath();
      this.tameable.setPathPriority(lМ.WATER, this.oldWaterCost);
   }

   @Override
   public boolean shouldExecute() {
      ск var1 = this.tameable.getOwner();
      if (var1 == null) {
         return false;
      } else if (var1.isSpectator()) {
         return false;
      } else if (this.tameable.isSitting()) {
         return false;
      } else if (this.tameable.getDistanceSq(var1) < (double)(this.minDist * this.minDist)) {
         return false;
      } else {
         this.owner = var1;
         return true;
      }
   }

   @Override
   public void tick() {
      this.tameable.getLookController().setLookPositionWithEntity(this.owner, 10.0F, (float)this.tameable.getVerticalFaceSpeed());
      if (--this.timeToRecalcPath <= 0) {
         this.timeToRecalcPath = 10;
         if (!this.tameable.getLeashed() && !this.tameable.isPassenger()) {
            if (this.tameable.getDistanceSq(this.owner) >= 144.0) {
               this.tryToTeleportNearEntity();
            } else {
               this.navigator.tryMoveToEntityLiving(this.owner, this.followSpeed);
            }
         }
      }
   }
}
