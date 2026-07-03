package sg;

public class Ын extends У6 {
   boolean skeletonTrap;
   Ря goalSelector;
   г3 skeletonTrapAI = new г3(this);
   int skeletonTrapTime;
   boolean onGround;
   Вг world;
   int gallopTime;

   @Override
   public boolean canBeRiddenInWater() {
      return true;
   }

   public void setTrap(boolean var1) {
      if (var1 != this.skeletonTrap) {
         this.skeletonTrap = var1;
         if (var1) {
            this.goalSelector.addGoal(1, this.skeletonTrapAI);
         } else {
            this.goalSelector.removeGoal(this.skeletonTrapAI);
         }
      }
   }

   @Override
   protected бВ getDeathSound() {
      super.getDeathSound();
      return фы.ENTITY_SKELETON_HORSE_DEATH;
   }

   public static 西0$西 func_234250_eJ_() {
      return func_234237_fg_().createMutableAttribute(Эч.MAX_HEALTH, 15.0).createMutableAttribute(Эч.MOVEMENT_SPEED, 0.2F);
   }

   @Override
   public void livingTick() {
      super.livingTick();
      if (this.isTrap() && this.skeletonTrapTime++ >= 18000) {
         this.remove();
      }
   }

   @Override
   protected бВ getAmbientSound() {
      super.getAmbientSound();
      return this.areEyesInFluid(оI.WATER) ? фы.ENTITY_SKELETON_HORSE_AMBIENT_WATER : фы.ENTITY_SKELETON_HORSE_AMBIENT;
   }

   @Override
   public вЮ func_241840_a(Oм var1, вЮ var2) {
      return (вЮ)1Х.SKELETON_HORSE.create(var1);
   }

   @Override
   protected void playJumpSound() {
      if (this.isInWater()) {
         this.playSound(фы.ENTITY_SKELETON_HORSE_JUMP_WATER, 0.4F, 1.0F);
      } else {
         super.playJumpSound();
      }
   }

   public Ын(1Х var1, Вг var2) {
      super(var1, var2);
   }

   @Override
   protected void playSwimSound(float var1) {
      if (this.onGround) {
         super.playSwimSound(0.3F);
      } else {
         super.playSwimSound(Math.min(0.1F, var1 * 25.0F));
      }
   }

   @Override
   protected void initExtraAI() {
   }

   public boolean isTrap() {
      return this.skeletonTrap;
   }

   @Override
   public _8 func_230254_b_(М3 var1, ф var2) {
      мЕ var3 = var1.getHeldItem(var2);
      if (!this.isTame()) {
         return _8.PASS;
      } else if (this.isChild()) {
         return super.func_230254_b_(var1, var2);
      } else if (var1.isSecondaryUseActive()) {
         this.openGUI(var1);
         return _8.func_233537_a_(this.world.isRemote);
      } else if (this.isBeingRidden()) {
         return super.func_230254_b_(var1, var2);
      } else {
         if (!var3.isEmpty()) {
            if (var3.getItem() == оТ.SADDLE && !this.isHorseSaddled()) {
               this.openGUI(var1);
               return _8.func_233537_a_(this.world.isRemote);
            }

            _8 var4 = var3.interactWithEntity(var1, this, var2);
            if (var4.isSuccessOrConsume()) {
               return var4;
            }
         }

         this.mountTo(var1);
         return _8.func_233537_a_(this.world.isRemote);
      }
   }

   @Override
   protected бВ getSwimSound() {
      if (this.onGround) {
         if (!this.isBeingRidden()) {
            return фы.ENTITY_SKELETON_HORSE_STEP_WATER;
         }

         this.gallopTime++;
         if (this.gallopTime > 5 && this.gallopTime % 3 == 0) {
            return фы.ENTITY_SKELETON_HORSE_GALLOP_WATER;
         }

         if (this.gallopTime <= 5) {
            return фы.ENTITY_SKELETON_HORSE_STEP_WATER;
         }
      }

      return фы.ENTITY_SKELETON_HORSE_SWIM;
   }

   @Override
   protected float getWaterSlowDown() {
      return 0.96F;
   }

   @Override
   public double getMountedYOffset() {
      return super.getMountedYOffset() - 0.1875;
   }

   @Override
   public void writeAdditional(ЛЛ var1) {
      super.writeAdditional(var1);
      var1.putBoolean("SkeletonTrap", this.isTrap());
      var1.putInt("SkeletonTrapTime", this.skeletonTrapTime);
   }

   @Override
   public lе getCreatureAttribute() {
      return lе.UNDEAD;
   }

   @Override
   public void readAdditional(ЛЛ var1) {
      super.readAdditional(var1);
      this.setTrap(var1.getBoolean("SkeletonTrap"));
      this.skeletonTrapTime = var1.getInt("SkeletonTrapTime");
   }

   @Override
   protected бВ getHurtSound(ЪЭ var1) {
      super.getHurtSound(var1);
      return фы.ENTITY_SKELETON_HORSE_HURT;
   }

   @Override
   protected void func_230273_eI_() {
      this.getAttribute(Эч.HORSE_JUMP_STRENGTH).setBaseValue(this.getModifiedJumpStrength());
   }
}
