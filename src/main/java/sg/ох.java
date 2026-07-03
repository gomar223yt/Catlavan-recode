package sg;

import java.util.Random;

public class ох extends Е_ {
   int jumpTicks;
   int jumpDuration;
   Ря goalSelector;
   boolean collidedHorizontally;
   зЯ moveController;
   诶М navigator;
   int carrotTicks;
   Вг world;
   7Ш jumpController = new к西(this, this);
   lЦ dataManager;
   чщ RABBIT_TYPE;
   float rotationYaw;
   Ря targetSelector;
   до KILLER_BUNNY;
   int currentMoveTypeDuration;
   Random rand;
   boolean onGround;
   boolean wasOnGround;
   boolean isJumping;

   @Override
   public void livingTick() {
      super.livingTick();
      if (this.jumpTicks != this.jumpDuration) {
         this.jumpTicks++;
      } else if (this.jumpDuration != 0) {
         this.jumpTicks = 0;
         this.jumpDuration = 0;
         this.setJumping(false);
      }
   }

   @Override
   protected void registerGoals() {
      this.goalSelector.addGoal(1, new эВ(this));
      this.goalSelector.addGoal(1, new цы(this, 2.2));
      this.goalSelector.addGoal(2, new 0У(this, 0.8));
      this.goalSelector.addGoal(3, new Эс(this, 1.0, Чш.fromItems(оТ.CARROT, оТ.GOLDEN_CARROT, Рщ.DANDELION), false));
      this.goalSelector.addGoal(4, new ЪР(this, М3.class, 8.0F, 2.2, 2.2));
      this.goalSelector.addGoal(4, new ЪР(this, Уж.class, 10.0F, 2.2, 2.2));
      this.goalSelector.addGoal(4, new ЪР(this, ЗO.class, 4.0F, 2.2, 2.2));
      this.goalSelector.addGoal(5, new ь0(this));
      this.goalSelector.addGoal(6, new мэ(this, 0.6));
      this.goalSelector.addGoal(11, new ЖЛ(this, М3.class, 10.0F));
   }

   public float getJumpCompletion(float var1) {
      return this.jumpDuration == 0 ? 0.0F : ((float)this.jumpTicks + var1) / (float)this.jumpDuration;
   }

   public static boolean func_223321_c(1Х var0, 西Б var1, Ар var2, цМ var3, Random var4) {
      йщ var5 = var1.getBlockState(var3.down());
      return (var5.isIn(Рщ.GRASS_BLOCK) || var5.isIn(Рщ.SNOW) || var5.isIn(Рщ.SAND)) && var1.getLightSubtracted(var3, 0) > 8;
   }

   @Override
   protected float getJumpUpwardsMotion() {
      if (!this.collidedHorizontally && (!this.moveController.isUpdating() || !(this.moveController.getY() > this.getPosY() + 0.5))) {
         жИ var1 = this.navigator.getPath();
         if (var1 != null && !var1.isFinished()) {
            Ды var2 = var1.getPosition(this);
            if (var2.y > this.getPosY() + 0.5) {
               return 0.5F;
            }
         }

         return this.moveController.getSpeed() <= 0.6 ? 0.2F : 0.3F;
      } else {
         return 0.5F;
      }
   }

   @Override
   public void writeAdditional(ЛЛ var1) {
      super.writeAdditional(var1);
      var1.putInt("RabbitType", this.getRabbitType());
      var1.putInt("MoreCarrotTicks", this.carrotTicks);
   }

   @Override
   protected бВ getAmbientSound() {
      return фы.ENTITY_RABBIT_AMBIENT;
   }

   @Override
   public Ды func_241205_ce_() {
      return new Ды(0.0, (double)(0.6F * this.getEyeHeight()), (double)(this.getWidth() * 0.4F));
   }

   @Override
   public void handleStatusUpdate(byte var1) {
      if (var1 == 1) {
         this.func_233569_aL_();
         this.jumpDuration = 10;
         this.jumpTicks = 0;
      } else {
         super.handleStatusUpdate(var1);
      }
   }

   @Override
   protected void jump() {
      super.jump();
      double var1 = this.moveController.getSpeed();
      if (var1 > 0.0) {
         double var3 = horizontalMag(this.getMotion());
         if (var3 < 0.01) {
            this.moveRelative(0.1F, new Ды(0.0, 0.0, 1.0));
         }
      }

      if (!this.world.isRemote) {
         this.world.setEntityState(this, (byte)1);
      }
   }

   protected бВ getJumpSound() {
      return фы.ENTITY_RABBIT_JUMP;
   }

   private boolean isCarrotEaten() {
      return this.carrotTicks == 0;
   }

   public void setMovementSpeed(double var1) {
      this.getNavigator().setSpeed(var1);
      this.moveController.setMoveTo(this.moveController.getX(), this.moveController.getY(), this.moveController.getZ(), var1);
   }

   private void disableJumpControl() {
      ((к西)this.jumpController).setCanJump(false);
   }

   public int getRabbitType() {
      return (Integer)this.dataManager.get(RABBIT_TYPE);
   }

   private void calculateRotationYaw(double var1, double var3) {
      this.rotationYaw = (float)(УХ.atan2(var3 - this.getPosZ(), var1 - this.getPosX()) * 180.0F / (float)Math.PI) - 90.0F;
   }

   @Override
   protected void registerData() {
      super.registerData();
      this.dataManager.register(RABBIT_TYPE, 0);
   }

   public void setRabbitType(int var1) {
      if (var1 == 99) {
         this.getAttribute(Эч.ARMOR).setBaseValue(8.0);
         this.goalSelector.addGoal(4, new нт(this));
         this.targetSelector.addGoal(1, new Зщ(this).setCallsForHelp());
         this.targetSelector.addGoal(2, new 西Н(this, М3.class, true));
         this.targetSelector.addGoal(2, new 西Н(this, Уж.class, true));
         if (!this.hasCustomName()) {
            this.setCustomName(new йа(诶У.makeTranslationKey("entity", KILLER_BUNNY)));
         }
      }

      this.dataManager.set(RABBIT_TYPE, var1);
   }

   @Override
   protected бВ getDeathSound() {
      return фы.ENTITY_RABBIT_DEATH;
   }

   public void startJumping() {
      this.setJumping(true);
      this.jumpDuration = 10;
      this.jumpTicks = 0;
   }

   public static void шы() {
      RABBIT_TYPE = lЦ.createKey(ох.class, КМ.VARINT);
      KILLER_BUNNY = new до("killer_bunny");
   }

   @Override
   public void readAdditional(ЛЛ var1) {
      super.readAdditional(var1);
      this.setRabbitType(var1.getInt("RabbitType"));
      this.carrotTicks = var1.getInt("MoreCarrotTicks");
   }

   private void updateMoveTypeDuration() {
      if (this.moveController.getSpeed() < 2.2) {
         this.currentMoveTypeDuration = 10;
      } else {
         this.currentMoveTypeDuration = 1;
      }
   }

   @Override
   public boolean isBreedingItem(мЕ var1) {
      return this.isRabbitBreedingItem(var1.getItem());
   }

   private void enableJumpControl() {
      ((к西)this.jumpController).setCanJump(true);
   }

   @Override
   protected бВ getHurtSound(ЪЭ var1) {
      return фы.ENTITY_RABBIT_HURT;
   }

   @Override
   public бс onInitialSpawn(э必 var1, жД var2, Ар var3, бс var4, ЛЛ var5) {
      int var6 = this.getRandomRabbitType(var1);
      if (var4 instanceof цн) {
         var6 = ((цн)var4).typeData;
      } else {
         var4 = new цн(var6);
      }

      this.setRabbitType(var6);
      return super.onInitialSpawn(var1, var2, var3, (бс)var4, var5);
   }

   private boolean isRabbitBreedingItem(ф9 var1) {
      return var1 == оТ.CARROT || var1 == оТ.GOLDEN_CARROT || var1 == Рщ.DANDELION.asItem();
   }

   @Override
   public А衣 getSoundCategory() {
      return this.getRabbitType() == 99 ? А衣.HOSTILE : А衣.NEUTRAL;
   }

   private void checkLandingDelay() {
      this.updateMoveTypeDuration();
      this.disableJumpControl();
   }

   @Override
   public void updateAITasks() {
      if (this.currentMoveTypeDuration > 0) {
         this.currentMoveTypeDuration--;
      }

      if (this.carrotTicks > 0) {
         this.carrotTicks = this.carrotTicks - this.rand.nextInt(3);
         if (this.carrotTicks < 0) {
            this.carrotTicks = 0;
         }
      }

      if (this.onGround) {
         if (!this.wasOnGround) {
            this.setJumping(false);
            this.checkLandingDelay();
         }

         if (this.getRabbitType() == 99 && this.currentMoveTypeDuration == 0) {
            ск var1 = this.getAttackTarget();
            if (var1 != null && this.getDistanceSq(var1) < 16.0) {
               this.calculateRotationYaw(var1.getPosX(), var1.getPosZ());
               this.moveController.setMoveTo(var1.getPosX(), var1.getPosY(), var1.getPosZ(), this.moveController.getSpeed());
               this.startJumping();
               this.wasOnGround = true;
            }
         }

         к西 var4 = (к西)this.jumpController;
         if (!var4.getIsJumping()) {
            if (this.moveController.isUpdating() && this.currentMoveTypeDuration == 0) {
               жИ var2 = this.navigator.getPath();
               Ды var3 = new Ды(this.moveController.getX(), this.moveController.getY(), this.moveController.getZ());
               if (var2 != null && !var2.isFinished()) {
                  var3 = var2.getPosition(this);
               }

               this.calculateRotationYaw(var3.x, var3.z);
               this.startJumping();
            }
         } else if (!var4.canJump()) {
            this.enableJumpControl();
         }
      }

      this.wasOnGround = this.onGround;
   }

   public ох(1Х var1, Вг var2) {
      super(var1, var2);
      this.moveController = new мТ(this);
      this.setMovementSpeed(0.0);
   }

   @Override
   public boolean attackEntityAsMob(ЪЮ var1) {
      if (this.getRabbitType() == 99) {
         this.playSound(фы.ENTITY_RABBIT_ATTACK, 1.0F, (this.rand.nextFloat() - this.rand.nextFloat()) * 0.2F + 1.0F);
         return var1.attackEntityFrom(ЪЭ.causeMobDamage(this), 8.0F);
      } else {
         return var1.attackEntityFrom(ЪЭ.causeMobDamage(this), 3.0F);
      }
   }

   public ох func_241840_a(Oм var1, вЮ var2) {
      ох var3 = (ох)1Х.RABBIT.create(var1);
      int var4 = this.getRandomRabbitType(var1);
      if (this.rand.nextInt(20) != 0) {
         if (var2 instanceof ох && this.rand.nextBoolean()) {
            var4 = ((ох)var2).getRabbitType();
         } else {
            var4 = this.getRabbitType();
         }
      }

      var3.setRabbitType(var4);
      return var3;
   }

   @Override
   public boolean attackEntityFrom(ЪЭ var1, float var2) {
      return this.isInvulnerableTo(var1) ? false : super.attackEntityFrom(var1, var2);
   }

   private int getRandomRabbitType(西Б var1) {
      1У var2 = var1.getBiome(this.getPosition());
      int var3 = this.rand.nextInt(100);
      if (var2.getPrecipitation() == 1У$Й.SNOW) {
         return var3 < 80 ? 1 : 3;
      } else if (var2.getCategory() == 1У$ы.DESERT) {
         return 4;
      } else {
         return var3 < 50 ? 0 : (var3 < 90 ? 5 : 2);
      }
   }

   @Override
   public boolean func_230269_aK_() {
      return false;
   }

   @Override
   public void setJumping(boolean var1) {
      super.setJumping(var1);
      if (var1) {
         this.playSound(this.getJumpSound(), this.getSoundVolume(), ((this.rand.nextFloat() - this.rand.nextFloat()) * 0.2F + 1.0F) * 0.8F);
      }
   }

   public static 西0$西 func_234224_eJ_() {
      return 0Ф.func_233666_p_().createMutableAttribute(Эч.MAX_HEALTH, 3.0).createMutableAttribute(Эч.MOVEMENT_SPEED, 0.3F);
   }
}
