package sg;

import java.util.Random;

public class ыА extends ЗO {
   Вг world;
   Random rand;
   int lifetime;
   boolean playerSpawned;
   float rotationYaw;
   float renderYawOffset;
   Ря goalSelector;
   Ря targetSelector;
   int experienceValue = 3;

   @Override
   public void livingTick() {
      super.livingTick();
      if (this.world.isRemote) {
         for (int var1 = 0; var1 < 2; var1++) {
            this.world
               .addParticle(
                  ъН.PORTAL,
                  this.getPosXRandom(0.5),
                  this.getPosYRandom(),
                  this.getPosZRandom(0.5),
                  (this.rand.nextDouble() - 0.5) * 2.0,
                  -this.rand.nextDouble(),
                  (this.rand.nextDouble() - 0.5) * 2.0
               );
         }
      } else {
         if (!this.isNoDespawnRequired()) {
            this.lifetime++;
         }

         if (this.lifetime >= 2400) {
            this.remove();
         }
      }
   }

   @Override
   public void writeAdditional(ЛЛ var1) {
      super.writeAdditional(var1);
      var1.putInt("Lifetime", this.lifetime);
      var1.putBoolean("PlayerSpawned", this.playerSpawned);
   }

   @Override
   public void readAdditional(ЛЛ var1) {
      super.readAdditional(var1);
      this.lifetime = var1.getInt("Lifetime");
      this.playerSpawned = var1.getBoolean("PlayerSpawned");
   }

   @Override
   protected float getStandingEyeHeight(衣й var1, оР var2) {
      return 0.13F;
   }

   @Override
   public void setRenderYawOffset(float var1) {
      this.rotationYaw = var1;
      super.setRenderYawOffset(var1);
   }

   @Override
   public void tick() {
      this.renderYawOffset = this.rotationYaw;
      super.tick();
   }

   public void setSpawnedByPlayer(boolean var1) {
      this.playerSpawned = var1;
   }

   @Override
   public lе getCreatureAttribute() {
      return lе.ARTHROPOD;
   }

   public static boolean func_223328_b(1Х var0, 西Б var1, Ар var2, цМ var3, Random var4) {
      if (canMonsterSpawn(var0, var1, var2, var3, var4)) {
         М3 var5 = var1.getClosestPlayer((double)var3.getX() + 0.5, (double)var3.getY() + 0.5, (double)var3.getZ() + 0.5, 5.0, true);
         return var5 == null;
      } else {
         return false;
      }
   }

   @Override
   protected void registerGoals() {
      this.goalSelector.addGoal(1, new эВ(this));
      this.goalSelector.addGoal(2, new ЙЩ(this, 1.0, false));
      this.goalSelector.addGoal(3, new мэ(this, 1.0));
      this.goalSelector.addGoal(7, new ЖЛ(this, М3.class, 8.0F));
      this.goalSelector.addGoal(8, new 衣э(this));
      this.targetSelector.addGoal(1, new Зщ(this).setCallsForHelp());
      this.targetSelector.addGoal(2, new 西Н(this, М3.class, true));
   }

   @Override
   protected бВ getDeathSound() {
      return фы.ENTITY_ENDERMITE_DEATH;
   }

   @Override
   protected бВ getHurtSound(ЪЭ var1) {
      return фы.ENTITY_ENDERMITE_HURT;
   }

   @Override
   protected boolean canTriggerWalking() {
      return false;
   }

   public ыА(1Х var1, Вг var2) {
      super(var1, var2);
   }

   @Override
   protected бВ getAmbientSound() {
      return фы.ENTITY_ENDERMITE_AMBIENT;
   }

   @Override
   public double getYOffset() {
      return 0.1;
   }

   @Override
   protected void playStepSound(цМ var1, йщ var2) {
      this.playSound(фы.ENTITY_ENDERMITE_STEP, 0.15F, 1.0F);
   }

   public static 西0$西 func_234288_m_() {
      return ЗO.func_234295_eP_()
         .createMutableAttribute(Эч.MAX_HEALTH, 8.0)
         .createMutableAttribute(Эч.MOVEMENT_SPEED, 0.25)
         .createMutableAttribute(Эч.ATTACK_DAMAGE, 2.0);
   }

   public boolean isSpawnedByPlayer() {
      return this.playerSpawned;
   }
}
