package sg;

import java.util.Random;

public class Пк extends Е_ {
   вр field_213531_bB;
   Ря goalSelector;
   Чш BREEDING_ITEMS;
   чщ IS_TRUSTING;
   lЦ dataManager;
   цу aiTempt;
   Ря targetSelector;
   Вг world;
   Random rand;
   int ticksExisted;

   @Override
   public boolean onLivingFall(float var1, float var2) {
      return false;
   }

   protected void func_213529_dV() {
      if (this.field_213531_bB == null) {
         this.field_213531_bB = new вр(this, М3.class, 16.0F, 0.8, 1.33);
      }

      this.goalSelector.removeGoal(this.field_213531_bB);
      if (!this.isTrusting()) {
         this.goalSelector.addGoal(4, this.field_213531_bB);
      }
   }

   public Пк(1Х var1, Вг var2) {
      super(var1, var2);
      this.func_213529_dV();
   }

   public static 西0$西 func_234201_eI_() {
      return 0Ф.func_233666_p_()
         .createMutableAttribute(Эч.MAX_HEALTH, 10.0)
         .createMutableAttribute(Эч.MOVEMENT_SPEED, 0.3F)
         .createMutableAttribute(Эч.ATTACK_DAMAGE, 3.0);
   }

   @Override
   public boolean isNotColliding(да var1) {
      if (var1.checkNoEntityCollision(this) && !var1.containsAnyLiquid(this.getBoundingBox())) {
         цМ var2 = this.getPosition();
         if (var2.getY() < var1.getSeaLevel()) {
            return false;
         }

         йщ var3 = var1.getBlockState(var2.down());
         if (var3.isIn(Рщ.GRASS_BLOCK) || var3.isIn(Еи.LEAVES)) {
            return true;
         }
      }

      return false;
   }

   public static void рЬ() {
      BREEDING_ITEMS = Чш.fromItems(оТ.COD, оТ.SALMON);
      IS_TRUSTING = lЦ.createKey(Пк.class, КМ.BOOLEAN);
   }

   @Override
   public void readAdditional(ЛЛ var1) {
      super.readAdditional(var1);
      this.setTrusting(var1.getBoolean("Trusting"));
   }

   @Override
   public Ды func_241205_ce_() {
      return new Ды(0.0, (double)(0.5F * this.getEyeHeight()), (double)(this.getWidth() * 0.4F));
   }

   @Override
   public boolean isBreedingItem(мЕ var1) {
      return BREEDING_ITEMS.test(var1);
   }

   @Override
   protected void registerData() {
      super.registerData();
      this.dataManager.register(IS_TRUSTING, false);
   }

   @Override
   public void handleStatusUpdate(byte var1) {
      if (var1 == 41) {
         this.func_213527_s(true);
      } else if (var1 == 40) {
         this.func_213527_s(false);
      } else {
         super.handleStatusUpdate(var1);
      }
   }

   private boolean isTrusting() {
      return (Boolean)this.dataManager.get(IS_TRUSTING);
   }

   @Override
   protected void registerGoals() {
      this.aiTempt = new цу(this, 0.6, BREEDING_ITEMS, true);
      this.goalSelector.addGoal(1, new эВ(this));
      this.goalSelector.addGoal(3, this.aiTempt);
      this.goalSelector.addGoal(7, new 衣西(this, 0.3F));
      this.goalSelector.addGoal(8, new Бф(this));
      this.goalSelector.addGoal(9, new 0У(this, 0.8));
      this.goalSelector.addGoal(10, new мэ(this, 0.8, 1.0000001E-5F));
      this.goalSelector.addGoal(11, new ЖЛ(this, М3.class, 10.0F));
      this.targetSelector.addGoal(1, new 西Н(this, Лю.class, false));
      this.targetSelector.addGoal(1, new 西Н(this, ФИ.class, 10, false, false, ФИ.TARGET_DRY_BABY));
   }

   @Override
   public _8 func_230254_b_(М3 var1, ф var2) {
      мЕ var3 = var1.getHeldItem(var2);
      if ((this.aiTempt == null || this.aiTempt.isRunning()) && !this.isTrusting() && this.isBreedingItem(var3) && var1.getDistanceSq(this) < 9.0) {
         this.consumeItemFromStack(var1, var3);
         if (!this.world.isRemote) {
            if (this.rand.nextInt(3) == 0) {
               this.setTrusting(true);
               this.func_213527_s(true);
               this.world.setEntityState(this, (byte)41);
            } else {
               this.func_213527_s(false);
               this.world.setEntityState(this, (byte)40);
            }
         }

         return _8.func_233537_a_(this.world.isRemote);
      } else {
         return super.func_230254_b_(var1, var2);
      }
   }

   public Пк func_241840_a(Oм var1, вЮ var2) {
      return (Пк)1Х.OCELOT.create(var1);
   }

   @Override
   public boolean attackEntityAsMob(ЪЮ var1) {
      return var1.attackEntityFrom(ЪЭ.causeMobDamage(this), this.func_226517_es_());
   }

   @Override
   public boolean attackEntityFrom(ЪЭ var1, float var2) {
      return this.isInvulnerableTo(var1) ? false : super.attackEntityFrom(var1, var2);
   }

   @Override
   protected бВ getDeathSound() {
      return фы.ENTITY_OCELOT_DEATH;
   }

   private void setTrusting(boolean var1) {
      this.dataManager.set(IS_TRUSTING, var1);
      this.func_213529_dV();
   }

   public static boolean func_223319_c(1Х var0, 西Б var1, Ар var2, цМ var3, Random var4) {
      return var4.nextInt(3) != 0;
   }

   @Override
   public int getTalkInterval() {
      return 900;
   }

   @Override
   public void updateAITasks() {
      if (this.getMoveHelper().isUpdating()) {
         double var1 = this.getMoveHelper().getSpeed();
         if (var1 == 0.6) {
            this.setPose(衣й.CROUCHING);
            this.setSprinting(false);
         } else if (var1 == 1.33) {
            this.setPose(衣й.STANDING);
            this.setSprinting(true);
         } else {
            this.setPose(衣й.STANDING);
            this.setSprinting(false);
         }
      } else {
         this.setPose(衣й.STANDING);
         this.setSprinting(false);
      }
   }

   private void func_213527_s(boolean var1) {
      Эь var2 = ъН.HEART;
      if (!var1) {
         var2 = ъН.SMOKE;
      }

      for (int var3 = 0; var3 < 7; var3++) {
         double var4 = this.rand.nextGaussian() * 0.02;
         double var6 = this.rand.nextGaussian() * 0.02;
         double var8 = this.rand.nextGaussian() * 0.02;
         this.world.addParticle(var2, this.getPosXRandom(1.0), this.getPosYRandom() + 0.5, this.getPosZRandom(1.0), var4, var6, var8);
      }
   }

   @Override
   public бс onInitialSpawn(э必 var1, жД var2, Ар var3, бс var4, ЛЛ var5) {
      if (var4 == null) {
         var4 = new ВЖ(1.0F);
      }

      return super.onInitialSpawn(var1, var2, var3, (бс)var4, var5);
   }

   @Override
   public void writeAdditional(ЛЛ var1) {
      super.writeAdditional(var1);
      var1.putBoolean("Trusting", this.isTrusting());
   }

   @Override
   protected бВ getAmbientSound() {
      return фы.ENTITY_OCELOT_AMBIENT;
   }

   @Override
   protected бВ getHurtSound(ЪЭ var1) {
      return фы.ENTITY_OCELOT_HURT;
   }

   @Override
   public boolean canDespawn(double var1) {
      return !this.isTrusting() && this.ticksExisted > 2400;
   }

   private float func_226517_es_() {
      return (float)this.getAttributeValue(Эч.ATTACK_DAMAGE);
   }
}
