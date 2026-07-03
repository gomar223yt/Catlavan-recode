package sg;

import java.util.Random;

public class оэ extends ЗO {
   lЦ dataManager;
   чщ ON_FIRE;
   boolean onGround;
   Вг world;
   Random rand;
   int heightOffsetUpdateTime;
   float heightOffset = 0.5F;
   boolean isAirBorne;
   int experienceValue;
   Ря goalSelector;
   Ря targetSelector;

   private void setOnFire(boolean var1) {
      byte var2 = (Byte)this.dataManager.get(ON_FIRE);
      if (var1) {
         var2 = (byte)(var2 | 1);
      } else {
         var2 = (byte)(var2 & -2);
      }

      this.dataManager.set(ON_FIRE, var2);
   }

   @Override
   public void livingTick() {
      if (!this.onGround && this.getMotion().y < 0.0) {
         this.setMotion(this.getMotion().mul(1.0, 0.6, 1.0));
      }

      if (this.world.isRemote) {
         if (this.rand.nextInt(24) == 0 && !this.isSilent()) {
            this.world
               .playSound(
                  this.getPosX() + 0.5,
                  this.getPosY() + 0.5,
                  this.getPosZ() + 0.5,
                  фы.ENTITY_BLAZE_BURN,
                  this.getSoundCategory(),
                  1.0F + this.rand.nextFloat(),
                  this.rand.nextFloat() * 0.7F + 0.3F,
                  false
               );
         }

         for (int var1 = 0; var1 < 2; var1++) {
            this.world.addParticle(ъН.LARGE_SMOKE, this.getPosXRandom(0.5), this.getPosYRandom(), this.getPosZRandom(0.5), 0.0, 0.0, 0.0);
         }
      }

      super.livingTick();
   }

   @Override
   protected void updateAITasks() {
      this.heightOffsetUpdateTime--;
      if (this.heightOffsetUpdateTime <= 0) {
         this.heightOffsetUpdateTime = 100;
         this.heightOffset = 0.5F + (float)this.rand.nextGaussian() * 3.0F;
      }

      ск var1 = this.getAttackTarget();
      if (var1 != null && var1.getPosYEye() > this.getPosYEye() + (double)this.heightOffset && this.canAttack(var1)) {
         Ды var2 = this.getMotion();
         this.setMotion(this.getMotion().add(0.0, (0.3F - var2.y) * 0.3F, 0.0));
         this.isAirBorne = true;
      }

      super.updateAITasks();
   }

   @Override
   public boolean onLivingFall(float var1, float var2) {
      return false;
   }

   public static 西0$西 registerAttributes() {
      return ЗO.func_234295_eP_()
         .createMutableAttribute(Эч.ATTACK_DAMAGE, 6.0)
         .createMutableAttribute(Эч.MOVEMENT_SPEED, 0.23F)
         .createMutableAttribute(Эч.FOLLOW_RANGE, 48.0);
   }

   public оэ(1Х var1, Вг var2) {
      super(var1, var2);
      this.setPathPriority(lМ.WATER, -1.0F);
      this.setPathPriority(lМ.LAVA, 8.0F);
      this.setPathPriority(lМ.DANGER_FIRE, 0.0F);
      this.setPathPriority(lМ.DAMAGE_FIRE, 0.0F);
      this.experienceValue = 10;
   }

   @Override
   protected void registerGoals() {
      this.goalSelector.addGoal(4, new 55(this));
      this.goalSelector.addGoal(5, new эи(this, 1.0));
      this.goalSelector.addGoal(7, new мэ(this, 1.0, 0.0F));
      this.goalSelector.addGoal(8, new ЖЛ(this, М3.class, 8.0F));
      this.goalSelector.addGoal(8, new 衣э(this));
      this.targetSelector.addGoal(1, new Зщ(this).setCallsForHelp());
      this.targetSelector.addGoal(2, new 西Н(this, М3.class, true));
   }

   @Override
   public boolean isWaterSensitive() {
      return true;
   }

   public static void ПФ() {
      ON_FIRE = lЦ.createKey(оэ.class, КМ.BYTE);
   }

   @Override
   protected void registerData() {
      super.registerData();
      this.dataManager.register(ON_FIRE, (byte)0);
   }

   @Override
   public boolean isBurning() {
      return this.isCharged();
   }

   @Override
   protected бВ getAmbientSound() {
      return фы.ENTITY_BLAZE_AMBIENT;
   }

   private boolean isCharged() {
      return ((Byte)this.dataManager.get(ON_FIRE) & 1) != 0;
   }

   @Override
   public float getBrightness() {
      return 1.0F;
   }

   @Override
   protected бВ getDeathSound() {
      return фы.ENTITY_BLAZE_DEATH;
   }

   @Override
   protected бВ getHurtSound(ЪЭ var1) {
      return фы.ENTITY_BLAZE_HURT;
   }
}
