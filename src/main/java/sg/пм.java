package sg;

import java.util.EnumSet;
import java.util.Random;

public class пм extends ЗO {
   чщ TARGET_ENTITY;
   int clientSideAttackTime;
   ск targetedEntity;
   lЦ dataManager;
   чщ MOVING;
   Вг world;
   float clientSideTailAnimation;
   float clientSideTailAnimationO;
   float clientSideTailAnimationSpeed;
   boolean clientSideTouchedGround;
   float clientSideSpikesAnimation;
   float clientSideSpikesAnimationO;
   Random rand;
   boolean onGround;
   float rotationYaw;
   boolean isAirBorne;
   float rotationYawHead;
   int experienceValue = 10;
   зЯ moveController;
   ЮЬ wander;
   Ря goalSelector;
   Ря targetSelector;

   @Override
   public float getBlockPathWeight(цМ var1, да var2) {
      return var2.getFluidState(var1).isTagged(оI.WATER) ? 10.0F + var2.getBrightness(var1) - 0.5F : super.getBlockPathWeight(var1, var2);
   }

   @Override
   public void notifyDataManagerChange(чщ var1) {
      super.notifyDataManagerChange(var1);
      if (TARGET_ENTITY.equals(var1)) {
         this.clientSideAttackTime = 0;
         this.targetedEntity = null;
      }
   }

   @Override
   protected void registerData() {
      super.registerData();
      this.dataManager.register(MOVING, false);
      this.dataManager.register(TARGET_ENTITY, 0);
   }

   public float getAttackAnimationScale(float var1) {
      return ((float)this.clientSideAttackTime + var1) / (float)this.getAttackDuration();
   }

   @Override
   protected бВ getHurtSound(ЪЭ var1) {
      return this.isInWaterOrBubbleColumn() ? фы.ENTITY_GUARDIAN_HURT : фы.ENTITY_GUARDIAN_HURT_LAND;
   }

   @Override
   public boolean canBreatheUnderwater() {
      return true;
   }

   public boolean hasTargetedEntity() {
      return (Integer)this.dataManager.get(TARGET_ENTITY) != 0;
   }

   public boolean isMoving() {
      return (Boolean)this.dataManager.get(MOVING);
   }

   public static boolean func_223329_b(1Х var0, 西Б var1, Ар var2, цМ var3, Random var4) {
      return (var4.nextInt(20) == 0 || !var1.canBlockSeeSky(var3))
         && var1.getDifficulty() != яl.PEACEFUL
         && (var2 == Ар.SPAWNER || var1.getFluidState(var3).isTagged(оI.WATER));
   }

   public static 西0$西 func_234292_eK_() {
      return ЗO.func_234295_eP_()
         .createMutableAttribute(Эч.ATTACK_DAMAGE, 6.0)
         .createMutableAttribute(Эч.MOVEMENT_SPEED, 0.5)
         .createMutableAttribute(Эч.FOLLOW_RANGE, 16.0)
         .createMutableAttribute(Эч.MAX_HEALTH, 30.0);
   }

   private void setTargetedEntity(int var1) {
      this.dataManager.set(TARGET_ENTITY, var1);
   }

   public static void ССУ() {
      MOVING = lЦ.createKey(пм.class, КМ.BOOLEAN);
      TARGET_ENTITY = lЦ.createKey(пм.class, КМ.VARINT);
   }

   @Override
   public int getTalkInterval() {
      return 160;
   }

   @Override
   public lе getCreatureAttribute() {
      return lе.WATER;
   }

   @Override
   public void livingTick() {
      if (this.isAlive()) {
         if (this.world.isRemote) {
            this.clientSideTailAnimationO = this.clientSideTailAnimation;
            if (!this.isInWater()) {
               this.clientSideTailAnimationSpeed = 2.0F;
               Ды var1 = this.getMotion();
               if (var1.y > 0.0 && this.clientSideTouchedGround && !this.isSilent()) {
                  this.world.playSound(this.getPosX(), this.getPosY(), this.getPosZ(), this.getFlopSound(), this.getSoundCategory(), 1.0F, 1.0F, false);
               }

               this.clientSideTouchedGround = var1.y < 0.0 && this.world.isTopSolid(this.getPosition().down(), this);
            } else if (this.isMoving()) {
               if (this.clientSideTailAnimationSpeed < 0.5F) {
                  this.clientSideTailAnimationSpeed = 4.0F;
               } else {
                  this.clientSideTailAnimationSpeed = this.clientSideTailAnimationSpeed + (0.5F - this.clientSideTailAnimationSpeed) * 0.1F;
               }
            } else {
               this.clientSideTailAnimationSpeed = this.clientSideTailAnimationSpeed + (0.125F - this.clientSideTailAnimationSpeed) * 0.2F;
            }

            this.clientSideTailAnimation = this.clientSideTailAnimation + this.clientSideTailAnimationSpeed;
            this.clientSideSpikesAnimationO = this.clientSideSpikesAnimation;
            if (!this.isInWaterOrBubbleColumn()) {
               this.clientSideSpikesAnimation = this.rand.nextFloat();
            } else if (this.isMoving()) {
               this.clientSideSpikesAnimation = this.clientSideSpikesAnimation + (0.0F - this.clientSideSpikesAnimation) * 0.25F;
            } else {
               this.clientSideSpikesAnimation = this.clientSideSpikesAnimation + (1.0F - this.clientSideSpikesAnimation) * 0.06F;
            }

            if (this.isMoving() && this.isInWater()) {
               Ды var14 = this.getLook(0.0F);

               for (int var2 = 0; var2 < 2; var2++) {
                  this.world
                     .addParticle(
                        ъН.BUBBLE,
                        this.getPosXRandom(0.5) - var14.x * 1.5,
                        this.getPosYRandom() - var14.y * 1.5,
                        this.getPosZRandom(0.5) - var14.z * 1.5,
                        0.0,
                        0.0,
                        0.0
                     );
               }
            }

            if (this.hasTargetedEntity()) {
               if (this.clientSideAttackTime < this.getAttackDuration()) {
                  this.clientSideAttackTime++;
               }

               ск var15 = this.getTargetedEntity();
               if (var15 != null) {
                  this.getLookController().setLookPositionWithEntity(var15, 90.0F, 90.0F);
                  this.getLookController().tick();
                  double var16 = (double)this.getAttackAnimationScale(0.0F);
                  double var4 = var15.getPosX() - this.getPosX();
                  double var6 = var15.getPosYHeight(0.5) - this.getPosYEye();
                  double var8 = var15.getPosZ() - this.getPosZ();
                  double var10 = Math.sqrt(var4 * var4 + var6 * var6 + var8 * var8);
                  var4 /= var10;
                  var6 /= var10;
                  var8 /= var10;
                  double var12 = this.rand.nextDouble();

                  while (var12 < var10) {
                     var12 += 1.8 - var16 + this.rand.nextDouble() * (1.7 - var16);
                     this.world
                        .addParticle(ъН.BUBBLE, this.getPosX() + var4 * var12, this.getPosYEye() + var6 * var12, this.getPosZ() + var8 * var12, 0.0, 0.0, 0.0);
                  }
               }
            }
         }

         if (this.isInWaterOrBubbleColumn()) {
            this.setAir(300);
         } else if (this.onGround) {
            this.setMotion(
               this.getMotion().add((double)((this.rand.nextFloat() * 2.0F - 1.0F) * 0.4F), 0.5, (double)((this.rand.nextFloat() * 2.0F - 1.0F) * 0.4F))
            );
            this.rotationYaw = this.rand.nextFloat() * 360.0F;
            this.onGround = false;
            this.isAirBorne = true;
         }

         if (this.hasTargetedEntity()) {
            this.rotationYaw = this.rotationYawHead;
         }
      }

      super.livingTick();
   }

   public ск getTargetedEntity() {
      if (!this.hasTargetedEntity()) {
         return null;
      } else if (this.world.isRemote) {
         if (this.targetedEntity != null) {
            return this.targetedEntity;
         } else {
            ЪЮ var1 = this.world.getEntityByID((Integer)this.dataManager.get(TARGET_ENTITY));
            if (var1 instanceof ск) {
               this.targetedEntity = (ск)var1;
               return this.targetedEntity;
            } else {
               return null;
            }
         }
      } else {
         return this.getAttackTarget();
      }
   }

   @Override
   protected float getStandingEyeHeight(衣й var1, оР var2) {
      return var2.height * 0.5F;
   }

   public пм(1Х var1, Вг var2) {
      super(var1, var2);
      this.setPathPriority(lМ.WATER, 0.0F);
      this.moveController = new Н0(this);
      this.clientSideTailAnimation = this.rand.nextFloat();
      this.clientSideTailAnimationO = this.clientSideTailAnimation;
   }

   private void setMoving(boolean var1) {
      this.dataManager.set(MOVING, var1);
   }

   @Override
   public int getVerticalFaceSpeed() {
      return 180;
   }

   protected бВ getFlopSound() {
      return фы.ENTITY_GUARDIAN_FLOP;
   }

   @Override
   protected void registerGoals() {
      эи var1 = new эи(this, 1.0);
      this.wander = new ЮЬ(this, 1.0, 80);
      this.goalSelector.addGoal(4, new РБ(this));
      this.goalSelector.addGoal(5, var1);
      this.goalSelector.addGoal(7, this.wander);
      this.goalSelector.addGoal(8, new ЖЛ(this, М3.class, 8.0F));
      this.goalSelector.addGoal(8, new ЖЛ(this, пм.class, 12.0F, 0.01F));
      this.goalSelector.addGoal(9, new 衣э(this));
      this.wander.setMutexFlags(EnumSet.of(др$西.MOVE, др$西.LOOK));
      var1.setMutexFlags(EnumSet.of(др$西.MOVE, др$西.LOOK));
      this.targetSelector.addGoal(1, new 西Н(this, ск.class, 10, true, false, new _к(this)));
   }

   @Override
   public boolean isNotColliding(да var1) {
      return var1.checkNoEntityCollision(this);
   }

   public float getTailAnimation(float var1) {
      return УХ.lerp(var1, this.clientSideTailAnimationO, this.clientSideTailAnimation);
   }

   @Override
   protected бВ getDeathSound() {
      return this.isInWaterOrBubbleColumn() ? фы.ENTITY_GUARDIAN_DEATH : фы.ENTITY_GUARDIAN_DEATH_LAND;
   }

   @Override
   protected 诶М createNavigator(Вг var1) {
      return new Ой(this, var1);
   }

   @Override
   protected boolean canTriggerWalking() {
      return false;
   }

   public float getSpikesAnimation(float var1) {
      return УХ.lerp(var1, this.clientSideSpikesAnimationO, this.clientSideSpikesAnimation);
   }

   public int getAttackDuration() {
      return 80;
   }

   @Override
   public boolean attackEntityFrom(ЪЭ var1, float var2) {
      if (!this.isMoving() && !var1.isMagicDamage() && var1.getImmediateSource() instanceof ск) {
         ск var3 = (ск)var1.getImmediateSource();
         if (!var1.isExplosion()) {
            var3.attackEntityFrom(ЪЭ.causeThornsDamage(this), 2.0F);
         }
      }

      if (this.wander != null) {
         this.wander.makeUpdate();
      }

      return super.attackEntityFrom(var1, var2);
   }

   @Override
   public void travel(Ды var1) {
      if (this.isServerWorld() && this.isInWater()) {
         this.moveRelative(0.1F, var1);
         this.move(弟А.SELF, this.getMotion());
         this.setMotion(this.getMotion().scale(0.9));
         if (!this.isMoving() && this.getAttackTarget() == null) {
            this.setMotion(this.getMotion().add(0.0, -0.005, 0.0));
         }
      } else {
         super.travel(var1);
      }
   }

   @Override
   protected бВ getAmbientSound() {
      return this.isInWaterOrBubbleColumn() ? фы.ENTITY_GUARDIAN_AMBIENT : фы.ENTITY_GUARDIAN_AMBIENT_LAND;
   }
}
