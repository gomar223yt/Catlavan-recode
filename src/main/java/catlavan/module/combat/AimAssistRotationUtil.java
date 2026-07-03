package catlavan.module.combat;

import catlavan.util.BiConsumerImpl;
import catlavan.util.McContextHolder;
import catlavan.util.Rotation;
import catlavan.util.RotationHelper;
import java.security.SecureRandom;
import sg.Ды;
import sg.УХ;
import sg.ск;
import sg.эл;
import sg.西ж;

public final class AimAssistRotationUtil implements McContextHolder {
   static SecureRandom random;
   static Ды field_Lsg;
   static Ды originPos;
   static long lastAimUpdateTime = 1781446688707L;
   static 西ж mc;
   static float yawRangeMin = 15.0F;
   static float yawRangeMax = 17.0F;
   static double oscillationPeriod = 60.0;
   static boolean invertOscillation = false;
   static float snapTicksLow = 5.0F;
   static float snapTicksHigh = 9.0F;
   static float snapTicksMax = 14.0F;
   static float snapOffsetValue = -1.0F;
   static double baseYawOffset = 90.0;
   static float currentYaw = 15.785516F;
   static float currentPitch = Float.NaN;
   static float tickModEven = 4.0F;
   float yawOffsetA;
   float yawOffsetB;
   static float yawOffsetC = 10.0F;
   static float yawOffsetD = 13.0F;
   static float tickModOdd1 = 6.0F;
   static float tickModOdd2 = 8.0F;
   static float yawOffsetE = 17.0F;
   static float yawOffsetF = 19.0F;
   static float yawOffsetG = 6.0F;
   static float yawOffsetH = 7.0F;
   static boolean invertActive = false;
   float lerpAlphaIntersectA;
   static float lerpAlphaIntersectB = 0.7F;
   float lerpAlphaIntersectC;
   static float lerpAlphaIntersectD = 0.91F;
   static float smoothX = 0.9067745F;
   static float lerpSpeedIntersectX1 = 0.35F;
   static float lerpSpeedIntersectX2 = 0.65F;
   static float lerpSpeedNormalX1 = 0.85F;
   static float lerpSpeedNormalX2 = 0.95F;
   float lerpAlphaZX;
   static float lerpAlphaZX2 = 0.7F;
   float lerpAlphaZX3;
   static float lerpAlphaZX4 = 0.91F;
   static float smoothZ = 0.8687472F;
   static float lerpSpeedIntersectZ1 = 0.35F;
   static float lerpSpeedIntersectZ2 = 0.65F;
   static float lerpSpeedNormalZ1 = 0.85F;
   static float lerpSpeedNormalZ2 = 0.95F;
   static float aimTimerLow = 160.0F;
   static float aimTimerHigh = 190.0F;
   static double heightScaleFactor = 0.5;
   static float heightDivisor = 0.0F;
   static float lerpAlphaYLow = 0.29F;
   static float lerpAlphaYHigh = 0.45F;
   static float lerpAlphaY2 = 0.69F;
   static float yTimerLow = 55.0F;
   static float yTimerHigh = 75.0F;
   static float lerpAlphaOriginLow = 0.15F;
   static float lerpAlphaOriginHigh = 0.35F;
   float panelWidth;
   float panelHeight;
   float smoothXDefault;
   float smoothXMax;
   float smoothZDefault;
   float smoothZMax;
   String utilityClassError;
   static double gaussianSigma = 0.02F;
   static double skewExponent = 0.7;
   static double skewScale = 0.8;
   static double skewOffset = 0.1;
   static double logScale = 3.0;
   static double logMult = 0.5;
   static double logBase = 0.5;

   public static void init() {
      random = new SecureRandom();
      field_Lsg = Ды.ZERO;
      originPos = Ды.ZERO;
      lastAimUpdateTime = 0L;
   }

   public static void updateRotation(ск var0) {
      if (mc.player != null && mc.playerController != null) {
         KillAuraModule var1 = BiConsumerImpl.й.module0;
         Ды var2 = computeTargetVector(var0);
         float var3 = yawRangeMin;
         float var4 = yawRangeMax;
         float var5 = (float)Math.ceil((double)randomRange(var3, var4) * Math.cos((double)System.currentTimeMillis() / oscillationPeriod));
         if (invertOscillation) {
            var5 = -var5;
         }

         if ((float)mc.playerController.snapTicks > randomRange(2.0F, snapTicksLow)
            && (float)mc.playerController.snapTicks < randomRange(snapTicksHigh, snapTicksMax)) {
            var5 += randomRange(snapOffsetValue, 1.0F);
         }

         float var6 = (float)УХ.wrapDegrees(Math.toDegrees(Math.atan2(var2.z, var2.x)) - baseYawOffset) + var5;
         float var7 = (float)(-Math.toDegrees(Math.atan2(var2.y, Math.hypot(var2.x, var2.z))));
         currentYaw = var6;
         currentPitch = var7;
         эл var8 = var0.getBoundingBox();
         boolean var10 = mc.player.getBoundingBox().intersects(var8);
         boolean var11 = KillAuraModule.isEntityInRayCast(var6, var7, (double)var1.attackRangeSlider.get().floatValue(), var0);
         float var9;
         if (var10) {
            if ((float)mc.player.ticksExisted % randomRange(2.0F, tickModEven) == 0.0F) {
               if (!var11) {
                  var9 = randomRange(yawOffsetA, yawOffsetB);
               } else {
                  var9 = 0.0F;
               }
            } else {
               var9 = randomRange(yawOffsetC, yawOffsetD);
            }
         } else if ((float)mc.player.ticksExisted % randomRange(tickModOdd1, tickModOdd2) == 0.0F) {
            if (!var11) {
               var9 = randomRange(yawOffsetE, yawOffsetF);
            } else {
               var9 = 0.0F;
            }
         } else {
            var9 = randomRange(yawOffsetG, yawOffsetH);
         }

         if (!invertActive && mc.player.ticksExisted % 760 == 0) {
            invertActive = true;
         }

         RotationHelper.aimAtSimple(new Rotation(var6, var7), var9, var9 * var9, 1, 12);
      }
   }

   public static Ды computeTargetVector(ск var0) {
      boolean var1 = mc.player.getBoundingBox().intersects(var0.getBoundingBox());
      smoothX = УХ.lerp(
         randomRange(invertOscillation ? lerpAlphaIntersectA : lerpAlphaIntersectB, invertOscillation ? lerpAlphaIntersectC : lerpAlphaIntersectD),
         smoothX,
         var1 ? randomRange(lerpSpeedIntersectX1, lerpSpeedIntersectX2) : randomRange(lerpSpeedNormalX1, lerpSpeedNormalX2)
      );
      smoothZ = УХ.lerp(
         randomRange(invertOscillation ? lerpAlphaZX : lerpAlphaZX2, invertOscillation ? lerpAlphaZX3 : lerpAlphaZX4),
         smoothZ,
         var1 ? randomRange(lerpSpeedIntersectZ1, lerpSpeedIntersectZ2) : randomRange(lerpSpeedNormalZ1, lerpSpeedNormalZ2)
      );
      if (originPos == Ды.ZERO) {
         originPos = var0.getEyePosition(1.0F);
      }

      double var2 = var0.getPosX();
      double var4 = var0.getPosZ();
      Ды var6 = mc.player.getEyePosition(1.0F);
      if (field_Lsg == Ды.ZERO) {
         field_Lsg = var6;
      }

      double var7 = Math.abs(var0.getPosY() - mc.player.getPosY());
      boolean var9 = var7 > 1.0;
      if ((float)(System.currentTimeMillis() - lastAimUpdateTime) > randomRange(aimTimerLow, aimTimerHigh)) {
         lastAimUpdateTime = System.currentTimeMillis();
         double var10 = var0.getPosY();
         double var12 = var10 + (var9 ? (double)var0.getHeight() * heightScaleFactor : (double)(var0.getHeight() / heightDivisor));
         originPos.y = УХ.lerp((double)randomRange(lerpAlphaYLow, var9 ? lerpAlphaYHigh : lerpAlphaY2), originPos.y, var12);
      }

      if ((float)(System.currentTimeMillis() - lastAimUpdateTime) > randomRange(yTimerLow, yTimerHigh)) {
         field_Lsg.y = УХ.lerp((double)randomRange(lerpAlphaOriginLow, lerpAlphaOriginHigh), field_Lsg.y, var6.y);
      }

      field_Lsg.x = УХ.lerp((double)smoothX, field_Lsg.x, var6.x);
      field_Lsg.z = УХ.lerp((double)smoothZ, field_Lsg.z, var6.z);
      originPos.x = УХ.lerp((double)smoothX, originPos.x, var2);
      originPos.z = УХ.lerp((double)smoothZ, originPos.z, var4);
      return originPos.subtract(field_Lsg);
   }

   private static float randomSecureRange(float var0, float var1) {
      return var0 + (var1 - var0) * random.nextFloat();
   }

   private static float randomMathRange(float var0, float var1) {
      return var0 + (var1 - var0) * (float)Math.random();
   }

   public static void reset() {
      random = new SecureRandom();
      field_Lsg = Ды.ZERO;
      originPos = Ды.ZERO;
      heightDivisor = randomRange(panelWidth, panelHeight);
      smoothX = randomRange(smoothXDefault, smoothXMax);
      smoothZ = randomRange(smoothZDefault, smoothZMax);
      invertActive = false;
   }

   private AimAssistRotationUtil() {
      throw new UnsupportedOperationException(utilityClassError);
   }

   private static float randomBiasedRange(float var0, float var1) {
      float var2 = random.nextFloat();
      float var3 = random.nextFloat();
      return var0 + (var1 - var0) * ((var2 + var3) / 2.0F);
   }

   private static float randomGaussianRange(float var0, float var1) {
      double var2 = random.nextDouble();
      double var4 = random.nextDouble();
      double var6 = random.nextGaussian() * gaussianSigma;
      double var8 = Math.pow(var2, 1.0 + random.nextDouble() * skewExponent);
      double var10 = (var4 * skewScale + skewOffset) * (Math.log1p(var2 * logScale) * logMult + logBase);
      return (float)((double)var0 + (double)(var1 - var0) * var8 * var10 + var6);
   }

   private static float randomRange(float var0, float var1) {
      if (var1 < var0) {
         float var2 = var0;
         var0 = var1;
         var1 = var2;
      }

      if (var1 == var0) {
         return var0;
      } else {
         float var3;
         switch (random.nextInt(4)) {
            case 0:
               var3 = randomBiasedRange(var0, var1);
               break;
            case 1:
               var3 = randomGaussianRange(var0, var1);
               break;
            case 2:
               var3 = randomMathRange(var0, var1);
               break;
            default:
               var3 = randomSecureRange(var0, var1);
         }

         if (!Float.isFinite(var3)) {
            var3 = var0;
         }

         return УХ.clamp(var3, var0, var1);
      }
   }
}
