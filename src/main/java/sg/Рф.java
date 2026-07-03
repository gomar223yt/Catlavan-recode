package sg;

import java.util.Random;

public class Рф extends 1у {
   lЦ dataManager;
   чщ ATTACKING;
   int explosionStrength = 1;
   Ря goalSelector;
   Ря targetSelector;
   int experienceValue = 5;
   зЯ moveController = new лд(this);

   public void setAttacking(boolean var1) {
      this.dataManager.set(ATTACKING, var1);
   }

   @Override
   public void readAdditional(ЛЛ var1) {
      super.readAdditional(var1);
      if (var1.contains("ExplosionPower", 99)) {
         this.explosionStrength = var1.getInt("ExplosionPower");
      }
   }

   @Override
   public void writeAdditional(ЛЛ var1) {
      super.writeAdditional(var1);
      var1.putInt("ExplosionPower", this.explosionStrength);
   }

   @Override
   protected бВ getDeathSound() {
      return фы.ENTITY_GHAST_DEATH;
   }

   @Override
   protected float getSoundVolume() {
      return 5.0F;
   }

   public static 西0$西 func_234290_eH_() {
      return 0Ф.func_233666_p_().createMutableAttribute(Эч.MAX_HEALTH, 10.0).createMutableAttribute(Эч.FOLLOW_RANGE, 100.0);
   }

   @Override
   public А衣 getSoundCategory() {
      return А衣.HOSTILE;
   }

   @Override
   protected void registerData() {
      super.registerData();
      this.dataManager.register(ATTACKING, false);
   }

   public boolean isAttacking() {
      return (Boolean)this.dataManager.get(ATTACKING);
   }

   @Override
   protected бВ getAmbientSound() {
      return фы.ENTITY_GHAST_AMBIENT;
   }

   public static boolean func_223368_b(1Х var0, 西Б var1, Ар var2, цМ var3, Random var4) {
      return var1.getDifficulty() != яl.PEACEFUL && var4.nextInt(20) == 0 && canSpawnOn(var0, var1, var2, var3, var4);
   }

   @Override
   public boolean attackEntityFrom(ЪЭ var1, float var2) {
      if (this.isInvulnerableTo(var1)) {
         return false;
      } else if (var1.getImmediateSource() instanceof щд && var1.getTrueSource() instanceof М3) {
         super.attackEntityFrom(var1, 1000.0F);
         return true;
      } else {
         return super.attackEntityFrom(var1, var2);
      }
   }

   @Override
   protected void registerGoals() {
      this.goalSelector.addGoal(5, new Тl(this));
      this.goalSelector.addGoal(7, new Жн(this));
      this.goalSelector.addGoal(7, new 1Я(this));
      this.targetSelector.addGoal(1, new 西Н(this, М3.class, 10, true, false, var1 -> Math.abs(var1.getPosY() - this.getPosY()) <= 4.0));
   }

   @Override
   protected float getStandingEyeHeight(衣й var1, оР var2) {
      return 2.6F;
   }

   public static void _лИ/* $VF was: 8лИ*/() {
      ATTACKING = lЦ.createKey(Рф.class, КМ.BOOLEAN);
   }

   public int getFireballStrength() {
      return this.explosionStrength;
   }

   @Override
   public int getMaxSpawnedInChunk() {
      return 1;
   }

   public Рф(1Х var1, Вг var2) {
      super(var1, var2);
   }

   @Override
   protected бВ getHurtSound(ЪЭ var1) {
      return фы.ENTITY_GHAST_HURT;
   }

   @Override
   protected boolean isDespawnPeaceful() {
      return true;
   }
}
