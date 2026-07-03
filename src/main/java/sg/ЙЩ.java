package sg;

import java.util.EnumSet;

public class ЙЩ extends др {
   int field_234037_i_;
   Гл attacker;
   long field_220720_k;
   жИ path;
   int attackInterval = 20;
   double speedTowardsTarget;
   boolean longMemory;
   int delayCounter;
   double targetX;
   double targetY;
   double targetZ;

   protected int func_234041_j_() {
      return this.field_234037_i_;
   }

   @Override
   public boolean shouldExecute() {
      long var1 = this.attacker.world.getGameTime();
      if (var1 - this.field_220720_k < 20L) {
         return false;
      } else {
         this.field_220720_k = var1;
         ск var3 = this.attacker.getAttackTarget();
         if (var3 == null) {
            return false;
         } else if (!var3.isAlive()) {
            return false;
         } else {
            this.path = this.attacker.getNavigator().getPathToEntity(var3, 0);
            return this.path != null ? true : this.getAttackReachSqr(var3) >= this.attacker.getDistanceSq(var3.getPosX(), var3.getPosY(), var3.getPosZ());
         }
      }
   }

   public ЙЩ(Гл var1, double var2, boolean var4) {
      this.attacker = var1;
      this.speedTowardsTarget = var2;
      this.longMemory = var4;
      this.setMutexFlags(EnumSet.of(др$西.MOVE, др$西.LOOK));
   }

   protected void func_234039_g_() {
      this.field_234037_i_ = 20;
   }

   @Override
   public boolean shouldContinueExecuting() {
      ск var1 = this.attacker.getAttackTarget();
      if (var1 == null) {
         return false;
      } else if (!var1.isAlive()) {
         return false;
      } else if (!this.longMemory) {
         return !this.attacker.getNavigator().noPath();
      } else {
         return !this.attacker.isWithinHomeDistanceFromPosition(var1.getPosition())
            ? false
            : !(var1 instanceof М3) || !var1.isSpectator() && !((М3)var1).isCreative();
      }
   }

   @Override
   public void tick() {
      ск var1 = this.attacker.getAttackTarget();
      this.attacker.getLookController().setLookPositionWithEntity(var1, 30.0F, 30.0F);
      double var2 = this.attacker.getDistanceSq(var1.getPosX(), var1.getPosY(), var1.getPosZ());
      this.delayCounter = Math.max(this.delayCounter - 1, 0);
      if ((this.longMemory || this.attacker.getEntitySenses().canSee(var1))
         && this.delayCounter <= 0
         && (
            this.targetX == 0.0 && this.targetY == 0.0 && this.targetZ == 0.0
               || var1.getDistanceSq(this.targetX, this.targetY, this.targetZ) >= 1.0
               || this.attacker.getRNG().nextFloat() < 0.05F
         )) {
         this.targetX = var1.getPosX();
         this.targetY = var1.getPosY();
         this.targetZ = var1.getPosZ();
         this.delayCounter = 4 + this.attacker.getRNG().nextInt(7);
         if (var2 > 1024.0) {
            this.delayCounter += 10;
         } else if (var2 > 256.0) {
            this.delayCounter += 5;
         }

         if (!this.attacker.getNavigator().tryMoveToEntityLiving(var1, this.speedTowardsTarget)) {
            this.delayCounter += 15;
         }
      }

      this.field_234037_i_ = Math.max(this.field_234037_i_ - 1, 0);
      this.checkAndPerformAttack(var1, var2);
   }

   protected void checkAndPerformAttack(ск var1, double var2) {
      double var4 = this.getAttackReachSqr(var1);
      if (var2 <= var4 && this.field_234037_i_ <= 0) {
         this.func_234039_g_();
         this.attacker.swingArm(ф.MAIN_HAND);
         this.attacker.attackEntityAsMob(var1);
      }
   }

   @Override
   public void startExecuting() {
      this.attacker.getNavigator().setPath(this.path, this.speedTowardsTarget);
      this.attacker.setAggroed(true);
      this.delayCounter = 0;
      this.field_234037_i_ = 0;
   }

   @Override
   public void resetTask() {
      ск var1 = this.attacker.getAttackTarget();
      if (!诶А.CAN_AI_TARGET.test(var1)) {
         this.attacker.setAttackTarget((ск)null);
      }

      this.attacker.setAggroed(false);
      this.attacker.getNavigator().clearPath();
   }

   protected int func_234042_k_() {
      return 20;
   }

   protected boolean func_234040_h_() {
      return this.field_234037_i_ <= 0;
   }

   protected double getAttackReachSqr(ск var1) {
      return (double)(this.attacker.getWidth() * 2.0F * this.attacker.getWidth() * 2.0F + var1.getWidth());
   }
}
