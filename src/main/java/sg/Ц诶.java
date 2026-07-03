package sg;

import com.google.common.collect.UnmodifiableIterator;

public class Ц诶 extends Е_ {
   чщ BOOST_TIME;
   Вг world;
   н8 field_234214_bx_;
   Чш TEMPTATION_ITEMS;
   float rotationYaw;
   float rotationPitch;
   lЦ dataManager;
   чщ SADDLED;
   Ря goalSelector;

   @Override
   public void notifyDataManagerChange(чщ var1) {
      if (BOOST_TIME.equals(var1) && this.world.isRemote) {
         this.field_234214_bx_.updateData();
      }

      super.notifyDataManagerChange(var1);
   }

   @Override
   public Ды func_230268_c_(ск var1) {
      弟l var2 = this.getAdjustedHorizontalFacing();
      if (var2.getAxis() == 弟l$ы.Y) {
         return super.func_230268_c_(var1);
      } else {
         int[][] var3 = юи.func_234632_a_(var2);
         цМ var4 = this.getPosition();
         цМ$Л var5 = new цМ$Л();
         UnmodifiableIterator var6 = var1.getAvailablePoses().iterator();

         while (var6.hasNext()) {
            衣й var7 = (衣й)var6.next();
            эл var8 = var1.getPoseAABB(var7);

            for (int[] var12 : var3) {
               var5.setPos(var4.getX() + var12[0], var4.getY(), var4.getZ() + var12[1]);
               double var13 = this.world.func_242403_h(var5);
               if (юи.func_234630_a_(var13)) {
                  Ды var15 = Ды.copyCenteredWithVerticalOffset(var5, var13);
                  if (юи.func_234631_a_(this.world, var1, var8.offset(var15))) {
                     var1.setPose(var7);
                     return var15;
                  }
               }
            }
         }

         return super.func_230268_c_(var1);
      }
   }

   public boolean func_230264_L__() {
      return this.isAlive() && !this.isChild();
   }

   public void func_230266_a_(А衣 var1) {
      this.field_234214_bx_.setSaddledFromBoolean(true);
      if (var1 != null) {
         this.world.playMovingSound((М3)null, this, фы.ENTITY_PIG_SADDLE, var1, 0.5F, 1.0F);
      }
   }

   @Override
   public boolean isBreedingItem(мЕ var1) {
      return TEMPTATION_ITEMS.test(var1);
   }

   @Override
   protected бВ getDeathSound() {
      return фы.ENTITY_PIG_DEATH;
   }

   @Override
   protected бВ getAmbientSound() {
      return фы.ENTITY_PIG_AMBIENT;
   }

   public float getMountedSpeed() {
      return (float)this.getAttributeValue(Эч.MOVEMENT_SPEED) * 0.225F;
   }

   public static 西0$西 func_234215_eI_() {
      return 0Ф.func_233666_p_().createMutableAttribute(Эч.MAX_HEALTH, 10.0).createMutableAttribute(Эч.MOVEMENT_SPEED, 0.25);
   }

   @Override
   public void func_241841_a(Oм var1, АР var2) {
      if (var1.getDifficulty() != яl.PEACEFUL) {
         Т2 var3 = (Т2)1Х.ZOMBIFIED_PIGLIN.create(var1);
         var3.setItemStackToSlot(м2.MAINHAND, new мЕ(оТ.GOLDEN_SWORD));
         var3.setLocationAndAngles(this.getPosX(), this.getPosY(), this.getPosZ(), this.rotationYaw, this.rotationPitch);
         var3.setNoAI(this.isAIDisabled());
         var3.setChild(this.isChild());
         if (this.hasCustomName()) {
            var3.setCustomName(this.getCustomName());
            var3.setCustomNameVisible(this.isCustomNameVisible());
         }

         var3.enablePersistence();
         var1.addEntity(var3);
         this.remove();
      } else {
         super.func_241841_a(var1, var2);
      }
   }

   @Override
   public Ды func_241205_ce_() {
      return new Ды(0.0, (double)(0.6F * this.getEyeHeight()), (double)(this.getWidth() * 0.4F));
   }

   public boolean isHorseSaddled() {
      return this.field_234214_bx_.getSaddled();
   }

   public void travelTowards(Ды var1) {
      super.travel(var1);
   }

   @Override
   protected void registerData() {
      super.registerData();
      this.dataManager.register(SADDLED, false);
      this.dataManager.register(BOOST_TIME, 0);
   }

   public Ц诶 func_241840_a(Oм var1, вЮ var2) {
      return (Ц诶)1Х.PIG.create(var1);
   }

   @Override
   public _8 func_230254_b_(М3 var1, ф var2) {
      boolean var3 = this.isBreedingItem(var1.getHeldItem(var2));
      if (!var3 && this.isHorseSaddled() && !this.isBeingRidden() && !var1.isSecondaryUseActive()) {
         if (!this.world.isRemote) {
            var1.startRiding(this);
         }

         return _8.func_233537_a_(this.world.isRemote);
      } else {
         _8 var4 = super.func_230254_b_(var1, var2);
         if (!var4.isSuccessOrConsume()) {
            мЕ var5 = var1.getHeldItem(var2);
            return var5.getItem() == оТ.SADDLE ? var5.interactWithEntity(var1, this, var2) : _8.PASS;
         } else {
            return var4;
         }
      }
   }

   @Override
   public void writeAdditional(ЛЛ var1) {
      super.writeAdditional(var1);
      this.field_234214_bx_.setSaddledToNBT(var1);
   }

   @Override
   public boolean canBeSteered() {
      ЪЮ var1 = this.getControllingPassenger();
      if (!(var1 instanceof М3)) {
         return false;
      } else {
         М3 var2 = (М3)var1;
         return var2.getHeldItemMainhand().getItem() == оТ.CARROT_ON_A_STICK || var2.getHeldItemOffhand().getItem() == оТ.CARROT_ON_A_STICK;
      }
   }

   @Override
   public void readAdditional(ЛЛ var1) {
      super.readAdditional(var1);
      this.field_234214_bx_.setSaddledFromNBT(var1);
   }

   @Override
   protected void dropInventory() {
      super.dropInventory();
      if (this.isHorseSaddled()) {
         this.entityDropItem(оТ.SADDLE);
      }
   }

   @Override
   protected void registerGoals() {
      this.goalSelector.addGoal(0, new эВ(this));
      this.goalSelector.addGoal(1, new у0(this, 1.25));
      this.goalSelector.addGoal(3, new 0У(this, 1.0));
      this.goalSelector.addGoal(4, new Эс(this, 1.2, Чш.fromItems(оТ.CARROT_ON_A_STICK), false));
      this.goalSelector.addGoal(4, new Эс(this, 1.2, false, TEMPTATION_ITEMS));
      this.goalSelector.addGoal(5, new 西Г(this, 1.1));
      this.goalSelector.addGoal(6, new мэ(this, 1.0));
      this.goalSelector.addGoal(7, new ЖЛ(this, М3.class, 6.0F));
      this.goalSelector.addGoal(8, new 衣э(this));
   }

   @Override
   public ЪЮ getControllingPassenger() {
      return this.getPassengers().isEmpty() ? null : (ЪЮ)this.getPassengers().get(0);
   }

   public Ц诶(1Х var1, Вг var2) {
      super(var1, var2);
      this.field_234214_bx_ = new н8(this.dataManager, BOOST_TIME, SADDLED);
   }

   @Override
   protected бВ getHurtSound(ЪЭ var1) {
      return фы.ENTITY_PIG_HURT;
   }

   @Override
   protected void playStepSound(цМ var1, йщ var2) {
      this.playSound(фы.ENTITY_PIG_STEP, 0.15F, 1.0F);
   }

   @Override
   public void travel(Ды var1) {
      this.ride(this, this.field_234214_bx_, var1);
   }

   public static void ыэ() {
      SADDLED = lЦ.createKey(Ц诶.class, КМ.BOOLEAN);
      BOOST_TIME = lЦ.createKey(Ц诶.class, КМ.VARINT);
      TEMPTATION_ITEMS = Чш.fromItems(оТ.CARROT, оТ.POTATO, оТ.BEETROOT);
   }

   public boolean boost() {
      return this.field_234214_bx_.boost(this.getRNG());
   }
}
