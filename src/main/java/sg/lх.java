package sg;

import java.util.Objects;
import java.util.Optional;
import java.util.Random;
import java.util.UUID;
import java.util.function.Predicate;

public class lх extends Е_ {
   float clientSideStandAnimation0;
   float clientSideStandAnimation;
   Вг world;
   чщ IS_STANDING;
   Ъ1 field_234217_by_;
   Random rand;
   UUID field_234216_bA_;
   lЦ dataManager;
   int warningSoundTicks;
   Ря goalSelector;
   Ря targetSelector;
   int field_234218_bz_;

   @Override
   public boolean isBreedingItem(мЕ var1) {
      return false;
   }

   @Override
   protected бВ getDeathSound() {
      return фы.ENTITY_POLAR_BEAR_DEATH;
   }

   public float getStandingAnimationScale(float var1) {
      return УХ.lerp(var1, this.clientSideStandAnimation0, this.clientSideStandAnimation) / 6.0F;
   }

   @Override
   public void readAdditional(ЛЛ var1) {
      super.readAdditional(var1);
      this.readAngerNBT((Oм)this.world, var1);
   }

   @Override
   public оР getSize(衣й var1) {
      if (this.clientSideStandAnimation > 0.0F) {
         float var2 = this.clientSideStandAnimation / 6.0F;
         float var3 = 1.0F + var2;
         return super.getSize(var1).scale(1.0F, var3);
      } else {
         return super.getSize(var1);
      }
   }

   public static void Гъ() {
      IS_STANDING = lЦ.createKey(lх.class, КМ.BOOLEAN);
      field_234217_by_ = БЧ.convertRange(20, 39);
   }

   public static 西0$西 func_234219_eI_() {
      return 0Ф.func_233666_p_()
         .createMutableAttribute(Эч.MAX_HEALTH, 30.0)
         .createMutableAttribute(Эч.FOLLOW_RANGE, 20.0)
         .createMutableAttribute(Эч.MOVEMENT_SPEED, 0.25)
         .createMutableAttribute(Эч.ATTACK_DAMAGE, 6.0);
   }

   public void func_230258_H__() {
      this.setAngerTime(field_234217_by_.getRandomWithinRange(this.rand));
   }

   public void setAngerTarget(UUID var1) {
      this.field_234216_bA_ = var1;
   }

   @Override
   protected void registerData() {
      super.registerData();
      this.dataManager.register(IS_STANDING, false);
   }

   protected void playWarningSound() {
      if (this.warningSoundTicks <= 0) {
         this.playSound(фы.ENTITY_POLAR_BEAR_WARNING, 1.0F, this.getSoundPitch());
         this.warningSoundTicks = 40;
      }
   }

   @Override
   public void tick() {
      super.tick();
      if (this.world.isRemote) {
         if (this.clientSideStandAnimation != this.clientSideStandAnimation0) {
            this.recalculateSize();
         }

         this.clientSideStandAnimation0 = this.clientSideStandAnimation;
         if (this.isStanding()) {
            this.clientSideStandAnimation = УХ.clamp(this.clientSideStandAnimation + 1.0F, 0.0F, 6.0F);
         } else {
            this.clientSideStandAnimation = УХ.clamp(this.clientSideStandAnimation - 1.0F, 0.0F, 6.0F);
         }
      }

      if (this.warningSoundTicks > 0) {
         this.warningSoundTicks--;
      }

      if (!this.world.isRemote) {
         this.func_241359_a_((Oм)this.world, true);
      }
   }

   @Override
   protected void registerGoals() {
      super.registerGoals();
      this.goalSelector.addGoal(0, new эВ(this));
      this.goalSelector.addGoal(1, new жЙ(this));
      this.goalSelector.addGoal(1, new 9ы(this));
      this.goalSelector.addGoal(4, new 西Г(this, 1.25));
      this.goalSelector.addGoal(5, new ЮЬ(this, 1.0));
      this.goalSelector.addGoal(6, new ЖЛ(this, М3.class, 6.0F));
      this.goalSelector.addGoal(7, new 衣э(this));
      this.targetSelector.addGoal(1, new сю(this));
      this.targetSelector.addGoal(2, new иг(this));
      this.targetSelector.addGoal(3, new 西Н(this, М3.class, 10, true, false, this::func_233680_b_));
      this.targetSelector.addGoal(4, new 西Н(this, ди.class, 10, true, true, (Predicate)null));
      this.targetSelector.addGoal(5, new Аш(this, false));
   }

   @Override
   public void writeAdditional(ЛЛ var1) {
      super.writeAdditional(var1);
      this.writeAngerNBT(var1);
   }

   public boolean isStanding() {
      return (Boolean)this.dataManager.get(IS_STANDING);
   }

   @Override
   protected бВ getHurtSound(ЪЭ var1) {
      return фы.ENTITY_POLAR_BEAR_HURT;
   }

   @Override
   public бс onInitialSpawn(э必 var1, жД var2, Ар var3, бс var4, ЛЛ var5) {
      if (var4 == null) {
         var4 = new ВЖ(1.0F);
      }

      return super.onInitialSpawn(var1, var2, var3, (бс)var4, var5);
   }

   public void setStanding(boolean var1) {
      this.dataManager.set(IS_STANDING, var1);
   }

   @Override
   public boolean attackEntityAsMob(ЪЮ var1) {
      boolean var2 = var1.attackEntityFrom(ЪЭ.causeMobDamage(this), (float)((int)this.getAttributeValue(Эч.ATTACK_DAMAGE)));
      if (var2) {
         this.applyEnchantments(this, var1);
      }

      return var2;
   }

   public void setAngerTime(int var1) {
      this.field_234218_bz_ = var1;
   }

   @Override
   protected float getWaterSlowDown() {
      return 0.98F;
   }

   public lх(1Х var1, Вг var2) {
      super(var1, var2);
   }

   public static boolean func_223320_c(1Х var0, 西Б var1, Ар var2, цМ var3, Random var4) {
      Optional var5 = var1.func_242406_i(var3);
      return !Objects.equals(var5, Optional.of(Бк.FROZEN_OCEAN)) && !Objects.equals(var5, Optional.of(Бк.DEEP_FROZEN_OCEAN))
         ? canAnimalSpawn(var0, var1, var2, var3, var4)
         : var1.getLightSubtracted(var3, 0) > 8 && var1.getBlockState(var3.down()).isIn(Рщ.ICE);
   }

   @Override
   public вЮ func_241840_a(Oм var1, вЮ var2) {
      return (вЮ)1Х.POLAR_BEAR.create(var1);
   }

   @Override
   protected бВ getAmbientSound() {
      return this.isChild() ? фы.ENTITY_POLAR_BEAR_AMBIENT_BABY : фы.ENTITY_POLAR_BEAR_AMBIENT;
   }

   public int getAngerTime() {
      return this.field_234218_bz_;
   }

   @Override
   protected void playStepSound(цМ var1, йщ var2) {
      this.playSound(фы.ENTITY_POLAR_BEAR_STEP, 0.15F, 1.0F);
   }

   public UUID getAngerTarget() {
      return this.field_234216_bA_;
   }
}
