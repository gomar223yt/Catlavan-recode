package sg;

import java.util.Objects;
import java.util.Optional;
import java.util.Random;

public class 05 extends 0Ф {
   Random rand;
   lЦ dataManager;
   static чщ SLIME_SIZE;
   float rotationYawHead;
   float rotationYaw;
   float renderYawOffset;
   boolean wasOnGround;
   float squishFactor;
   float squishAmount;
   float prevSquishFactor;
   boolean onGround;
   Вг world;
   boolean isAirBorne;
   зЯ moveController = new ЦЫ(this);
   Ря goalSelector;
   Ря targetSelector;
   int experienceValue;

   protected float func_225512_er_() {
      return (float)this.getAttributeValue(Эч.ATTACK_DAMAGE);
   }

   @Override
   public void onCollideWithPlayer(М3 var1) {
      if (this.canDamagePlayer()) {
         this.dealDamage(var1);
      }
   }

   public static boolean func_223366_c(1Х var0, 西Б var1, Ар var2, цМ var3, Random var4) {
      if (var1.getDifficulty() != яl.PEACEFUL) {
         if (Objects.equals(var1.func_242406_i(var3), Optional.of(Бк.SWAMP))
            && var3.getY() > 50
            && var3.getY() < 70
            && var4.nextFloat() < 0.5F
            && var4.nextFloat() < var1.getMoonFactor()
            && var1.getLight(var3) <= var4.nextInt(8)) {
            return canSpawnOn(var0, var1, var2, var3, var4);
         }

         if (!(var1 instanceof Яу)) {
            return false;
         }

         ъС var5 = new ъС(var3);
         boolean var6 = Ъ9.seedSlimeChunk(var5.x, var5.z, ((Яу)var1).getSeed(), 987234911L).nextInt(10) == 0;
         if (var4.nextInt(10) == 0 && var6 && var3.getY() < 40) {
            return canSpawnOn(var0, var1, var2, var3, var4);
         }
      }

      return false;
   }

   protected void dealDamage(ск var1) {
      if (this.isAlive()) {
         int var2 = this.getSlimeSize();
         if (this.getDistanceSq(var1) < 0.6 * (double)var2 * 0.6 * (double)var2
            && this.canEntityBeSeen(var1)
            && var1.attackEntityFrom(ЪЭ.causeMobDamage(this), this.func_225512_er_())) {
            this.playSound(фы.ENTITY_SLIME_ATTACK, 1.0F, (this.rand.nextFloat() - this.rand.nextFloat()) * 0.2F + 1.0F);
            this.applyEnchantments(this, var1);
         }
      }
   }

   protected Х5 getSquishParticle() {
      return ъН.ITEM_SLIME;
   }

   public int getSlimeSize() {
      return (Integer)this.dataManager.get(SLIME_SIZE);
   }

   @Override
   public void notifyDataManagerChange(чщ var1) {
      if (SLIME_SIZE.equals(var1)) {
         this.recalculateSize();
         this.rotationYaw = this.rotationYawHead;
         this.renderYawOffset = this.rotationYawHead;
         if (this.isInWater() && this.rand.nextInt(20) == 0) {
            this.doWaterSplashEffect();
         }
      }

      super.notifyDataManagerChange(var1);
   }

   public boolean isSmallSlime() {
      return this.getSlimeSize() <= 1;
   }

   @Override
   protected бВ getDeathSound() {
      return this.isSmallSlime() ? фы.ENTITY_SLIME_DEATH_SMALL : фы.ENTITY_SLIME_DEATH;
   }

   @Override
   protected boolean isDespawnPeaceful() {
      return this.getSlimeSize() > 0;
   }

   @Override
   public void writeAdditional(ЛЛ var1) {
      super.writeAdditional(var1);
      var1.putInt("Size", this.getSlimeSize() - 1);
      var1.putBoolean("wasOnGround", this.wasOnGround);
   }

   @Override
   public void tick() {
      this.squishFactor = this.squishFactor + (this.squishAmount - this.squishFactor) * 0.5F;
      this.prevSquishFactor = this.squishFactor;
      super.tick();
      if (this.onGround && !this.wasOnGround) {
         int var1 = this.getSlimeSize();

         for (int var2 = 0; var2 < var1 * 8; var2++) {
            float var3 = this.rand.nextFloat() * (float) (Math.PI * 2);
            float var4 = this.rand.nextFloat() * 0.5F + 0.5F;
            float var5 = УХ.sin(var3) * (float)var1 * 0.5F * var4;
            float var6 = УХ.cos(var3) * (float)var1 * 0.5F * var4;
            this.world.addParticle(this.getSquishParticle(), this.getPosX() + (double)var5, this.getPosY(), this.getPosZ() + (double)var6, 0.0, 0.0, 0.0);
         }

         this.playSound(this.getSquishSound(), this.getSoundVolume(), ((this.rand.nextFloat() - this.rand.nextFloat()) * 0.2F + 1.0F) / 0.8F);
         this.squishAmount = -0.5F;
      } else if (!this.onGround && this.wasOnGround) {
         this.squishAmount = 1.0F;
      }

      this.wasOnGround = this.onGround;
      this.alterSquishAmount();
   }

   protected бВ getSquishSound() {
      return this.isSmallSlime() ? фы.ENTITY_SLIME_SQUISH_SMALL : фы.ENTITY_SLIME_SQUISH;
   }

   @Override
   protected до getLootTable() {
      return this.getSlimeSize() == 1 ? this.getType().getLootTable() : У2.EMPTY;
   }

   @Override
   public бс onInitialSpawn(э必 var1, жД var2, Ар var3, бс var4, ЛЛ var5) {
      int var6 = this.rand.nextInt(3);
      if (var6 < 2 && this.rand.nextFloat() < 0.5F * var2.getClampedAdditionalDifficulty()) {
         var6++;
      }

      int var7 = 1 << var6;
      this.setSlimeSize(var7, true);
      return super.onInitialSpawn(var1, var2, var3, var4, var5);
   }

   @Override
   public void applyEntityCollision(ЪЮ var1) {
      super.applyEntityCollision(var1);
      if (var1 instanceof ПП && this.canDamagePlayer()) {
         this.dealDamage((ск)var1);
      }
   }

   @Override
   protected float getSoundVolume() {
      return 0.4F * (float)this.getSlimeSize();
   }

   private float func_234304_m_() {
      float var1 = this.isSmallSlime() ? 1.4F : 0.8F;
      return ((this.rand.nextFloat() - this.rand.nextFloat()) * 0.2F + 1.0F) * var1;
   }

   public static void 西А() {
      SLIME_SIZE = lЦ.createKey(05.class, КМ.VARINT);
   }

   @Override
   public void remove() {
      int var1 = this.getSlimeSize();
      if (!this.world.isRemote && var1 > 1 && this.getShouldBeDead()) {
         щЖ var2 = this.getCustomName();
         boolean var3 = this.isAIDisabled();
         float var4 = (float)var1 / 4.0F;
         int var5 = var1 / 2;
         int var6 = 2 + this.rand.nextInt(3);

         for (int var7 = 0; var7 < var6; var7++) {
            float var8 = ((float)(var7 % 2) - 0.5F) * var4;
            float var9 = ((float)(var7 / 2) - 0.5F) * var4;
            05 var10 = (05)this.getType().create(this.world);
            if (this.isNoDespawnRequired()) {
               var10.enablePersistence();
            }

            var10.setCustomName(var2);
            var10.setNoAI(var3);
            var10.setInvulnerable(this.isInvulnerable());
            var10.setSlimeSize(var5, true);
            var10.setLocationAndAngles(this.getPosX() + (double)var8, this.getPosY() + 0.5, this.getPosZ() + (double)var9, this.rand.nextFloat() * 360.0F, 0.0F);
            this.world.addEntity(var10);
         }
      }

      super.remove();
   }

   @Override
   public 1Х getType() {
      return super.getType();
   }

   @Override
   public int getVerticalFaceSpeed() {
      return 0;
   }

   @Override
   protected бВ getHurtSound(ЪЭ var1) {
      return this.isSmallSlime() ? фы.ENTITY_SLIME_HURT_SMALL : фы.ENTITY_SLIME_HURT;
   }

   @Override
   public void readAdditional(ЛЛ var1) {
      int var2 = var1.getInt("Size");
      if (var2 < 0) {
         var2 = 0;
      }

      this.setSlimeSize(var2 + 1, false);
      super.readAdditional(var1);
      this.wasOnGround = var1.getBoolean("wasOnGround");
   }

   protected бВ getJumpSound() {
      return this.isSmallSlime() ? фы.ENTITY_SLIME_JUMP_SMALL : фы.ENTITY_SLIME_JUMP;
   }

   @Override
   protected void jump() {
      Ды var1 = this.getMotion();
      this.setMotion(var1.x, (double)this.getJumpUpwardsMotion(), var1.z);
      this.isAirBorne = true;
   }

   @Override
   public void recalculateSize() {
      double var1 = this.getPosX();
      double var3 = this.getPosY();
      double var5 = this.getPosZ();
      super.recalculateSize();
      this.setPosition(var1, var3, var5);
   }

   protected void alterSquishAmount() {
      this.squishAmount *= 0.6F;
   }

   public _5/* $VF was: 05*/(1Х var1, Вг var2) {
      super(var1, var2);
   }

   protected boolean canDamagePlayer() {
      return !this.isSmallSlime() && this.isServerWorld();
   }

   protected boolean makesSoundOnJump() {
      return this.getSlimeSize() > 0;
   }

   @Override
   protected float getStandingEyeHeight(衣й var1, оР var2) {
      return 0.625F * var2.height;
   }

   protected int getJumpDelay() {
      return this.rand.nextInt(20) + 10;
   }

   @Override
   protected void registerGoals() {
      this.goalSelector.addGoal(1, new э(this));
      this.goalSelector.addGoal(2, new Ии(this));
      this.goalSelector.addGoal(3, new Жп(this));
      this.goalSelector.addGoal(5, new ШЖ(this));
      this.targetSelector.addGoal(1, new 西Н(this, М3.class, 10, true, false, var1 -> Math.abs(var1.getPosY() - this.getPosY()) <= 4.0));
      this.targetSelector.addGoal(3, new 西Н(this, ПП.class, true));
   }

   @Override
   public оР getSize(衣й var1) {
      return super.getSize(var1).scale(0.255F * (float)this.getSlimeSize());
   }

   @Override
   protected void registerData() {
      super.registerData();
      this.dataManager.register(SLIME_SIZE, 1);
   }

   protected void setSlimeSize(int var1, boolean var2) {
      this.dataManager.set(SLIME_SIZE, var1);
      this.recenterBoundingBox();
      this.recalculateSize();
      this.getAttribute(Эч.MAX_HEALTH).setBaseValue((double)(var1 * var1));
      this.getAttribute(Эч.MOVEMENT_SPEED).setBaseValue((double)(0.2F + 0.1F * (float)var1));
      this.getAttribute(Эч.ATTACK_DAMAGE).setBaseValue((double)var1);
      if (var2) {
         this.setHealth(this.getMaxHealth());
      }

      this.experienceValue = var1;
   }
}
