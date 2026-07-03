package catlavan.module.combat;

import catlavan.config.AbstractModuleSetting;
import catlavan.config.BooleanSetting;
import catlavan.config.FloatSliderSetting;
import catlavan.event.Event;
import catlavan.module.Module;
import catlavan.network.PlayerMovePacket;
import catlavan.util.BiConsumerImpl;
import catlavan.util.InventoryUtil;
import catlavan.util.McContextHolder;
import catlavan.util.MovementUtil;
import catlavan.util.SoundUtil;
import catlavan.util.Timer;
import java.util.List;
import sg.Ды;
import sg.ММ;
import sg.Сщ;
import sg.УХ;
import sg.ЪЮ;
import sg.жм;
import sg.мЕ;
import sg.мъ;
import sg.оТ;
import sg.ск;
import sg.ф;
import sg.ф9;
import sg.цМ;
import sg.чЛ;
import sg.ъй;
import sg.弟诶;
import sg.衣х;
import sg.西ж;

public class PearlAimModule extends Module implements McContextHolder {
   long field_J;
   static long targetUpdateInterval = 70L;
   Ды targetPos;
   弟诶 currentTarget;
   static 西ж mc;
   boolean isAiming;
   衣х aimAngles;
   long field_J2;
   Timer rotationManager;
   ЪЮ targetEntity;
   long targetLockTime;
   float yawOffset;
   double heightThreshold;
   float pitchHighUp;
   float pitchHighNormal;
   double distanceFarThreshold;
   float pitchFarMin;
   float pitchNearMin;
   float pitchUpMin;
   double distanceFarThreshold2;
   float stepFar;
   float stepNear;
   double distanceFarThreshold3;
   float yawRangeFar;
   float yawRangeNear;
   float pitchUpHigh;
   double distThresholdSweep;
   float yawStepCoarseUp;
   float yawStepCoarseNormal;
   double distThresholdCoarse;
   double maxDistCoarse;
   double maxDistNear;
   double maxDistUp;
   float clampMinA;
   float clampMaxA;
   float clampMinB;
   float clampMaxB;
   float pitchSweepStart;
   float pitchSweepEnd;
   double maxDistMultiplier;
   float clampMinC;
   float clampMaxC;
   float yawStepFinal;
   float pitchFinalMin;
   double maxDistFinalUp;
   double maxDistFinalNormal;
   float clampMinD;
   float clampMaxD;
   static double simDragFactor = 130.0;
   static double simGravity = Double.MAX_VALUE;
   FloatSliderSetting minDistanceSetting;
   BooleanSetting onlyWithTargetSetting;
   long throwCooldown;
   double maxThrowDistance;
   double closeLandDistThreshold;
   double landDistNear;
   double landDistFar;
   double pearlVelocity;
   static String MODE_RU = "Только за таргетом";
   static String MODE_ONLY_WITH_TARGET = "Only with target";
   static String LABEL_MIN_DIST = "Мин дистанция";
   static float minDistDefault = 10.0F;
   static float minDistMin = 8.0F;
   static float minDistMax = 32.0F;
   long lastThrowTime;
   float yawOffset2;
   double heightThreshold2;
   float pitchStartUp;
   float pitchStartNormal;
   double distThreshold2Far;
   float pitchMinFar2;
   float pitchMinNear2;
   float pitchMinUp2;
   double distThreshold2Far2;
   float yawStep2;
   float yawStepNormal2;
   float yawStepUp2;
   int bestTicksMin;
   double bestDistMin;
   double maxDistUp2;
   double maxDistNormal2;
   int bestTicksThreshold;
   float pitchClampMin;
   float pitchClampMax;
   double simDragFactor2;
   double simGravity2;
   double simDragFactor3;
   double simStep;
   double simDragFactor4;
   double simGravity3;
   static long throwCooldownMs = 2000L;
   double heightThresholdBlock;
   double distFarThresholdBlock;
   double maxDistClose;
   double maxDistCloseFar;
   double maxDistCloseUp;
   double maxDistBlockedFar;
   double maxDistBlockedClose;
   String FUNTIME_MODE;
   String SPOOKY_MODE;
   double pearlDrag;
   double pearlGravity;
   double simDrag2;
   double simGrav2;

   private void updateTargetPos() {
      long var1 = System.currentTimeMillis();
      if (var1 - this.field_J >= targetUpdateInterval) {
         this.field_J = var1;
         this.targetPos = null;
         this.currentTarget = this.method6592();
         if (this.currentTarget != null && this.currentTarget.isAlive()) {
            this.targetPos = this.method600(this.currentTarget);
            if (this.targetPos != null) {
               цМ var3 = new цМ(this.targetPos);
               if (mc.world.getBlockState(var3.down()).getCollisionShape(mc.world, var3.down()).isEmpty()
                  && mc.world.getBlockState(var3.down(2)).getCollisionShape(mc.world, var3.down(2)).isEmpty()) {
                  this.targetPos = null;
               }
            }
         }
      }
   }

   @Override
   public void onDisable() {
      this.isAiming = false;
      this.currentTarget = null;
      this.targetPos = null;
      this.aimAngles = null;
      this.field_J2 = 0L;
      this.rotationManager.reset();
      this.targetEntity = null;
      this.targetLockTime = 0L;
      super.onDisable();
   }

   private float[] calcAimAnglesCoarse(Ды var1) {
      Ды var2 = mc.player.getEyePosition(1.0F);
      double var3 = var1.x - var2.x;
      double var5 = var1.z - var2.z;
      float var7 = (float)Math.toDegrees(Math.atan2(var5, var3)) - yawOffset;
      double var8 = var2.distanceTo(var1);
      double var10 = var1.y - var2.y;
      boolean var12 = var10 > heightThreshold;
      float var13 = var12 ? pitchHighUp : pitchHighNormal;
      float var14 = var8 > distanceFarThreshold ? pitchFarMin : pitchNearMin;
      if (var12) {
         var14 = pitchUpMin;
      }

      float var15 = var8 > distanceFarThreshold2 ? stepFar : stepNear;
      if (var12) {
         var15 = 1.0F;
      }

      float var16 = var8 > distanceFarThreshold3 ? yawRangeFar : yawRangeNear;
      if (var12) {
         var16 = pitchUpHigh;
      }

      float var17 = var8 > distThresholdSweep ? yawStepCoarseUp : yawStepCoarseNormal;
      if (var12) {
         var17 = 2.0F;
      }

      double var18 = var8 > distThresholdCoarse ? maxDistCoarse : maxDistNear;
      if (var12) {
         var18 = maxDistUp;
      }

      for (float var20 = var13; var20 >= var14; var20 -= var15) {
         Ды var21 = this.method805(var7, var20);
         if (var21 != null) {
            double var22 = var1.distanceTo(var21);
            if (var22 <= var18) {
               return new float[]{var7, УХ.clamp(var20, clampMinA, clampMaxA)};
            }
         }
      }

      for (float var28 = -var16; var28 <= var16; var28 += var17) {
         if (var28 != 0.0F) {
            float var31 = var7 + var28;

            for (float var34 = var13; var34 >= var14; var34 -= var15) {
               Ды var23 = this.method805(var31, var34);
               if (var23 != null) {
                  double var24 = var1.distanceTo(var23);
                  if (var24 <= var18) {
                     return new float[]{var31, УХ.clamp(var34, clampMinB, clampMaxB)};
                  }
               }
            }
         }
      }

      if (var12) {
         for (float var29 = pitchSweepStart; var29 >= pitchSweepEnd; var29 -= yawStepFinal) {
            for (float var32 = -var16; var32 <= var16; var32 += var17) {
               float var35 = var7 + var32;
               Ды var37 = this.method805(var35, var29);
               if (var37 != null) {
                  double var39 = var1.distanceTo(var37);
                  if (var39 <= var18 * maxDistMultiplier) {
                     return new float[]{var35, УХ.clamp(var29, clampMinC, clampMaxC)};
                  }
               }
            }
         }
      }

      for (float var30 = var13; var30 >= pitchFinalMin; var30 -= 2.0F) {
         for (float var33 = -var16; var33 <= var16; var33 += var17 * 2.0F) {
            float var36 = var7 + var33;
            Ды var38 = this.method805(var36, var30);
            if (var38 != null) {
               double var40 = var1.distanceTo(var38);
               double var26 = var12 ? maxDistFinalUp : maxDistFinalNormal;
               if (var40 <= var26) {
                  return new float[]{var36, УХ.clamp(var30, clampMinD, clampMaxD)};
               }
            }
         }
      }

      return null;
   }

   private 弟诶 method6592() {
      List var1 = mc.world.getEntitiesWithinAABBExcludingEntity(mc.player, mc.player.getBoundingBox().grow(simDragFactor));
      弟诶 var2 = null;
      double var3 = simGravity;
      double var5 = this.minDistanceSetting.get().doubleValue();
      Object var7 = null;
      if (this.onlyWithTargetSetting.getValue()) {
         KillAuraModule var8 = BiConsumerImpl.й.module0;
         ск var9 = var8 != null ? KillAuraModule.getCurrentTarget() : null;
         long var10 = System.currentTimeMillis();
         if (var9 != null && var9.isAlive()) {
            this.targetEntity = var9;
            this.targetLockTime = var10;
            var7 = var9;
         } else if (this.targetEntity != null) {
            if (this.targetEntity.isAlive() && !this.targetEntity.removed) {
               long var12 = var10 - this.targetLockTime;
               if (var12 < throwCooldown) {
                  var7 = this.targetEntity;
               } else {
                  this.targetEntity = null;
                  this.targetLockTime = 0L;
               }
            } else {
               this.targetEntity = null;
               this.targetLockTime = 0L;
            }
         }
      }

      for (ЪЮ var15 : var1) {
         if (var15 instanceof 弟诶 && var15.isAlive()) {
            弟诶 var16 = (弟诶)var15;
            if (!this.onlyWithTargetSetting.getValue() || var7 != null && var16.func_234616_v_() != null && var16.func_234616_v_().equals(var7)) {
               Ды var11 = this.method600(var16);
               if (var11 != null) {
                  double var17 = mc.player.getPositionVec().distanceTo(var11);
                  if (var17 >= var5 && var17 <= maxThrowDistance && var17 < var3) {
                     var2 = var16;
                     var3 = var17;
                  }
               }
            }
         }
      }

      return var2;
   }

   private Ды calcPearlStartPos(float var1, float var2) {
      float var3 = (float)Math.toRadians((double)var1);
      double var4 = mc.player.getPosX() - (double)УХ.cos(var3) * closeLandDistThreshold;
      double var6 = mc.player.getPosY() + (double)mc.player.getEyeHeight() - landDistNear;
      double var8 = mc.player.getPosZ() - (double)УХ.sin(var3) * landDistFar;
      return new Ды(var4, var6, var8);
   }

   private Ды method4814(float var1, float var2) {
      double var3 = pearlVelocity;
      float var5 = (float)Math.toRadians((double)var1);
      float var6 = (float)Math.toRadians((double)var2);
      double var7 = (double)(-УХ.sin(var5) * УХ.cos(var6)) * var3;
      double var9 = (double)(-УХ.sin(var6)) * var3;
      double var11 = (double)(УХ.cos(var5) * УХ.cos(var6)) * var3;
      double var13 = mc.player.getMotion().y;
      var9 += var13;
      return new Ды(var7, var9, var11);
   }

   public boolean isThrowingPearl() {
      return this.isEnabled() && this.isAiming && this.aimAngles != null;
   }

   private void method7580(ф var1) {
      if (mc.getConnection() != null) {
         mc.getConnection().sendPacket(new ъй(var1));
         mc.player.swingArm(var1);
      }
   }

   public PearlAimModule() {
      this.onlyWithTargetSetting = new BooleanSetting(MODE_RU, false, MODE_ONLY_WITH_TARGET);
      this.minDistanceSetting = new FloatSliderSetting(LABEL_MIN_DIST, minDistDefault, minDistMin, minDistMax, 1.0F);
      this.rotationManager = new Timer();
      this.currentTarget = null;
      this.targetPos = null;
      this.field_J = 0L;
      this.lastThrowTime = 0L;
      this.field_J2 = 0L;
      this.isAiming = false;
      this.aimAngles = null;
      this.targetEntity = null;
      this.targetLockTime = 0L;
      this.addSettings(new AbstractModuleSetting[]{this.minDistanceSetting});
   }

   private int method660(ф9 var1, boolean var2) {
      for (int var3 = var2 ? 0 : 9; var3 < (var2 ? 9 : 36); var3++) {
         мЕ var4 = mc.player.inventory.getStackInSlot(var3);
         if (!var4.isEmpty() && var4.getItem() == var1) {
            return var3;
         }
      }

      return -1;
   }

   private float[] method3753(Ды var1) {
      Ды var2 = mc.player.getEyePosition(1.0F);
      double var3 = var1.x - var2.x;
      double var5 = var1.z - var2.z;
      float var7 = (float)Math.toDegrees(Math.atan2(var5, var3)) - yawOffset2;
      double var8 = var2.distanceTo(var1);
      double var10 = var1.y - var2.y;
      boolean var12 = var10 > heightThreshold2;
      float var13 = var12 ? pitchStartUp : pitchStartNormal;
      float var14 = var8 > distThreshold2Far ? pitchMinFar2 : pitchMinNear2;
      if (var12) {
         var14 = pitchMinUp2;
      }

      float var15 = var8 > distThreshold2Far2 ? yawStep2 : yawStepNormal2;
      if (var12) {
         var15 = yawStepUp2;
      }

      float var16 = 0.0F;
      int var17 = bestTicksMin;
      double var18 = bestDistMin;
      double var20 = var12 ? maxDistUp2 : maxDistNormal2;

      for (float var22 = var13; var22 >= var14; var22 -= var15) {
         Сщ var23 = this.method5704(var7, var22, var1);
         if (var23 != null && var23.юГ <= var20 && (var23.КЛ < var17 || var23.КЛ == var17 && var23.юГ < var18)) {
            var17 = var23.КЛ;
            var16 = var22;
            var18 = var23.юГ;
         }
      }

      return var17 != bestTicksThreshold ? new float[]{var7, УХ.clamp(var16, pitchClampMin, pitchClampMax)} : null;
   }

   private Ды method4874(Ды var1) {
      return new Ды((double)УХ.floor(var1.x) + simDragFactor2, (double)УХ.floor(var1.y), (double)УХ.floor(var1.z) + simGravity2);
   }

   private boolean hasObstacleBetween(Ды var1, Ды var2) {
      Ды var3 = var2.subtract(var1);
      double var4 = var3.length();
      Ды var6 = var3.normalize();
      int var7 = (int)(var4 / simDragFactor3) + 1;

      for (int var8 = 1; var8 < var7; var8++) {
         Ды var9 = var1.add(var6.scale((double)var8 * simStep));
         цМ var10 = new цМ(var9);
         if (!mc.world.getBlockState(var10).getCollisionShape(mc.world, var10).isEmpty()) {
            return true;
         }
      }

      return false;
   }

   private void method6319(float var1, float var2, boolean var3) {
      if (mc.getConnection() != null) {
         mc.getConnection().sendPacket(new мъ(var1, var2, var3));
      }
   }

   private Ды method805(float var1, float var2) {
      Ды var3 = this.calcPearlStartPos(var1, var2);
      Ды var4 = this.method4814(var1, var2);

      for (int var5 = 0; var5 < 160; var5++) {
         var3 = var3.add(var4);
         var4 = var4.scale(simDragFactor4).subtract(0.0, simGravity3, 0.0);
         if (var3.y <= 0.0) {
            return this.method4874(var3);
         }

         цМ var6 = new цМ(var3);
         if (!mc.world.getBlockState(var6).getCollisionShape(mc.world, var6).isEmpty()) {
            return this.method4874(var3);
         }
      }

      return null;
   }

   private void tryThrowPearl() {
      if (System.currentTimeMillis() - this.lastThrowTime >= throwCooldownMs) {
         if (this.isPearlReady()) {
            this.updateTargetPos();
            if (this.targetPos != null) {
               float[] var1 = this.method3753(this.targetPos);
               if (var1 == null) {
                  var1 = this.calcAimAnglesCoarse(this.targetPos);
                  if (var1 == null) {
                     return;
                  }
               }

               Ды var2 = this.method805(var1[0], var1[1]);
               if (var2 != null) {
                  double var3 = this.targetPos.distanceTo(var2);
                  Ды var5 = mc.player.getEyePosition(1.0F);
                  double var6 = var5.distanceTo(this.targetPos);
                  double var8 = this.targetPos.y - var5.y;
                  boolean var10 = var8 > heightThresholdBlock;
                  double var11 = var6 > distFarThresholdBlock ? maxDistClose : maxDistCloseFar;
                  if (var10) {
                     var11 = maxDistCloseUp;
                  }

                  if (this.hasObstacleBetween(var5, this.targetPos)) {
                     var11 = var10 ? maxDistBlockedFar : maxDistBlockedClose;
                  }

                  if (var3 > var11) {
                     var1 = this.calcAimAnglesCoarse(this.targetPos);
                     if (var1 == null) {
                        return;
                     }
                  }
               }

               this.isAiming = true;
               this.aimAngles = new 衣х(var1[0], var1[1]);
               this.method6319(var1[0], var1[1], mc.player.isOnGround());
               if (!mc.player.getCooldownTracker().hasCooldown(оТ.ENDER_PEARL) && InventoryUtil.findItemSlotFull(оТ.ENDER_PEARL) != -1) {
                  if (!SoundUtil.isOnServer(FUNTIME_MODE) && !SoundUtil.isOnServer(SPOOKY_MODE)) {
                     this.method8024(оТ.ENDER_PEARL);
                  } else {
                     int var13 = this.method660(оТ.ENDER_PEARL, true);
                     int var4 = this.method660(оТ.ENDER_PEARL, false);
                     int var14 = mc.player.inventory.currentItem;
                     if (var13 != -1) {
                        mc.player.connection.sendPacket(new чЛ(var13));
                        mc.player.connection.sendPacket(new ъй(ф.MAIN_HAND));
                        mc.player.connection.sendPacket(new чЛ(var14));
                     } else if (var4 != -1) {
                        mc.playerController.pickItem(var4);
                        mc.player.connection.sendPacket(new ъй(ф.MAIN_HAND));
                     }

                     this.method7580(ф.MAIN_HAND);
                  }

                  this.rotationManager.reset();
                  this.lastThrowTime = System.currentTimeMillis();
               }

               this.isAiming = false;
               this.aimAngles = null;
               this.field_J2 = 0L;
            }
         }
      }
   }

   private void method8024(ф9 var1) {
      if (mc.player != null) {
         int var2 = InventoryUtil.method228(var1);
         if (var2 != -1) {
            int var3 = mc.player.inventory.currentItem;
            if (var2 < 9) {
               mc.player.inventory.currentItem = var2;
               mc.player.connection.sendPacket(new чЛ(var2));
               mc.playerController.processRightClick(mc.player, mc.world, ф.MAIN_HAND);
               mc.player.connection.sendPacket(new чЛ(var3));
               mc.player.inventory.currentItem = var3;
            } else {
               mc.playerController.windowClick(mc.player.openContainer.windowId, var2, var3, ММ.SWAP, mc.player);
               mc.playerController.processRightClick(mc.player, mc.world, ф.MAIN_HAND);
               mc.playerController.windowClick(mc.player.openContainer.windowId, var2, var3, ММ.SWAP, mc.player);
            }
         }
      }
   }

   private Ды method600(弟诶 var1) {
      Ды var2 = var1.getPositionVec();
      Ды var3 = var1.getMotion();

      for (int var4 = 0; var4 < 160; var4++) {
         Ды var5 = var2.add(var3);
         var3 = var3.scale(pearlDrag).subtract(0.0, pearlGravity, 0.0);
         if (var5.y <= 0.0) {
            return this.method4874(var5);
         }

         цМ var6 = new цМ(var5);
         if (!mc.world.getBlockState(var6).getCollisionShape(mc.world, var6).isEmpty()) {
            return this.method4874(var5);
         }

         var2 = var5;
      }

      return null;
   }

   private boolean isPearlReady() {
      return !mc.player.getCooldownTracker().hasCooldown(оТ.ENDER_PEARL);
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof PlayerMovePacket) {
         PlayerMovePacket var2 = (PlayerMovePacket)var1;
         if (mc.player == null) {
            return;
         }

         if (this.field_J2 > 0L && System.currentTimeMillis() >= this.field_J2) {
            this.isAiming = false;
            this.aimAngles = null;
            this.field_J2 = 0L;
         }

         if (this.isThrowingPearl()) {
            MovementUtil.setMovementInput(var2, this.aimAngles.x);
         }
      }

      if (var1 instanceof жм) {
         if (mc.player == null || mc.world == null || mc.player.isElytraFlying()) {
            return;
         }

         this.tryThrowPearl();
      }
   }

   private Сщ method5704(float var1, float var2, Ды var3) {
      Ды var4 = this.calcPearlStartPos(var1, var2);
      Ды var5 = this.method4814(var1, var2);

      for (int var6 = 0; var6 < 160; var6++) {
         var4 = var4.add(var5);
         var5 = var5.scale(simDrag2).subtract(0.0, simGrav2, 0.0);
         if (var4.y <= 0.0) {
            return new Сщ(this.method4874(var4).distanceTo(var3), var6 + 1);
         }

         цМ var7 = new цМ(var4);
         if (!mc.world.getBlockState(var7).getCollisionShape(mc.world, var7).isEmpty()) {
            return new Сщ(this.method4874(var4).distanceTo(var3), var6 + 1);
         }
      }

      return null;
   }

   static {
      4 = 0L;
      юЦ = 0;
      юв = 0;
      юх = 0;
      3 = 0.0;
      衣 = 0.0;
   }
}
