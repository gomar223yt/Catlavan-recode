package catlavan.module.combat;

import catlavan.event.Event;
import catlavan.module.Module;
import catlavan.network.PlayerMovePacket;
import catlavan.util.BiConsumerImpl;
import catlavan.util.MathUtil;
import catlavan.util.McContextHolder;
import catlavan.util.MouseSensitivityUtil;
import catlavan.util.MovementUtil;
import catlavan.util.SmoothValueAnimation;
import catlavan.util.Timer;
import java.util.ArrayList;
import java.util.Comparator;
import sg.Г5;
import sg.Ды;
import sg.ЖЫ;
import sg.ЗФ;
import sg.УХ;
import sg.ЪЮ;
import sg.жм;
import sg.нр;
import sg.оТ;
import sg.ск;
import sg.ф;
import sg.衣х;
import sg.西ж;

public class KillAuraModule2 extends Module implements McContextHolder {
   static 西ж context;
   static float cooldownPartialTicks = 1.5F;
   static float minCooldown = 0.95F;
   static ЪЮ targetEntity;
   static boolean shouldRotate = false;
   static Timer attackTimer;
   static long ATTACK_TIMER_PERIOD = 1200L;
   float baseYaw;
   float yawJitterMin;
   float yawJitterMax;
   static 衣х aimRotation;
   double attackRangeSq;
   double yawOffsetDeg;
   float pitchMin;
   float pitchMax;
   static long jitterPeriod = 300L;
   static long jitterHalfPeriod = 150L;
   static float field_F = 15.0F;
   static float jitterYawAmp = 5.0F;
   static float jitterPitchAmp = 15.0F;
   static float jitterPosYawAmp = 5.0F;
   static float jitterPosPitchAmp = 1.5F;
   static float smoothDivisorX = 1.2F;
   static float pitchClampMin1 = -90.0F;
   static float pitchClampMax1 = 90.0F;
   static float smoothDivisorY = 1.8F;
   static float smoothDivisorY2 = 1.8F;
   static float pitchClampMin2 = -90.0F;
   static float pitchClampMax2 = 90.0F;
   float DEFAULT_RANGE;
   float currentRange;
   float field_F2;
   float itemEntityRange;

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof жм) {
         targetEntity = null;
         shouldRotate = false;
         this.method3707();
         this.method9048();
         if (targetEntity != null) {
            context.gameSettings.keyBindForward.setPressed(true);
            context.gameSettings.keyBindSprint.setPressed(true);
         } else {
            context.gameSettings.keyBindForward.setPressed(false);
         }

         if (this.method4566()) {
            this.updateAimRotation();
         } else {
            shouldRotate = true;
         }

         if (!attackTimer.hasElapsed(ATTACK_TIMER_PERIOD) && !(targetEntity instanceof нр)) {
            shouldRotate = true;
         }
      }

      if (var1 instanceof PlayerMovePacket) {
         PlayerMovePacket var2 = (PlayerMovePacket)var1;
         if (shouldRotate && !(targetEntity instanceof нр)) {
            float var3 = baseYaw;
            if (context.player.collidedHorizontally) {
               var3 += MathUtil.method1659(yawJitterMin, yawJitterMax);
            }

            MovementUtil.setMovementInput(var2, aimRotation.x - var3);
         }
      }

      if (var1 instanceof SmoothValueAnimation) {
         SmoothValueAnimation var4 = (SmoothValueAnimation)var1;
         var4.setCurrentValue(aimRotation.x);
         var4.setStartValue(aimRotation.y);
      }
   }

   public boolean method4566() {
      float var1 = context.player.getCooledAttackStrength(cooldownPartialTicks);
      return !(var1 < minCooldown);
   }

   private void method9048() {
      float var1 = 0.0F;
      float var2 = 0.0F;
      if (targetEntity != null) {
         Object var3 = null;
         if (targetEntity instanceof нр) {
            var3 = targetEntity.getPositionVec()
               .add(0.0, УХ.clamp(context.player.getPosYEye() - targetEntity.getPosY(), 0.0, (double)targetEntity.getHeight()), 0.0)
               .subtract(context.player.getEyePosition(1.0F));
         } else {
            var3 = targetEntity.getPositionVec()
               .add(
                  0.0,
                  УХ.clamp(
                     context.player.getPosYEye() - targetEntity.getPosY(),
                     0.0,
                     (double)targetEntity.getHeight() * (context.player.getDistanceEyePos((ск)targetEntity) / attackRangeSq)
                  ),
                  0.0
               )
               .subtract(context.player.getEyePosition(1.0F));
         }

         float var4 = (float)УХ.wrapDegrees(Math.toDegrees(Math.atan2(((Ды)var3).z, ((Ды)var3).x)) - yawOffsetDeg);
         float var5 = (float)(-Math.toDegrees(Math.atan2(((Ды)var3).y, Math.hypot(((Ды)var3).x, ((Ды)var3).z))));
         float var6 = УХ.wrapDegrees(var4 - aimRotation.x);
         float var7 = УХ.wrapDegrees(var5 - aimRotation.y);
         int var8 = (int)var6;
         float var9 = aimRotation.x + (float)var8;
         float var10 = УХ.clamp(aimRotation.y + var7, pitchMin, pitchMax);
         float var11 = MouseSensitivityUtil.getSensitivityStep();
         var9 -= (var9 - aimRotation.x) % var11;
         var10 -= (var10 - aimRotation.y) % var11;
         var1 = var9;
         var2 = var10;
      }

      if (targetEntity == null) {
         var1 = context.player.rotationYaw;
         var2 = context.player.rotationPitch;
      }

      float var13;
      float var14;
      if (System.currentTimeMillis() % jitterPeriod > jitterHalfPeriod) {
         var13 = var1 - field_F;
         var14 = var2 - jitterYawAmp;
      } else {
         var13 = var1 + jitterPitchAmp;
         var14 = var2 + jitterPosYawAmp;
      }

      float var15 = aimRotation.x / jitterPosPitchAmp;
      float var18 = УХ.clamp(aimRotation.y / smoothDivisorX, pitchClampMin1, pitchClampMax1);
      var15 = aimRotation.x + (var13 - aimRotation.x) / smoothDivisorY;
      var18 = УХ.clamp(aimRotation.y + (var14 - aimRotation.y) / smoothDivisorY2, pitchClampMin2, pitchClampMax2);
      float var21 = MouseSensitivityUtil.getSensitivityStep();
      var15 -= (var15 - aimRotation.x) % var21;
      var18 -= (var18 - aimRotation.y) % var21;
      aimRotation = new 衣х(var15, var18);
   }

   public static void resetState() {
      targetEntity = null;
      aimRotation = new 衣х(0.0F, 0.0F);
      shouldRotate = false;
      currentRange = DEFAULT_RANGE;
      attackTimer = new Timer();
   }

   private void method3707() {
      boolean var1 = false;
      ArrayList var2 = new ArrayList();

      for (ЪЮ var4 : context.world.getAllEntities()) {
         if (var4 instanceof ЖЫ && context.player.getDistance(var4) < field_F2 && var4.isAlive()) {
            var2.add(var4);
            var1 = true;
         }
      }

      if (!var1) {
         for (ЪЮ var6 : context.world.getAllEntities()) {
            if (var6 instanceof нр && ((нр)var6).getItem().getItem() == оТ.GUNPOWDER && context.player.getDistance(var6) < itemEntityRange) {
               var2.add(var6);
            }
         }
      }

      var2.sort(Comparator.comparingDouble(BiConsumerImpl.й.module96::getTargetHitboxLength));
      if (!var2.isEmpty() && var2.get(0) != null) {
         targetEntity = (ЪЮ)var2.get(0);
      }
   }

   private void updateAimRotation() {
      if (targetEntity != null && !(targetEntity instanceof нр)) {
         ЪЮ var1 = Г5.5(targetEntity, aimRotation.x, aimRotation.y, (double)currentRange);
         if (var1 != null && this.getTargetHitboxLength(targetEntity) <= (double)currentRange) {
            context.playerController.attackEntity(context.player, targetEntity);
            context.player.swingArm(ф.MAIN_HAND);
            attackTimer.reset();
         }
      }
   }

   private double getTargetHitboxLength(ЪЮ var1) {
      return ЗФ.I((ск)var1).length();
   }

   @Override
   public void onEnable() {
      super.onEnable();
      aimRotation = new 衣х(context.player.rotationYaw, context.player.rotationPitch);
   }
}
