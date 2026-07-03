package sg;

import java.util.Random;

public class Щг extends 衣0 {
   lЦ dataManager;
   чщ DATA_STRENGTH_ID;
   Щг caravanHead;
   Щг caravanTail;
   чщ DATA_COLOR_ID;
   чщ DATA_VARIANT_ID;
   Вг world;
   ыO horseChest;
   Чш field_234243_bC_;
   Ря goalSelector;
   Ря targetSelector;
   Random rand;
   boolean didSpit;
   float renderYawOffset;
   int ticksExisted;

   private void setStrength(int var1) {
      this.dataManager.set(DATA_STRENGTH_ID, Math.max(1, Math.min(5, var1)));
   }

   public void joinCaravan(Щг var1) {
      this.caravanHead = var1;
      this.caravanHead.caravanTail = this;
   }

   @Override
   public boolean canMateWith(Е_ var1) {
      return var1 != this && var1 instanceof Щг && this.canMate() && ((Щг)var1).canMate();
   }

   @Override
   protected int getInventorySize() {
      return this.hasChest() ? 2 + 3 * this.getInventoryColumns() : super.getInventorySize();
   }

   @Override
   protected void registerData() {
      super.registerData();
      this.dataManager.register(DATA_STRENGTH_ID, 0);
      this.dataManager.register(DATA_COLOR_ID, -1);
      this.dataManager.register(DATA_VARIANT_ID, 0);
   }

   @Override
   protected boolean isMovementBlocked() {
      return this.getShouldBeDead() || this.isEatingHaystack();
   }

   @Override
   public Ды func_241205_ce_() {
      return new Ды(0.0, 0.75 * (double)this.getEyeHeight(), (double)this.getWidth() * 0.5);
   }

   @Override
   protected void func_230275_fc_() {
      if (!this.world.isRemote) {
         super.func_230275_fc_();
         this.setColor(getCarpetColor(this.horseChest.getStackInSlot(1)));
      }
   }

   @Override
   protected бВ getHurtSound(ЪЭ var1) {
      return фы.ENTITY_LLAMA_HURT;
   }

   @Override
   public boolean func_230276_fq_() {
      return true;
   }

   @Override
   public boolean isBreedingItem(мЕ var1) {
      return field_234243_bC_.test(var1);
   }

   public int getStrength() {
      return (Integer)this.dataManager.get(DATA_STRENGTH_ID);
   }

   public void setVariant(int var1) {
      this.dataManager.set(DATA_VARIANT_ID, var1);
   }

   public лЗ getColor() {
      int var1 = (Integer)this.dataManager.get(DATA_COLOR_ID);
      return var1 == -1 ? null : лЗ.byId(var1);
   }

   @Override
   public void readAdditional(ЛЛ var1) {
      this.setStrength(var1.getInt("Strength"));
      super.readAdditional(var1);
      this.setVariant(var1.getInt("Variant"));
      if (var1.contains("DecorItem", 10)) {
         this.horseChest.setInventorySlotContents(1, мЕ.read(var1.getCompound("DecorItem")));
      }

      this.func_230275_fc_();
   }

   @Override
   protected бВ func_230274_fe_() {
      return фы.ENTITY_LLAMA_EAT;
   }

   @Override
   protected void playStepSound(цМ var1, йщ var2) {
      this.playSound(фы.ENTITY_LLAMA_STEP, 0.15F, 1.0F);
   }

   @Override
   protected void registerGoals() {
      this.goalSelector.addGoal(0, new эВ(this));
      this.goalSelector.addGoal(1, new 9М(this, 1.2));
      this.goalSelector.addGoal(2, new 诶я(this, 2.1F));
      this.goalSelector.addGoal(3, new иЮ(this, 1.25, 40, 20.0F));
      this.goalSelector.addGoal(3, new у0(this, 1.2));
      this.goalSelector.addGoal(4, new 0У(this, 1.0));
      this.goalSelector.addGoal(5, new 西Г(this, 1.0));
      this.goalSelector.addGoal(6, new мэ(this, 0.7));
      this.goalSelector.addGoal(7, new ЖЛ(this, М3.class, 6.0F));
      this.goalSelector.addGoal(8, new 衣э(this));
      this.targetSelector.addGoal(1, new Мз(this));
      this.targetSelector.addGoal(2, new х衣(this));
   }

   private void setRandomStrength() {
      int var1 = this.rand.nextFloat() < 0.04F ? 5 : 3;
      this.setStrength(1 + this.rand.nextInt(var1));
   }

   @Override
   protected double followLeashSpeed() {
      return 2.0;
   }

   public boolean hasCaravanTrail() {
      return this.caravanTail != null;
   }

   @Override
   protected boolean handleEating(М3 var1, мЕ var2) {
      byte var3 = 0;
      byte var4 = 0;
      float var5 = 0.0F;
      boolean var6 = false;
      ф9 var7 = var2.getItem();
      if (var7 == оТ.WHEAT) {
         var3 = 10;
         var4 = 3;
         var5 = 2.0F;
      } else if (var7 == Рщ.HAY_BLOCK.asItem()) {
         var3 = 90;
         var4 = 6;
         var5 = 10.0F;
         if (this.isTame() && this.getGrowingAge() == 0 && this.canFallInLove()) {
            var6 = true;
            this.setInLove(var1);
         }
      }

      if (this.getHealth() < this.getMaxHealth() && var5 > 0.0F) {
         this.heal(var5);
         var6 = true;
      }

      if (this.isChild() && var3 > 0) {
         this.world.addParticle(ъН.HAPPY_VILLAGER, this.getPosXRandom(1.0), this.getPosYRandom() + 0.5, this.getPosZRandom(1.0), 0.0, 0.0, 0.0);
         if (!this.world.isRemote) {
            this.addGrowth(var3);
         }

         var6 = true;
      }

      if (var4 > 0 && (var6 || !this.isTame()) && this.getTemper() < this.getMaxTemper()) {
         var6 = true;
         if (!this.world.isRemote) {
            this.increaseTemper(var4);
         }
      }

      if (var6 && !this.isSilent()) {
         бВ var8 = this.func_230274_fe_();
         if (var8 != null) {
            this.world
               .playSound(
                  (М3)null,
                  this.getPosX(),
                  this.getPosY(),
                  this.getPosZ(),
                  this.func_230274_fe_(),
                  this.getSoundCategory(),
                  1.0F,
                  1.0F + (this.rand.nextFloat() - this.rand.nextFloat()) * 0.2F
               );
         }
      }

      return var6;
   }

   @Override
   protected бВ getAmbientSound() {
      return фы.ENTITY_LLAMA_AMBIENT;
   }

   public static 西0$西 func_234244_fu_() {
      return func_234234_eJ_().createMutableAttribute(Эч.FOLLOW_RANGE, 40.0);
   }

   public int getVariant() {
      return УХ.clamp((Integer)this.dataManager.get(DATA_VARIANT_ID), 0, 3);
   }

   @Override
   public int getMaxTemper() {
      return 30;
   }

   @Override
   protected бВ getAngrySound() {
      return фы.ENTITY_LLAMA_ANGRY;
   }

   public boolean inCaravan() {
      return this.caravanHead != null;
   }

   public Щг func_241840_a(Oм var1, вЮ var2) {
      Щг var3 = this.createChild();
      this.setOffspringAttributes(var2, var3);
      Щг var4 = (Щг)var2;
      int var5 = this.rand.nextInt(Math.max(this.getStrength(), var4.getStrength())) + 1;
      if (this.rand.nextFloat() < 0.03F) {
         var5++;
      }

      var3.setStrength(var5);
      var3.setVariant(this.rand.nextBoolean() ? this.getVariant() : var4.getVariant());
      return var3;
   }

   public boolean isTraderLlama() {
      return false;
   }

   private static лЗ getCarpetColor(мЕ var0) {
      Лм var1 = Лм.getBlockFromItem(var0.getItem());
      return var1 instanceof кЙ ? ((кЙ)var1).getColor() : null;
   }

   @Override
   public void makeMad() {
      бВ var1 = this.getAngrySound();
      if (var1 != null) {
         this.playSound(var1, this.getSoundVolume(), this.getSoundPitch());
      }
   }

   private void setDidSpit(boolean var1) {
      this.didSpit = var1;
   }

   @Override
   public void updatePassenger(ЪЮ var1) {
      if (this.isPassenger(var1)) {
         float var2 = УХ.cos(this.renderYawOffset * (float) (Math.PI / 180.0));
         float var3 = УХ.sin(this.renderYawOffset * (float) (Math.PI / 180.0));
         float var4 = 0.3F;
         var1.setPosition(
            this.getPosX() + (double)(0.3F * var3), this.getPosY() + this.getMountedYOffset() + var1.getYOffset(), this.getPosZ() - (double)(0.3F * var2)
         );
      }
   }

   public void attackEntityWithRangedAttack(ск var1, float var2) {
      this.spit(var1);
   }

   @Override
   protected void playChestEquipSound() {
      this.playSound(фы.ENTITY_LLAMA_CHEST, 1.0F, (this.rand.nextFloat() - this.rand.nextFloat()) * 0.2F + 1.0F);
   }

   @Override
   public boolean canEatGrass() {
      return false;
   }

   @Override
   public boolean isArmor(мЕ var1) {
      ф9 var2 = var1.getItem();
      return П_.CARPETS.contains(var2);
   }

   @Override
   public void writeAdditional(ЛЛ var1) {
      super.writeAdditional(var1);
      var1.putInt("Variant", this.getVariant());
      var1.putInt("Strength", this.getStrength());
      if (!this.horseChest.getStackInSlot(1).isEmpty()) {
         var1.put("DecorItem", this.horseChest.getStackInSlot(1).write(new ЛЛ()));
      }
   }

   @Override
   public int getInventoryColumns() {
      return this.getStrength();
   }

   @Override
   protected бВ getDeathSound() {
      return фы.ENTITY_LLAMA_DEATH;
   }

   protected Щг createChild() {
      return (Щг)1Х.LLAMA.create(this.world);
   }

   public Щг getCaravanHead() {
      return this.caravanHead;
   }

   @Override
   public boolean canBeSteered() {
      return false;
   }

   private void spit(ск var1) {
      П2 var2 = new П2(this.world, this);
      double var3 = var1.getPosX() - this.getPosX();
      double var5 = var1.getPosYHeight(0.3333333333333333) - var2.getPosY();
      double var7 = var1.getPosZ() - this.getPosZ();
      float var9 = УХ.sqrt(var3 * var3 + var7 * var7) * 0.2F;
      var2.shoot(var3, var5 + (double)var9, var7, 1.5F, 10.0F);
      if (!this.isSilent()) {
         this.world
            .playSound(
               (М3)null,
               this.getPosX(),
               this.getPosY(),
               this.getPosZ(),
               фы.ENTITY_LLAMA_SPIT,
               this.getSoundCategory(),
               1.0F,
               1.0F + (this.rand.nextFloat() - this.rand.nextFloat()) * 0.2F
            );
      }

      this.world.addEntity(var2);
      this.didSpit = true;
   }

   public void leaveCaravan() {
      if (this.caravanHead != null) {
         this.caravanHead.caravanTail = null;
      }

      this.caravanHead = null;
   }

   @Override
   protected void followMother() {
      if (!this.inCaravan() && this.isChild()) {
         super.followMother();
      }
   }

   private void setColor(лЗ var1) {
      this.dataManager.set(DATA_COLOR_ID, var1 == null ? -1 : var1.getId());
   }

   @Override
   public double getMountedYOffset() {
      return (double)this.getHeight() * 0.67;
   }

   public Щг(1Х var1, Вг var2) {
      super(var1, var2);
   }

   @Override
   public бс onInitialSpawn(э必 var1, жД var2, Ар var3, бс var4, ЛЛ var5) {
      this.setRandomStrength();
      int var6;
      if (var4 instanceof бр) {
         var6 = ((бр)var4).variant;
      } else {
         var6 = this.rand.nextInt(4);
         var4 = new бр(var6);
      }

      this.setVariant(var6);
      return super.onInitialSpawn(var1, var2, var3, (бс)var4, var5);
   }

   @Override
   public boolean func_230264_L__() {
      return false;
   }

   @Override
   public void onInventoryChanged(ЬЕ var1) {
      лЗ var2 = this.getColor();
      super.onInventoryChanged(var1);
      лЗ var3 = this.getColor();
      if (this.ticksExisted > 20 && var3 != null && var3 != var2) {
         this.playSound(фы.ENTITY_LLAMA_SWAG, 0.5F, 1.0F);
      }
   }

   public static void рЧ() {
      field_234243_bC_ = Чш.fromItems(оТ.WHEAT, Рщ.HAY_BLOCK.asItem());
      DATA_STRENGTH_ID = lЦ.createKey(Щг.class, КМ.VARINT);
      DATA_COLOR_ID = lЦ.createKey(Щг.class, КМ.VARINT);
      DATA_VARIANT_ID = lЦ.createKey(Щг.class, КМ.VARINT);
   }

   @Override
   public boolean onLivingFall(float var1, float var2) {
      int var3 = this.calculateFallDamage(var1, var2);
      if (var3 <= 0) {
         return false;
      } else {
         if (var1 >= 6.0F) {
            this.attackEntityFrom(ЪЭ.FALL, (float)var3);
            if (this.isBeingRidden()) {
               for (ЪЮ var5 : this.getRecursivePassengers()) {
                  var5.attackEntityFrom(ЪЭ.FALL, (float)var3);
               }
            }
         }

         this.playFallSound();
         return true;
      }
   }

   @Override
   public boolean func_230277_fr_() {
      return !this.horseChest.getStackInSlot(1).isEmpty();
   }
}
