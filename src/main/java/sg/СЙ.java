package sg;

import java.util.Random;

public class СЙ extends ЫЧ {
   float squidPitch;
   float prevSquidPitch;
   float squidYaw;
   float prevSquidYaw;
   float squidRotation;
   float prevSquidRotation;
   float tentacleAngle;
   float lastTentacleAngle;
   float rotationVelocity;
   Вг world;
   Random rand;
   float randomMotionSpeed;
   float rotateSpeed;
   float randomMotionVecX;
   float randomMotionVecY;
   float randomMotionVecZ;
   float renderYawOffset;
   float rotationYaw;
   float prevRenderYawOffset;
   boolean inWater;
   Ря goalSelector;

   public static boolean func_223365_b(1Х var0, 西Б var1, Ар var2, цМ var3, Random var4) {
      return var3.getY() > 45 && var3.getY() < var1.getSeaLevel();
   }

   @Override
   public void livingTick() {
      super.livingTick();
      this.prevSquidPitch = this.squidPitch;
      this.prevSquidYaw = this.squidYaw;
      this.prevSquidRotation = this.squidRotation;
      this.lastTentacleAngle = this.tentacleAngle;
      this.squidRotation = this.squidRotation + this.rotationVelocity;
      if ((double)this.squidRotation > Math.PI * 2) {
         if (this.world.isRemote) {
            this.squidRotation = (float) (Math.PI * 2);
         } else {
            this.squidRotation = (float)((double)this.squidRotation - (Math.PI * 2));
            if (this.rand.nextInt(10) == 0) {
               this.rotationVelocity = 1.0F / (this.rand.nextFloat() + 1.0F) * 0.2F;
            }

            this.world.setEntityState(this, (byte)19);
         }
      }

      if (this.isInWaterOrBubbleColumn()) {
         if (this.squidRotation < (float) Math.PI) {
            float var1 = this.squidRotation / (float) Math.PI;
            this.tentacleAngle = УХ.sin(var1 * var1 * (float) Math.PI) * (float) Math.PI * 0.25F;
            if ((double)var1 > 0.75) {
               this.randomMotionSpeed = 1.0F;
               this.rotateSpeed = 1.0F;
            } else {
               this.rotateSpeed *= 0.8F;
            }
         } else {
            this.tentacleAngle = 0.0F;
            this.randomMotionSpeed *= 0.9F;
            this.rotateSpeed *= 0.99F;
         }

         if (!this.world.isRemote) {
            this.setMotion(
               (double)(this.randomMotionVecX * this.randomMotionSpeed),
               (double)(this.randomMotionVecY * this.randomMotionSpeed),
               (double)(this.randomMotionVecZ * this.randomMotionSpeed)
            );
         }

         Ды var3 = this.getMotion();
         float var2 = УХ.sqrt(horizontalMag(var3));
         this.renderYawOffset = this.renderYawOffset + (-((float)УХ.atan2(var3.x, var3.z)) * (180.0F / (float)Math.PI) - this.renderYawOffset) * 0.1F;
         this.rotationYaw = this.renderYawOffset;
         this.squidYaw = (float)((double)this.squidYaw + Math.PI * (double)this.rotateSpeed * 1.5);
         this.squidPitch = this.squidPitch + (-((float)УХ.atan2((double)var2, var3.y)) * (180.0F / (float)Math.PI) - this.squidPitch) * 0.1F;
      } else {
         this.tentacleAngle = УХ.abs(УХ.sin(this.squidRotation)) * (float) Math.PI * 0.25F;
         if (!this.world.isRemote) {
            double var4 = this.getMotion().y;
            if (this.isPotionActive(кЕ.LEVITATION)) {
               var4 = 0.05 * (double)(this.getActivePotionEffect(кЕ.LEVITATION).getAmplifier() + 1);
            } else if (!this.hasNoGravity()) {
               var4 -= 0.08;
            }

            this.setMotion(0.0, var4 * 0.98F, 0.0);
         }

         this.squidPitch = (float)((double)this.squidPitch + (double)(-90.0F - this.squidPitch) * 0.02);
      }
   }

   @Override
   protected бВ getDeathSound() {
      return фы.ENTITY_SQUID_DEATH;
   }

   private Ды func_207400_b(Ды var1) {
      Ды var2 = var1.rotatePitch(this.prevSquidPitch * (float) (Math.PI / 180.0));
      return var2.rotateYaw(-this.prevRenderYawOffset * (float) (Math.PI / 180.0));
   }

   public СЙ(1Х var1, Вг var2) {
      super(var1, var2);
      this.rand.setSeed((long)this.getEntityId());
      this.rotationVelocity = 1.0F / (this.rand.nextFloat() + 1.0F) * 0.2F;
   }

   @Override
   public boolean attackEntityFrom(ЪЭ var1, float var2) {
      if (super.attackEntityFrom(var1, var2) && this.getRevengeTarget() != null) {
         this.squirtInk();
         return true;
      } else {
         return false;
      }
   }

   @Override
   protected float getStandingEyeHeight(衣й var1, оР var2) {
      return var2.height * 0.5F;
   }

   @Override
   protected float getSoundVolume() {
      return 0.4F;
   }

   @Override
   public void travel(Ды var1) {
      this.move(弟А.SELF, this.getMotion());
   }

   @Override
   protected бВ getHurtSound(ЪЭ var1) {
      return фы.ENTITY_SQUID_HURT;
   }

   public void setMovementVector(float var1, float var2, float var3) {
      this.randomMotionVecX = var1;
      this.randomMotionVecY = var2;
      this.randomMotionVecZ = var3;
   }

   @Override
   public void handleStatusUpdate(byte var1) {
      if (var1 == 19) {
         this.squidRotation = 0.0F;
      } else {
         super.handleStatusUpdate(var1);
      }
   }

   public boolean hasMovementVector() {
      return this.randomMotionVecX != 0.0F || this.randomMotionVecY != 0.0F || this.randomMotionVecZ != 0.0F;
   }

   private void squirtInk() {
      this.playSound(фы.ENTITY_SQUID_SQUIRT, this.getSoundVolume(), this.getSoundPitch());
      Ды var1 = this.func_207400_b(new Ды(0.0, -1.0, 0.0)).add(this.getPosX(), this.getPosY(), this.getPosZ());

      for (int var2 = 0; var2 < 30; var2++) {
         Ды var3 = this.func_207400_b(new Ды((double)this.rand.nextFloat() * 0.6 - 0.3, -1.0, (double)this.rand.nextFloat() * 0.6 - 0.3));
         Ды var4 = var3.scale(0.3 + (double)(this.rand.nextFloat() * 2.0F));
         ((Oм)this.world).spawnParticle(ъН.SQUID_INK, var1.x, var1.y + 0.5, var1.z, 0, var4.x, var4.y, var4.z, 0.1F);
      }
   }

   @Override
   protected бВ getAmbientSound() {
      return фы.ENTITY_SQUID_AMBIENT;
   }

   @Override
   protected boolean canTriggerWalking() {
      return false;
   }

   @Override
   protected void registerGoals() {
      this.goalSelector.addGoal(0, new фм(this, this));
      this.goalSelector.addGoal(1, new 0к(this));
   }

   public static 西0$西 func_234227_m_() {
      return 0Ф.func_233666_p_().createMutableAttribute(Эч.MAX_HEALTH, 10.0);
   }
}
