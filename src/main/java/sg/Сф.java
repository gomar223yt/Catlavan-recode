package sg;

public class Сф extends а衣 {
   lЦ dataManager;
   чщ PUMPKIN_EQUIPPED;
   Вг world;
   Ря goalSelector;
   Ря targetSelector;

   public Сф(1Х var1, Вг var2) {
      super(var1, var2);
   }

   @Override
   protected void registerData() {
      super.registerData();
      this.dataManager.register(PUMPKIN_EQUIPPED, (byte)16);
   }

   public void shear(А衣 var1) {
      this.world.playMovingSound((М3)null, this, фы.ENTITY_SNOW_GOLEM_SHEAR, var1, 1.0F, 1.0F);
      if (!this.world.isRemote()) {
         this.setPumpkinEquipped(false);
         this.entityDropItem(new мЕ(оТ.CARVED_PUMPKIN), 1.7F);
      }
   }

   public void attackEntityWithRangedAttack(ск var1, float var2) {
      Аб var3 = new Аб(this.world, this);
      double var4 = var1.getPosYEye() - 1.1F;
      double var6 = var1.getPosX() - this.getPosX();
      double var8 = var4 - var3.getPosY();
      double var10 = var1.getPosZ() - this.getPosZ();
      float var12 = УХ.sqrt(var6 * var6 + var10 * var10) * 0.2F;
      var3.shoot(var6, var8 + (double)var12, var10, 1.6F, 12.0F);
      this.playSound(фы.ENTITY_SNOW_GOLEM_SHOOT, 1.0F, 0.4F / (this.getRNG().nextFloat() * 0.4F + 0.8F));
      this.world.addEntity(var3);
   }

   @Override
   public void livingTick() {
      super.livingTick();
      if (!this.world.isRemote) {
         int var1 = УХ.floor(this.getPosX());
         int var2 = УХ.floor(this.getPosY());
         int var3 = УХ.floor(this.getPosZ());
         if (this.world.getBiome(new цМ(var1, 0, var3)).getTemperature(new цМ(var1, var2, var3)) > 1.0F) {
            this.attackEntityFrom(ЪЭ.ON_FIRE, 1.0F);
         }

         if (!this.world.getGameRules().getBoolean(вЯ.MOB_GRIEFING)) {
            return;
         }

         йщ var4 = Рщ.SNOW.getDefaultState();

         for (int var5 = 0; var5 < 4; var5++) {
            var1 = УХ.floor(this.getPosX() + (double)((float)(var5 % 2 * 2 - 1) * 0.25F));
            var2 = УХ.floor(this.getPosY());
            var3 = УХ.floor(this.getPosZ() + (double)((float)(var5 / 2 % 2 * 2 - 1) * 0.25F));
            цМ var6 = new цМ(var1, var2, var3);
            if (this.world.getBlockState(var6).isAir() && this.world.getBiome(var6).getTemperature(var6) < 0.8F && var4.isValidPosition(this.world, var6)) {
               this.world.setBlockState(var6, var4);
            }
         }
      }
   }

   public boolean isShearable() {
      return this.isAlive() && this.isPumpkinEquipped();
   }

   @Override
   protected _8 func_230254_b_(М3 var1, ф var2) {
      мЕ var3 = var1.getHeldItem(var2);
      if (var3.getItem() == оТ.SHEARS && this.isShearable()) {
         this.shear(А衣.PLAYERS);
         if (!this.world.isRemote) {
            var3.damageItem(1, var1, var1x -> var1x.sendBreakAnimation(var2));
         }

         return _8.func_233537_a_(this.world.isRemote);
      } else {
         return _8.PASS;
      }
   }

   @Override
   public Ды func_241205_ce_() {
      return new Ды(0.0, (double)(0.75F * this.getEyeHeight()), (double)(this.getWidth() * 0.4F));
   }

   @Override
   protected бВ getDeathSound() {
      return фы.ENTITY_SNOW_GOLEM_DEATH;
   }

   @Override
   protected бВ getHurtSound(ЪЭ var1) {
      return фы.ENTITY_SNOW_GOLEM_HURT;
   }

   @Override
   public void readAdditional(ЛЛ var1) {
      super.readAdditional(var1);
      if (var1.contains("Pumpkin")) {
         this.setPumpkinEquipped(var1.getBoolean("Pumpkin"));
      }
   }

   public boolean isPumpkinEquipped() {
      return ((Byte)this.dataManager.get(PUMPKIN_EQUIPPED) & 16) != 0;
   }

   public static void кг() {
      PUMPKIN_EQUIPPED = lЦ.createKey(Сф.class, КМ.BYTE);
   }

   public static 西0$西 func_234226_m_() {
      return 0Ф.func_233666_p_().createMutableAttribute(Эч.MAX_HEALTH, 4.0).createMutableAttribute(Эч.MOVEMENT_SPEED, 0.2F);
   }

   @Override
   protected float getStandingEyeHeight(衣й var1, оР var2) {
      return 1.7F;
   }

   public void setPumpkinEquipped(boolean var1) {
      byte var2 = (Byte)this.dataManager.get(PUMPKIN_EQUIPPED);
      if (var1) {
         this.dataManager.set(PUMPKIN_EQUIPPED, (byte)(var2 | 16));
      } else {
         this.dataManager.set(PUMPKIN_EQUIPPED, (byte)(var2 & -17));
      }
   }

   @Override
   public void writeAdditional(ЛЛ var1) {
      super.writeAdditional(var1);
      var1.putBoolean("Pumpkin", this.isPumpkinEquipped());
   }

   @Override
   protected бВ getAmbientSound() {
      return фы.ENTITY_SNOW_GOLEM_AMBIENT;
   }

   @Override
   protected void registerGoals() {
      this.goalSelector.addGoal(1, new иЮ(this, 1.25, 20, 10.0F));
      this.goalSelector.addGoal(2, new мэ(this, 1.0, 1.0000001E-5F));
      this.goalSelector.addGoal(3, new ЖЛ(this, М3.class, 6.0F));
      this.goalSelector.addGoal(4, new 衣э(this));
      this.targetSelector.addGoal(1, new 西Н(this, 0Ф.class, 10, true, false, var0 -> var0 instanceof Зэ));
   }

   @Override
   public boolean isWaterSensitive() {
      return true;
   }
}
