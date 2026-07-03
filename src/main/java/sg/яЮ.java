package sg;

import java.util.Random;

public abstract class яЮ extends ЫЧ {
   Ря goalSelector;
   Вг world;
   чщ FROM_BUCKET;
   lЦ dataManager;
   boolean onGround;
   boolean collidedVertically;
   Random rand;
   boolean isAirBorne;
   зЯ moveController = new Ю1(this);

   @Override
   protected 诶М createNavigator(Вг var1) {
      return new Ой(this, var1);
   }

   @Override
   protected бВ getSwimSound() {
      return фы.ENTITY_FISH_SWIM;
   }

   @Override
   protected void registerGoals() {
      super.registerGoals();
      this.goalSelector.addGoal(0, new у0(this, 1.25));
      this.goalSelector.addGoal(2, new Ки(this, М3.class, 8.0F, 1.6, 1.4, 诶А.NOT_SPECTATING::test));
      this.goalSelector.addGoal(4, new Ож(this));
   }

   @Override
   public void travel(Ды var1) {
      if (this.isServerWorld() && this.isInWater()) {
         this.moveRelative(0.01F, var1);
         this.move(弟А.SELF, this.getMotion());
         this.setMotion(this.getMotion().scale(0.9));
         if (this.getAttackTarget() == null) {
            this.setMotion(this.getMotion().add(0.0, -0.005, 0.0));
         }
      } else {
         super.travel(var1);
      }
   }

   @Override
   protected _8 func_230254_b_(М3 var1, ф var2) {
      мЕ var3 = var1.getHeldItem(var2);
      if (var3.getItem() == оТ.WATER_BUCKET && this.isAlive()) {
         this.playSound(фы.ITEM_BUCKET_FILL_FISH, 1.0F, 1.0F);
         var3.shrink(1);
         мЕ var4 = this.getFishBucket();
         this.setBucketData(var4);
         if (!this.world.isRemote) {
            Сl.FILLED_BUCKET.trigger((ГЕ)var1, var4);
         }

         if (var3.isEmpty()) {
            var1.setHeldItem(var2, var4);
         } else if (!var1.inventory.addItemStackToInventory(var4)) {
            var1.dropItem(var4, false);
         }

         this.remove();
         return _8.func_233537_a_(this.world.isRemote);
      } else {
         return super.func_230254_b_(var1, var2);
      }
   }

   @Override
   public int getMaxSpawnedInChunk() {
      return 8;
   }

   protected boolean func_212800_dy() {
      return true;
   }

   @Override
   public boolean preventDespawn() {
      return super.preventDespawn() || this.isFromBucket();
   }

   public static void сТ() {
      FROM_BUCKET = lЦ.createKey(яЮ.class, КМ.BOOLEAN);
   }

   @Override
   public void writeAdditional(ЛЛ var1) {
      super.writeAdditional(var1);
      var1.putBoolean("FromBucket", this.isFromBucket());
   }

   @Override
   protected void registerData() {
      super.registerData();
      this.dataManager.register(FROM_BUCKET, false);
   }

   @Override
   public boolean canDespawn(double var1) {
      return !this.isFromBucket() && !this.hasCustomName();
   }

   @Override
   protected void playStepSound(цМ var1, йщ var2) {
   }

   public static 西0$西 func_234176_m_() {
      return 0Ф.func_233666_p_().createMutableAttribute(Эч.MAX_HEALTH, 3.0);
   }

   public void setFromBucket(boolean var1) {
      this.dataManager.set(FROM_BUCKET, var1);
   }

   protected void setBucketData(мЕ var1) {
      if (this.hasCustomName()) {
         var1.setDisplayName(this.getCustomName());
      }
   }

   public static boolean func_223363_b(1Х var0, 西Б var1, Ар var2, цМ var3, Random var4) {
      return var1.getBlockState(var3).isIn(Рщ.WATER) && var1.getBlockState(var3.up()).isIn(Рщ.WATER);
   }

   @Override
   public void readAdditional(ЛЛ var1) {
      super.readAdditional(var1);
      this.setFromBucket(var1.getBoolean("FromBucket"));
   }

   @Override
   protected float getStandingEyeHeight(衣й var1, оР var2) {
      return var2.height * 0.65F;
   }

   protected abstract бВ getFlopSound();

   protected abstract мЕ getFishBucket();

   @Override
   public void livingTick() {
      if (!this.isInWater() && this.onGround && this.collidedVertically) {
         this.setMotion(
            this.getMotion().add((double)((this.rand.nextFloat() * 2.0F - 1.0F) * 0.05F), 0.4F, (double)((this.rand.nextFloat() * 2.0F - 1.0F) * 0.05F))
         );
         this.onGround = false;
         this.isAirBorne = true;
         this.playSound(this.getFlopSound(), this.getSoundVolume(), this.getSoundPitch());
      }

      super.livingTick();
   }

   private boolean isFromBucket() {
      return (Boolean)this.dataManager.get(FROM_BUCKET);
   }

   public яЮ(1Х var1, Вг var2) {
      super(var1, var2);
   }
}
