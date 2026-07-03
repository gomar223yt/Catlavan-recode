package sg;

import catlavan.util.McContextHolder;

class ЦЫ extends зЯ implements McContextHolder {
   0Ф mob;
   float yRot;
   зЯ$西 action;
   double speed;
   int jumpDelay;
   05 slime;
   boolean isAggressive;

   @Override
   public void tick() {
      this.mob.rotationYaw = this.limitAngle(this.mob.rotationYaw, this.yRot, 90.0F);
      this.mob.rotationYawHead = this.mob.rotationYaw;
      this.mob.renderYawOffset = this.mob.rotationYaw;
      if (this.action != зЯ$西.MOVE_TO) {
         this.mob.setMoveForward(0.0F);
      } else {
         this.action = зЯ$西.WAIT;
         if (this.mob.isOnGround()) {
            this.mob.setAIMoveSpeed((float)(this.speed * this.mob.getAttributeValue(Эч.MOVEMENT_SPEED)));
            if (this.jumpDelay-- <= 0) {
               this.jumpDelay = this.slime.getJumpDelay();
               if (this.isAggressive) {
                  this.jumpDelay /= 3;
               }

               this.slime.getJumpController().setJumping();
               if (this.slime.makesSoundOnJump()) {
                  this.slime.playSound(this.slime.getJumpSound(), this.slime.getSoundVolume(), this.slime.func_234304_m_());
               }
            } else {
               this.slime.moveStrafing = 0.0F;
               this.slime.moveForward = 0.0F;
               this.mob.setAIMoveSpeed(0.0F);
            }
         } else {
            this.mob.setAIMoveSpeed((float)(this.speed * this.mob.getAttributeValue(Эч.MOVEMENT_SPEED)));
         }
      }
   }

   public ЦЫ(05 var1) {
      super(var1);
      this.slime = var1;
      this.yRot = 180.0F * var1.rotationYaw / (float) Math.PI;
   }

   public void setDirection(float var1, boolean var2) {
      this.yRot = var1;
      this.isAggressive = var2;
   }

   public void setSpeed(double var1) {
      this.speed = var1;
      this.action = зЯ$西.MOVE_TO;
   }
}
