package sg;

import java.util.Random;

public class Лю extends Е_ {
   Ря goalSelector;
   Чш TEMPTATION_ITEMS;
   boolean chickenJockey;
   int timeUntilNextEgg;
   float wingRotation;
   float oFlap;
   float destPos;
   float oFlapSpeed;
   boolean onGround;
   float wingRotDelta = 1.0F;
   Вг world;
   Random rand;
   float renderYawOffset;

   @Override
   public boolean canDespawn(double var1) {
      return this.isChickenJockey();
   }

   @Override
   protected void registerGoals() {
      this.goalSelector.addGoal(0, new эВ(this));
      this.goalSelector.addGoal(1, new у0(this, 1.4));
      this.goalSelector.addGoal(2, new 0У(this, 1.0));
      this.goalSelector.addGoal(3, new Эс(this, 1.0, false, TEMPTATION_ITEMS));
      this.goalSelector.addGoal(4, new 西Г(this, 1.1));
      this.goalSelector.addGoal(5, new мэ(this, 1.0));
      this.goalSelector.addGoal(6, new ЖЛ(this, М3.class, 6.0F));
      this.goalSelector.addGoal(7, new 衣э(this));
   }

   public static 西0$西 func_234187_eI_() {
      return 0Ф.func_233666_p_().createMutableAttribute(Эч.MAX_HEALTH, 4.0).createMutableAttribute(Эч.MOVEMENT_SPEED, 0.25);
   }

   @Override
   protected void playStepSound(цМ var1, йщ var2) {
      this.playSound(фы.ENTITY_CHICKEN_STEP, 0.15F, 1.0F);
   }

   public static void рра() {
      TEMPTATION_ITEMS = Чш.fromItems(оТ.WHEAT_SEEDS, оТ.MELON_SEEDS, оТ.PUMPKIN_SEEDS, оТ.BEETROOT_SEEDS);
   }

   @Override
   protected бВ getDeathSound() {
      return фы.ENTITY_CHICKEN_DEATH;
   }

   public void setChickenJockey(boolean var1) {
      this.chickenJockey = var1;
   }

   @Override
   protected бВ getHurtSound(ЪЭ var1) {
      return фы.ENTITY_CHICKEN_HURT;
   }

   @Override
   protected int getExperiencePoints(М3 var1) {
      return this.isChickenJockey() ? 10 : super.getExperiencePoints(var1);
   }

   @Override
   public void writeAdditional(ЛЛ var1) {
      super.writeAdditional(var1);
      var1.putBoolean("IsChickenJockey", this.chickenJockey);
      var1.putInt("EggLayTime", this.timeUntilNextEgg);
   }

   public boolean isChickenJockey() {
      return this.chickenJockey;
   }

   public Лю func_241840_a(Oм var1, вЮ var2) {
      return (Лю)1Х.CHICKEN.create(var1);
   }

   @Override
   public boolean isBreedingItem(мЕ var1) {
      return TEMPTATION_ITEMS.test(var1);
   }

   @Override
   protected float getStandingEyeHeight(衣й var1, оР var2) {
      return this.isChild() ? var2.height * 0.85F : var2.height * 0.92F;
   }

   @Override
   public void livingTick() {
      super.livingTick();
      this.oFlap = this.wingRotation;
      this.oFlapSpeed = this.destPos;
      this.destPos = (float)((double)this.destPos + (double)(this.onGround ? -1 : 4) * 0.3);
      this.destPos = УХ.clamp(this.destPos, 0.0F, 1.0F);
      if (!this.onGround && this.wingRotDelta < 1.0F) {
         this.wingRotDelta = 1.0F;
      }

      this.wingRotDelta = (float)((double)this.wingRotDelta * 0.9);
      Ды var1 = this.getMotion();
      if (!this.onGround && var1.y < 0.0) {
         this.setMotion(var1.mul(1.0, 0.6, 1.0));
      }

      this.wingRotation = this.wingRotation + this.wingRotDelta * 2.0F;
      if (!this.world.isRemote && this.isAlive() && !this.isChild() && !this.isChickenJockey() && --this.timeUntilNextEgg <= 0) {
         this.playSound(фы.ENTITY_CHICKEN_EGG, 1.0F, (this.rand.nextFloat() - this.rand.nextFloat()) * 0.2F + 1.0F);
         this.entityDropItem(оТ.EGG);
         this.timeUntilNextEgg = this.rand.nextInt(6000) + 6000;
      }
   }

   @Override
   public void updatePassenger(ЪЮ var1) {
      super.updatePassenger(var1);
      float var2 = УХ.sin(this.renderYawOffset * (float) (Math.PI / 180.0));
      float var3 = УХ.cos(this.renderYawOffset * (float) (Math.PI / 180.0));
      float var4 = 0.1F;
      float var5 = 0.0F;
      var1.setPosition(this.getPosX() + (double)(0.1F * var2), this.getPosYHeight(0.5) + var1.getYOffset() + 0.0, this.getPosZ() - (double)(0.1F * var3));
      if (var1 instanceof ск) {
         ((ск)var1).renderYawOffset = this.renderYawOffset;
      }
   }

   @Override
   public boolean onLivingFall(float var1, float var2) {
      return false;
   }

   @Override
   protected бВ getAmbientSound() {
      return фы.ENTITY_CHICKEN_AMBIENT;
   }

   @Override
   public void readAdditional(ЛЛ var1) {
      super.readAdditional(var1);
      this.chickenJockey = var1.getBoolean("IsChickenJockey");
      if (var1.contains("EggLayTime")) {
         this.timeUntilNextEgg = var1.getInt("EggLayTime");
      }
   }

   public Лю(1Х var1, Вг var2) {
      super(var1, var2);
      this.timeUntilNextEgg = this.rand.nextInt(6000) + 6000;
      this.setPathPriority(lМ.WATER, 0.0F);
   }
}
