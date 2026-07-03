package sg;

import java.lang.constant.Constable;

public class зЯ implements Constable, Comparable {
   double posZ;
   double posX;
   зЯ$西 action = зЯ$西.WAIT;
   0Ф mob;
   double speed;
   double posY;
   float moveForward;
   float moveStrafe;

   protected float limitAngle(float var1, float var2, float var3) {
      float var4 = УХ.wrapDegrees(var2 - var1);
      if (var4 > var3) {
         var4 = var3;
      }

      if (var4 < -var3) {
         var4 = -var3;
      }

      float var5 = var1 + var4;
      if (var5 < 0.0F) {
         var5 += 360.0F;
      } else if (var5 > 360.0F) {
         var5 -= 360.0F;
      }

      return var5;
   }

   public double getZ() {
      return this.posZ;
   }

   public double getX() {
      return this.posX;
   }

   public зЯ(0Ф var1) {
      this.mob = var1;
   }

   public boolean isUpdating() {
      return this.action == зЯ$西.MOVE_TO;
   }

   public double getSpeed() {
      return this.speed;
   }

   public double getY() {
      return this.posY;
   }

   public void tick() {
      if (this.action == зЯ$西.STRAFE) {
         float var1 = (float)this.mob.getAttributeValue(Эч.MOVEMENT_SPEED);
         float var2 = (float)this.speed * var1;
         float var3 = this.moveForward;
         float var4 = this.moveStrafe;
         float var5 = УХ.sqrt(var3 * var3 + var4 * var4);
         if (var5 < 1.0F) {
            var5 = 1.0F;
         }

         var5 = var2 / var5;
         var3 *= var5;
         var4 *= var5;
         float var6 = УХ.sin(this.mob.rotationYaw * (float) (Math.PI / 180.0));
         float var7 = УХ.cos(this.mob.rotationYaw * (float) (Math.PI / 180.0));
         float var8 = var3 * var7 - var4 * var6;
         float var9 = var4 * var7 + var3 * var6;
         if (!this.func_234024_b_(var8, var9)) {
            this.moveForward = 1.0F;
            this.moveStrafe = 0.0F;
         }

         this.mob.setAIMoveSpeed(var2);
         this.mob.setMoveForward(this.moveForward);
         this.mob.setMoveStrafing(this.moveStrafe);
         this.action = зЯ$西.WAIT;
      } else if (this.action == зЯ$西.MOVE_TO) {
         this.action = зЯ$西.WAIT;
         double var14 = this.posX - this.mob.getPosX();
         double var16 = this.posZ - this.mob.getPosZ();
         double var19 = this.posY - this.mob.getPosY();
         double var20 = var14 * var14 + var19 * var19 + var16 * var16;
         if (var20 < 2.5000003E-7F) {
            this.mob.setMoveForward(0.0F);
            return;
         }

         float var21 = (float)(УХ.atan2(var16, var14) * 180.0F / (float)Math.PI) - 90.0F;
         this.mob.rotationYaw = this.limitAngle(this.mob.rotationYaw, var21, 90.0F);
         this.mob.setAIMoveSpeed((float)(this.speed * this.mob.getAttributeValue(Эч.MOVEMENT_SPEED)));
         цМ var10 = this.mob.getPosition();
         йщ var11 = this.mob.world.getBlockState(var10);
         Лм var12 = var11.getBlock();
         9Ы var13 = var11.getCollisionShape(this.mob.world, var10);
         if (var19 > (double)this.mob.stepHeight && var14 * var14 + var16 * var16 < (double)Math.max(1.0F, this.mob.getWidth())
            || !var13.isEmpty() && this.mob.getPosY() < var13.getEnd(弟l$ы.Y) + (double)var10.getY() && !var12.isIn(Еи.DOORS) && !var12.isIn(Еи.FENCES)) {
            this.mob.getJumpController().setJumping();
            this.action = зЯ$西.JUMPING;
         }
      } else if (this.action == зЯ$西.JUMPING) {
         this.mob.setAIMoveSpeed((float)(this.speed * this.mob.getAttributeValue(Эч.MOVEMENT_SPEED)));
         if (this.mob.isOnGround()) {
            this.action = зЯ$西.WAIT;
         }
      } else {
         this.mob.setMoveForward(0.0F);
      }
   }

   public void setMoveTo(double var1, double var3, double var5, double var7) {
      this.posX = var1;
      this.posY = var3;
      this.posZ = var5;
      this.speed = var7;
      if (this.action != зЯ$西.JUMPING) {
         this.action = зЯ$西.MOVE_TO;
      }
   }

   public void strafe(float var1, float var2) {
      this.action = зЯ$西.STRAFE;
      this.moveForward = var1;
      this.moveStrafe = var2;
      this.speed = 0.25;
   }

   private boolean func_234024_b_(float var1, float var2) {
      诶М var3 = this.mob.getNavigator();
      if (var3 != null) {
         ШЯ var4 = var3.getNodeProcessor();
         if (var4 != null
            && var4.getPathNodeType(
                  this.mob.world, УХ.floor(this.mob.getPosX() + (double)var1), УХ.floor(this.mob.getPosY()), УХ.floor(this.mob.getPosZ() + (double)var2)
               )
               != lМ.WALKABLE) {
            return false;
         }
      }

      return true;
   }
}
