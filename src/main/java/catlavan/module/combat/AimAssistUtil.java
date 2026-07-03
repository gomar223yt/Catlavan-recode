package catlavan.module.combat;

import catlavan.util.BiConsumerImpl;
import catlavan.util.MathUtil;
import catlavan.util.McContextHolder;
import catlavan.util.Timer;
import sg.Ды;
import sg.М3;
import sg.УХ;
import sg.ск;
import sg.西ж;

public final class AimAssistUtil implements McContextHolder {
   static Ды targetOffset;
   static Timer timer;
   static long UPDATE_INTERVAL = 50L;
   static double SPEED_MULTIPLIER = 20.0;
   static double SPEED_THRESHOLD = 20.0;
   static int boostTicksLeft = 2;
   static boolean wasMovingFast = false;
   static boolean isMovingFast = false;
   static 西ж mc;
   static double aimOffsetScale = 2.0;
   double motionYThreshold;
   static boolean useElytraAim = false;
   static double aimDistance = 3.3558476F;
   String utilClassName;

   private static Ды getEntityPosition(ск var0, float var1) {
      if (var0 instanceof М3) {
         М3 var2 = (М3)var0;
         if (var2.isElytraFlying() && MathUtil.getEntitySpeed(var2) == 0.0 && !var0.getPositionVec().equals(var2.getResolvedPos())) {
            return var2.getResolvedPos();
         }
      }

      return var0.getPositionVec(var1);
   }

   public static void reset() {
      targetOffset = Ды.ZERO;
      timer = new Timer();
   }

   public static void updateMovementState(ск var0) {
      if (timer.hasElapsed(UPDATE_INTERVAL)) {
         if (var0 == null) {
            timer.reset();
         } else {
            double var1 = var0.getPosX() - var0.prevPosX;
            double var3 = var0.getPosY() - var0.prevPosY;
            double var5 = var0.getPosZ() - var0.prevPosZ;
            double var7 = Math.sqrt(var1 * var1 + var3 * var3 + var5 * var5) * SPEED_MULTIPLIER;
            if (var7 > SPEED_THRESHOLD) {
               boostTicksLeft = 0;
               wasMovingFast = false;
               isMovingFast = true;
            } else {
               boostTicksLeft++;
               if (isMovingFast) {
                  wasMovingFast = true;
               }

               if (boostTicksLeft >= 3) {
                  isMovingFast = false;
                  boostTicksLeft = 0;
                  wasMovingFast = false;
               } else {
                  isMovingFast = wasMovingFast;
               }
            }

            timer.reset();
         }
      }
   }

   public static Ды computeAimDirection(ск var0, ск var1, float var2) {
      PredictModule var3 = BiConsumerImpl.й.module19;
      float var4 = mc.getRenderPartialTicks();
      Ды var5 = var0.getPositionVec(var4);
      Ды var6 = var0.getEyePosition(var4);
      Ды var7 = var5.add(0.0, (double)var0.getEyeHeight(), 0.0);
      Ды var8 = var1.getResolvedForward().normalize();
      Ды var9 = targetOffset.add(var8.scale(aimOffsetScale)).subtract(var5);
      Ды var10 = getEntityPosition(var1, var4);
      boolean var11 = var3.isEnabled() && isMovingFast && var0.isElytraFlying() && var1.isElytraFlying();
      double var12 = УХ.clamp(var6.y - var1.getPosY(), 0.0, (double)var1.getHeight() * (var0.getDistanceEyePos(var1) / (double)var2));
      Ды var14 = var10.add(0.0, var12, 0.0).subtract(var7);
      if (var0.isElytraFlying()) {
         if (var1.getMotion().y < motionYThreshold) {
            var14 = var1.getPositionVec(1.0F).subtract(var6);
         } else {
            var14 = var1.getPositionVec(1.0F).add(0.0, (double)(var1.getHeight() / 2.0F), 0.0).subtract(var6);
         }
      }

      useElytraAim = var11;
      return var11 ? var9.normalize() : var14.normalize();
   }

   public static void updateTargetOffset(ск var0) {
      if (var0 != null && mc.player != null) {
         float var1 = PredictModule.setting.get().floatValue();
         Ды var2 = var0.getEyePosition(1.0F);
         Ды var3 = var0.getResolvedForward().normalize();
         targetOffset = var2.add(var3.scale((double)var1));
         updateAimDistance(targetOffset, var0);
      }
   }

   private static void updateAimDistance(Ды var0, ск var1) {
      if (mc.player != null) {
         double var2 = var0.distanceTo(mc.player.getEyePosition(1.0F));
         double var4 = mc.player.getDistanceEyePos(var1);
         aimDistance = useElytraAim ? var2 : var4;
      }
   }

   private AimAssistUtil() {
      throw new UnsupportedOperationException(utilClassName);
   }
}
