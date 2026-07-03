package sg;

import java.util.Random;
import java.util.UUID;

public class 7З extends Е_ {
   诶М navigator;
   Random rand;
   цМ hivePos;
   UUID lastHurtBy;
   int ticksWithoutNectarSinceExitingHive;
   int stayOutOfHiveCountdown;
   int numCropsGrownSincePollination;
   Вг world;
   int remainingCooldownBeforeLocatingNewHive = 0;
   int remainingCooldownBeforeLocatingNewFlower = 0;
   int ticksExisted;
   цМ savedFlowerPos = null;
   чщ DATA_FLAGS_ID;
   чщ ANGER_TIME;
   Ъ1 field_234180_bw_;
   2ф pollinateGoal;
   lЦ dataManager;
   int underWaterTicks;
   int timeSinceSting;
   float rollAmountO;
   float rollAmount;
   Ря goalSelector;
   Дг findBeehiveGoal;
   6б findFlowerGoal;
   Ря targetSelector;
   зЯ moveController;
   Лъ lookController;

   @Override
   public boolean isBreedingItem(мЕ var1) {
      return var1.getItem().isIn(П_.FLOWERS);
   }

   @Override
   protected бВ getHurtSound(ЪЭ var1) {
      return фы.ENTITY_BEE_HURT;
   }

   @Override
   protected void handleFluidJump(еъ var1) {
      this.setMotion(this.getMotion().add(0.0, 0.01, 0.0));
   }

   @Override
   public lе getCreatureAttribute() {
      return lе.ARTHROPOD;
   }

   public цМ getHivePos() {
      return this.hivePos;
   }

   @Override
   protected 诶М createNavigator(Вг var1) {
      щП var2 = new щП(this, this, var1);
      var2.setCanOpenDoors(false);
      var2.setCanSwim(false);
      var2.setCanEnterDoors(true);
      return var2;
   }

   public UUID getAngerTarget() {
      return this.lastHurtBy;
   }

   @Override
   public void writeAdditional(ЛЛ var1) {
      super.writeAdditional(var1);
      if (this.hasHive()) {
         var1.put("HivePos", ЦР.writeBlockPos(this.getHivePos()));
      }

      if (this.hasFlower()) {
         var1.put("FlowerPos", ЦР.writeBlockPos(this.getFlowerPos()));
      }

      var1.putBoolean("HasNectar", this.hasNectar());
      var1.putBoolean("HasStung", this.hasStung());
      var1.putInt("TicksSincePollination", this.ticksWithoutNectarSinceExitingHive);
      var1.putInt("CannotEnterHiveTicks", this.stayOutOfHiveCountdown);
      var1.putInt("CropsGrownSincePollination", this.numCropsGrownSincePollination);
      this.writeAngerNBT(var1);
   }

   @Override
   public Ды func_241205_ce_() {
      return new Ды(0.0, (double)(0.5F * this.getEyeHeight()), (double)(this.getWidth() * 0.2F));
   }

   @Override
   public void livingTick() {
      super.livingTick();
      if (!this.world.isRemote) {
         if (this.stayOutOfHiveCountdown > 0) {
            this.stayOutOfHiveCountdown--;
         }

         if (this.remainingCooldownBeforeLocatingNewHive > 0) {
            this.remainingCooldownBeforeLocatingNewHive--;
         }

         if (this.remainingCooldownBeforeLocatingNewFlower > 0) {
            this.remainingCooldownBeforeLocatingNewFlower--;
         }

         boolean var1 = this.func_233678_J__() && !this.hasStung() && this.getAttackTarget() != null && this.getAttackTarget().getDistanceSq(this) < 4.0;
         this.setNearTarget(var1);
         if (this.ticksExisted % 20 == 0 && !this.isHiveValid()) {
            this.hivePos = null;
         }
      }
   }

   private boolean isFlowers(цМ var1) {
      return this.world.isBlockPresent(var1) && this.world.getBlockState(var1).getBlock().isIn(Еи.FLOWERS);
   }

   @Override
   protected boolean makeFlySound() {
      return true;
   }

   public цМ getFlowerPos() {
      return this.savedFlowerPos;
   }

   public static void бЖ() {
      DATA_FLAGS_ID = lЦ.createKey(7З.class, КМ.BYTE);
      ANGER_TIME = lЦ.createKey(7З.class, КМ.VARINT);
      field_234180_bw_ = БЧ.convertRange(20, 39);
   }

   public boolean hasHive() {
      return this.hivePos != null;
   }

   private void setHasNectar(boolean var1) {
      if (var1) {
         this.resetTicksWithoutNectar();
      }

      this.setBeeFlag(8, var1);
   }

   public void onHoneyDelivered() {
      this.setHasNectar(false);
      this.resetCropCounter();
   }

   public boolean hasStung() {
      return this.getBeeFlag(4);
   }

   private boolean canEnterHive() {
      if (this.stayOutOfHiveCountdown <= 0 && !this.pollinateGoal.isRunning() && !this.hasStung() && this.getAttackTarget() == null) {
         boolean var1 = this.failedPollinatingTooLong() || this.world.isRaining() || this.world.isNightTime() || this.hasNectar();
         return var1 && !this.isHiveNearFire();
      } else {
         return false;
      }
   }

   public void setAngerTime(int var1) {
      this.dataManager.set(ANGER_TIME, var1);
   }

   @Override
   protected void updateAITasks() {
      boolean var1 = this.hasStung();
      if (this.isInWaterOrBubbleColumn()) {
         this.underWaterTicks++;
      } else {
         this.underWaterTicks = 0;
      }

      if (this.underWaterTicks > 20) {
         this.attackEntityFrom(ЪЭ.DROWN, 1.0F);
      }

      if (var1) {
         this.timeSinceSting++;
         if (this.timeSinceSting % 5 == 0 && this.rand.nextInt(УХ.clamp(1200 - this.timeSinceSting, 1, 1200)) == 0) {
            this.attackEntityFrom(ЪЭ.GENERIC, this.getHealth());
         }
      }

      if (!this.hasNectar()) {
         this.ticksWithoutNectarSinceExitingHive++;
      }

      if (!this.world.isRemote) {
         this.func_241359_a_((Oм)this.world, false);
      }
   }

   @Override
   public boolean attackEntityFrom(ЪЭ var1, float var2) {
      if (this.isInvulnerableTo(var1)) {
         return false;
      } else {
         ЪЮ var3 = var1.getTrueSource();
         if (!this.world.isRemote) {
            this.pollinateGoal.cancel();
         }

         return super.attackEntityFrom(var1, var2);
      }
   }

   @Override
   protected void registerData() {
      super.registerData();
      this.dataManager.register(DATA_FLAGS_ID, (byte)0);
      this.dataManager.register(ANGER_TIME, 0);
   }

   private boolean isWithinDistance(цМ var1, int var2) {
      return var1.withinDistance(this.getPosition(), (double)var2);
   }

   private void setNearTarget(boolean var1) {
      this.setBeeFlag(2, var1);
   }

   @Override
   protected void sendDebugPackets() {
      super.sendDebugPackets();
      Э9.func_229749_a_(this);
   }

   private void setHasStung(boolean var1) {
      this.setBeeFlag(4, var1);
   }

   @Override
   protected void updateFallState(double var1, boolean var3, йщ var4, цМ var5) {
   }

   public float getBodyPitch(float var1) {
      return УХ.lerp(var1, this.rollAmountO, this.rollAmount);
   }

   private void startMovingTo(цМ var1) {
      Ды var2 = Ды.copyCenteredHorizontally(var1);
      byte var3 = 0;
      цМ var4 = this.getPosition();
      int var5 = (int)var2.y - var4.getY();
      if (var5 > 2) {
         var3 = 4;
      } else if (var5 < -2) {
         var3 = -4;
      }

      int var6 = 6;
      int var7 = 8;
      int var8 = var4.manhattanDistance(var1);
      if (var8 < 15) {
         var6 = var8 / 2;
         var7 = var8 / 2;
      }

      Ды var9 = е7.func_226344_b_(this, var6, var7, var3, var2, (float) (Math.PI / 10));
      if (var9 != null) {
         this.navigator.setRangeMultiplier(0.5F);
         this.navigator.tryMoveToXYZ(var9.x, var9.y, var9.z, 1.0);
      }
   }

   private boolean doesHiveHaveSpace(цМ var1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.StackOverflowError
      //   at java.base/java.util.concurrent.ConcurrentHashMap.computeIfAbsent(ConcurrentHashMap.java:1721)
      //   at org.jetbrains.java.decompiler.struct.StructContext.getClass(StructContext.java:77)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:282)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:292)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield sg/7З.world Lsg/Вг;
      // 04: aload 1
      // 05: invokevirtual sg/Вг.getTileEntity (Lsg/цМ;)Lsg/ев;
      // 08: astore 2
      // 09: aload 2
      // 0a: instanceof sg/Еф
      // 0d: ifeq 20
      // 10: aload 2
      // 11: checkcast sg/Еф
      // 14: invokevirtual sg/Еф.isFullOfBees ()Z
      // 17: ifne 1e
      // 1a: bipush 1
      // 1b: goto 1f
      // 1e: bipush 0
      // 1f: ireturn
      // 20: bipush 0
      // 21: ireturn
   }

   private boolean isHiveNearFire() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.StackOverflowError
      //   at java.base/java.util.concurrent.ConcurrentHashMap.computeIfAbsent(ConcurrentHashMap.java:1721)
      //   at org.jetbrains.java.decompiler.struct.StructContext.getClass(StructContext.java:77)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:282)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:292)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield sg/7З.hivePos Lsg/цМ;
      // 04: ifnonnull 09
      // 07: bipush 0
      // 08: ireturn
      // 09: aload 0
      // 0a: getfield sg/7З.world Lsg/Вг;
      // 0d: aload 0
      // 0e: getfield sg/7З.hivePos Lsg/цМ;
      // 11: invokevirtual sg/Вг.getTileEntity (Lsg/цМ;)Lsg/ев;
      // 14: astore 1
      // 15: aload 1
      // 16: instanceof sg/Еф
      // 19: ifeq 2a
      // 1c: aload 1
      // 1d: checkcast sg/Еф
      // 20: invokevirtual sg/Еф.isNearFire ()Z
      // 23: ifeq 2a
      // 26: bipush 1
      // 27: goto 2b
      // 2a: bipush 0
      // 2b: ireturn
   }

   @Override
   public void tick() {
      super.tick();
      if (this.hasNectar() && this.getCropsGrownSincePollination() < 10 && this.rand.nextFloat() < 0.05F) {
         for (int var1 = 0; var1 < this.rand.nextInt(2) + 1; var1++) {
            this.addParticle(
               this.world,
               this.getPosX() - 0.3F,
               this.getPosX() + 0.3F,
               this.getPosZ() - 0.3F,
               this.getPosZ() + 0.3F,
               this.getPosYHeight(0.5),
               ъН.FALLING_NECTAR
            );
         }
      }

      this.updateBodyPitch();
   }

   @Override
   public float getBlockPathWeight(цМ var1, да var2) {
      return var2.getBlockState(var1).isAir() ? 10.0F : 0.0F;
   }

   private boolean failedPollinatingTooLong() {
      return this.ticksWithoutNectarSinceExitingHive > 3600;
   }

   public boolean hasFlower() {
      return this.savedFlowerPos != null;
   }

   @Override
   protected бВ getDeathSound() {
      return фы.ENTITY_BEE_DEATH;
   }

   public static 西0$西 func_234182_eX_() {
      return 0Ф.func_233666_p_()
         .createMutableAttribute(Эч.MAX_HEALTH, 10.0)
         .createMutableAttribute(Эч.FLYING_SPEED, 0.6F)
         .createMutableAttribute(Эч.MOVEMENT_SPEED, 0.3F)
         .createMutableAttribute(Эч.ATTACK_DAMAGE, 2.0)
         .createMutableAttribute(Эч.FOLLOW_RANGE, 48.0);
   }

   private void setBeeFlag(int var1, boolean var2) {
      if (var2) {
         this.dataManager.set(DATA_FLAGS_ID, (byte)((Byte)this.dataManager.get(DATA_FLAGS_ID) | var1));
      } else {
         this.dataManager.set(DATA_FLAGS_ID, (byte)((Byte)this.dataManager.get(DATA_FLAGS_ID) & ~var1));
      }
   }

   public void setFlowerPos(цМ var1) {
      this.savedFlowerPos = var1;
   }

   @Override
   protected void playStepSound(цМ var1, йщ var2) {
   }

   private boolean isTooFar(цМ var1) {
      return !this.isWithinDistance(var1, 32);
   }

   private boolean isNearTarget() {
      return this.getBeeFlag(2);
   }

   @Override
   public boolean attackEntityAsMob(ЪЮ var1) {
      boolean var2 = var1.attackEntityFrom(ЪЭ.causeBeeStingDamage(this), (float)((int)this.getAttributeValue(Эч.ATTACK_DAMAGE)));
      if (var2) {
         this.applyEnchantments(this, var1);
         if (var1 instanceof ск) {
            ((ск)var1).setBeeStingCount(((ск)var1).getBeeStingCount() + 1);
            byte var3 = 0;
            if (this.world.getDifficulty() == яl.NORMAL) {
               var3 = 10;
            } else if (this.world.getDifficulty() == яl.HARD) {
               var3 = 18;
            }

            if (var3 > 0) {
               ((ск)var1).addPotionEffect(new хЛ(кЕ.POISON, var3 * 20, 0));
            }
         }

         this.setHasStung(true);
         this.func_241356_K__();
         this.playSound(фы.ENTITY_BEE_STING, 1.0F, 1.0F);
      }

      return var2;
   }

   @Override
   public boolean onLivingFall(float var1, float var2) {
      return false;
   }

   @Override
   protected float getSoundVolume() {
      return 0.4F;
   }

   public void func_230258_H__() {
      this.setAngerTime(field_234180_bw_.getRandomWithinRange(this.rand));
   }

   public void resetTicksWithoutNectar() {
      this.ticksWithoutNectarSinceExitingHive = 0;
   }

   private void addCropCounter() {
      this.numCropsGrownSincePollination++;
   }

   @Override
   protected бВ getAmbientSound() {
      return null;
   }

   private boolean getBeeFlag(int var1) {
      return ((Byte)this.dataManager.get(DATA_FLAGS_ID) & var1) != 0;
   }

   @Override
   protected void registerGoals() {
      this.goalSelector.addGoal(0, new Фс(this, this, 1.4F, true));
      this.goalSelector.addGoal(1, new 4й(this));
      this.goalSelector.addGoal(2, new 0У(this, 1.0));
      this.goalSelector.addGoal(3, new Эс(this, 1.25, Чш.fromTag(П_.FLOWERS), false));
      this.pollinateGoal = new 2ф(this);
      this.goalSelector.addGoal(4, this.pollinateGoal);
      this.goalSelector.addGoal(5, new 西Г(this, 1.25));
      this.goalSelector.addGoal(5, new _ъ(this));
      this.findBeehiveGoal = new Дг(this);
      this.goalSelector.addGoal(5, this.findBeehiveGoal);
      this.findFlowerGoal = new 6б(this);
      this.goalSelector.addGoal(6, this.findFlowerGoal);
      this.goalSelector.addGoal(7, new 1诶(this));
      this.goalSelector.addGoal(8, new lд(this));
      this.goalSelector.addGoal(9, new эВ(this));
      this.targetSelector.addGoal(1, new 5Е(this, this).setCallsForHelp(new Class[0]));
      this.targetSelector.addGoal(2, new ЮД(this));
      this.targetSelector.addGoal(3, new Аш(this, true));
   }

   public _З/* $VF was: 7З*/(1Х var1, Вг var2) {
      super(var1, var2);
      this.hivePos = null;
      this.moveController = new де(this, 20, true);
      this.lookController = new ф必(this, this);
      this.setPathPriority(lМ.DANGER_FIRE, -1.0F);
      this.setPathPriority(lМ.WATER, -1.0F);
      this.setPathPriority(lМ.WATER_BORDER, 16.0F);
      this.setPathPriority(lМ.COCOA, -1.0F);
      this.setPathPriority(lМ.FENCE, -1.0F);
   }

   @Override
   public void readAdditional(ЛЛ var1) {
      this.hivePos = null;
      if (var1.contains("HivePos")) {
         this.hivePos = ЦР.readBlockPos(var1.getCompound("HivePos"));
      }

      this.savedFlowerPos = null;
      if (var1.contains("FlowerPos")) {
         this.savedFlowerPos = ЦР.readBlockPos(var1.getCompound("FlowerPos"));
      }

      super.readAdditional(var1);
      this.setHasNectar(var1.getBoolean("HasNectar"));
      this.setHasStung(var1.getBoolean("HasStung"));
      this.ticksWithoutNectarSinceExitingHive = var1.getInt("TicksSincePollination");
      this.stayOutOfHiveCountdown = var1.getInt("CannotEnterHiveTicks");
      this.numCropsGrownSincePollination = var1.getInt("CropsGrownSincePollination");
      this.readAngerNBT((Oм)this.world, var1);
   }

   private int getCropsGrownSincePollination() {
      return this.numCropsGrownSincePollination;
   }

   public void setAngerTarget(UUID var1) {
      this.lastHurtBy = var1;
   }

   public 7З func_241840_a(Oм var1, вЮ var2) {
      return (7З)1Х.BEE.create(var1);
   }

   @Override
   protected float getStandingEyeHeight(衣й var1, оР var2) {
      return this.isChild() ? var2.height * 0.5F : var2.height * 0.5F;
   }

   private void updateBodyPitch() {
      this.rollAmountO = this.rollAmount;
      if (this.isNearTarget()) {
         this.rollAmount = Math.min(1.0F, this.rollAmount + 0.2F);
      } else {
         this.rollAmount = Math.max(0.0F, this.rollAmount - 0.24F);
      }
   }

   public int getAngerTime() {
      return (Integer)this.dataManager.get(ANGER_TIME);
   }

   public void setStayOutOfHiveCountdown(int var1) {
      this.stayOutOfHiveCountdown = var1;
   }

   private void resetCropCounter() {
      this.numCropsGrownSincePollination = 0;
   }

   private void addParticle(Вг var1, double var2, double var4, double var6, double var8, double var10, Х5 var12) {
      var1.addParticle(var12, УХ.lerp(var1.rand.nextDouble(), var2, var4), var10, УХ.lerp(var1.rand.nextDouble(), var6, var8), 0.0, 0.0, 0.0);
   }

   private boolean isHiveValid() {
      if (!this.hasHive()) {
         return false;
      } else {
         ев var1 = this.world.getTileEntity(this.hivePos);
         return var1 != null && var1.getType() == ЮЮ.BEEHIVE;
      }
   }

   public boolean hasNectar() {
      return this.getBeeFlag(8);
   }
}
