package catlavan.util;

import catlavan.event.Event;
import catlavan.module.player.FreecamController;
import sg.1Ы;
import sg.УХ;
import sg.жм;
import sg.衣х;
import sg.西ж;

public final class RotationHelper implements McContextHolder {
   static 西ж mc;
   float minPitch;
   float maxPitch;
   static int aimTickCounter = 24;
   static 1Ы aimState;
   static float resetThreshold = 15.0F;
   static float aimThreshold = 45.0F;
   double sensitivityBase;
   double sensitivityOffset;
   double sensitivityPower;
   double sensitivityMultiplier;
   double yawStepDivisor;
   double yawStepScale;
   double pitchStepDivisor;
   double pitchStepScale;
   static float clampMinPitch2 = -90.0F;
   static float clampMaxPitch2 = 90.0F;
   static int aimDurationTicks = 1;
   static int priorityLevel = 0;
   RotationHelper instance;
   int tickOffset;

   private static boolean rotateTowardYawPitch(Rotation var0, float var1, float var2) {
      if (mc.player == null) {
         return true;
      } else {
         Rotation var3 = new Rotation(mc.player);
         float var4 = УХ.wrapDegrees(var0.getYaw() - var3.getYaw());
         float var5 = var0.getPitch() - var3.getPitch();
         mc.player.rotationYaw = mc.player.rotationYaw + MouseSensitivityUtil.fromSteps(УХ.clamp(var4, -var1, var1));
         mc.player.rotationPitch = УХ.clamp(mc.player.rotationPitch + MouseSensitivityUtil.fromSteps(УХ.clamp(var5, -var2, var2)), minPitch, maxPitch);
         Rotation var6 = new Rotation(mc.player);
         aimTickCounter = 0;
         return var6.distanceToFloat(var0) < (aimState == 1Ы.RESET ? resetThreshold : aimThreshold);
      }
   }

   public void onEvent(Event var1) {
      if (var1 instanceof жм) {
         this.tickReset();
      }
   }

   public static 衣х adjustMouseDelta(衣х var0, 衣х var1) {
      double var2 = mc.gameSettings.mouseSensitivity;
      double var4 = Math.pow(var2 * sensitivityBase + sensitivityOffset, sensitivityPower) * sensitivityMultiplier;
      double var6 = (double)var1.x;
      double var8 = (double)var1.y;
      double var10 = (double)var0.x;
      double var12 = (double)var0.y;
      double var14 = Math.ceil((var10 - var6) / var4 / yawStepDivisor) * var4 * yawStepScale;
      double var16 = Math.ceil((var12 - var8) / var4 / pitchStepDivisor) * var4 * pitchStepScale;
      return new 衣х((float)(var6 + var14), (float)(var8 + var16));
   }

   private static boolean rotateTowardCombined(Rotation var0, float var1) {
      if (mc.player == null) {
         return true;
      } else {
         Rotation var2 = new Rotation(mc.player);
         float var3 = УХ.wrapDegrees(var0.getYaw() - var2.getYaw());
         float var4 = var0.getPitch() - var2.getPitch();
         float var5 = Math.abs(var3) + Math.abs(var4);
         float var6 = var5 == 0.0F ? 0.0F : Math.abs(var3 / var5) * var1;
         float var7 = var5 == 0.0F ? 0.0F : Math.abs(var4 / var5) * var1;
         mc.player.rotationYaw = mc.player.rotationYaw + MouseSensitivityUtil.fromSteps(УХ.clamp(var3, -var6, var6));
         mc.player.rotationPitch = УХ.clamp(
            mc.player.rotationPitch + MouseSensitivityUtil.fromSteps(УХ.clamp(var4, -var7, var7)), clampMinPitch2, clampMaxPitch2
         );
         Rotation var8 = new Rotation(mc.player);
         aimTickCounter = 0;
         return var8.distanceToFloat(var0) < (aimState == 1Ы.RESET ? resetThreshold : aimThreshold);
      }
   }

   public static void reset() {
      aimDurationTicks = 0;
      aimState = 1Ы.IDLE;
      priorityLevel = 0;
      FreecamController.setEnabled(false);
   }

   public static void init() {
      instance = new RotationHelper();
      aimState = 1Ы.IDLE;
      tickOffset = 0;
   }

   private void tickReset() {
      if (mc.player != null) {
         aimTickCounter++;
         if (aimState == 1Ы.AIM && aimTickCounter > aimDurationTicks) {
            aimState = 1Ы.RESET;
         }

         if (aimState == 1Ы.RESET) {
            Rotation var1 = new Rotation(mc.gameRenderer.getActiveRenderInfo().getYaw(), mc.gameRenderer.getActiveRenderInfo().getPitch());
            if (rotateTowardCombined(var1, resetThreshold)) {
               aimState = 1Ы.IDLE;
               priorityLevel = 0;
               FreecamController.setEnabled(false);
            }
         }
      }
   }

   public static void aimAt(Rotation var0, boolean var1, float var2, float var3, float var4, float var5, int var6, int var7, boolean var8) {
      if (priorityLevel <= var7) {
         if (aimState == 1Ы.IDLE) {
            FreecamController.setEnabled(true);
         }

         aimThreshold = var2;
         resetThreshold = var4;
         aimDurationTicks = var6;
         priorityLevel = var7;
         aimState = 1Ы.AIM;
         rotateTowardYawPitch(var0, var2, var3);
      }
   }

   public static void aimAtSimple(Rotation var0, float var1, float var2, int var3, int var4) {
      if (priorityLevel <= var4) {
         if (aimState == 1Ы.IDLE) {
            FreecamController.setEnabled(true);
         }

         aimThreshold = var1;
         resetThreshold = var2;
         aimDurationTicks = var3;
         priorityLevel = var4;
         aimState = 1Ы.AIM;
         rotateTowardCombined(var0, var1);
      }
   }
}
