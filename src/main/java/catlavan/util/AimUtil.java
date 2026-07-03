package catlavan.util;

import java.security.SecureRandom;
import sg.Ды;
import sg.УХ;
import sg.ск;
import sg.衣х;
import sg.西ж;

public final class AimUtil implements McContextHolder {
   static float RAD_TO_DEG_CONST = 90.0F;
   static SecureRandom random;
   static float baseRotationSpeed = 0.25F;
   static float speedRandomMin = 0.4F;
   static float speedRandomMax = 0.7F;
   static float angleDiffClamp = 100.0F;
   static float angleSpeedDivisor = 160.0F;
   static float yawSpeedFactor = 0.45F;
   static float pitchSpeedMinFactor = 0.25F;
   static float pitchSpeedMaxFactor = 0.45F;
   static float pitchClampMin = -84.9F;
   static float pitchClampMax = 84.9F;
   static float snapThresholdX = 100.0F;
   static float snapThresholdY = 100.0F;
   static float radToDeg = (float) (180.0 / Math.PI);
   double radToDegDouble;
   static Ды smoothedPlayerPos;
   static Ды smoothedTargetPos;
   static long lastUpdateTime = 1781446696765L;
   float yLerpSpeedMin;
   float yLerpSpeedMax;
   static float xzLerpFactorX = 0.0F;
   float xzLerpSpeedXMin;
   float xzLerpSpeedXMax;
   static float xzLerpFactorZ = 0.9104505F;
   float xzLerpSpeedZMin;
   float xzLerpSpeedZMax;
   static float lerpSpeedG = 0.88216376F;
   static float currentYawOffset = -6.991342F;
   static float currentPitchOffset = 2.167724F;
   static boolean isInitialized = false;
   static double gaussianStdDev = 0.02F;
   static double powExponent = 0.7;
   static double polyFactorA = 0.8;
   static double polyOffsetB = 0.1;
   static double polyLogFactor = 3.0;
   static double polyScaleC = 0.5;
   static double polyOffsetC = 0.5;
   static float yawBaseOffset = 90.0F;
   static float yawWrapOffset = 540.0F;
   static float yawWrapPeriod = 360.0F;
   static float yawHalfWrap = 180.0F;
   static long oscYawTicksMin = 20L;
   static long oscYawTicksMax = 25L;
   long oscYawTicksMin2;
   long oscYawTicksMax2;
   static double oscCosTimeDivisor = 70.0;
   static long oscSinRangeMin = 5L;
   static long oscSinRangeMax = 15L;
   static double oscSinTimeDivisor = 50.0;
   static 西ж mc;
   static long snapTickRangeStartA = 2L;
   static long snapTickRangeEndA = 5L;
   static long snapTickRangeStartB = 9L;
   static long snapTickRangeEndB = 14L;
   long snapOffsetYaw;
   static long snapTickRangeStartC = 2L;
   static long snapTickRangeEndC = 5L;
   static long snapTickRangeStartD = 9L;
   static long snapTickRangeEndD = 14L;
   long snapOffsetPitch;
   static float yawLerpSpeedMinA = 0.7F;
   static float yawLerpSpeedMaxA = 0.9F;
   static float pitchLerpSpeedMinA = 0.6F;
   static float pitchLerpSpeedMaxA = 0.8F;
   float yawLerpFactorPlayer;
   static float yawLerpFactorPlayerB = 0.7F;
   float yawLerpSpeedPlayerMax;
   static float yawLerpSpeedPlayerMaxB = 0.91F;
   float xzCloseMin;
   float xzCloseMax;
   static float xzFarMin = 0.85F;
   static float xzFarMax = 0.95F;
   float pitchLerpFactorPlayer;
   static float pitchLerpFactorPlayerB = 0.7F;
   float pitchLerpSpeedPlayerMax;
   static float pitchLerpSpeedPlayerMaxB = 0.91F;
   float pitchCloseMin;
   float pitchCloseMax;
   static float pitchFarMin = 0.85F;
   static float pitchFarMax = 0.95F;
   static float eyeHeightPartial = 1.5F;
   static long updateIntervalMin = 160L;
   static long updateIntervalMax = 190L;
   static double targetYFraction = 0.5;
   static float yLerpFacingDown = 0.29F;
   static float yLerpFacingDownB = 0.45F;
   static float yLerpFacingUp = 0.69F;
   static long playerYUpdateIntervalMin = 55L;
   static long playerYUpdateIntervalMax = 75L;
   static float playerYLerpMin = 0.15F;
   static float playerYLerpMax = 0.35F;
   String utilityClassError;

   private static 衣х vecToRotation(Ды var0) {
      return new 衣х(УХ.wrapDegrees(toDegrees(УХ.atan2(var0.z, var0.x)) - RAD_TO_DEG_CONST), -toDegrees(УХ.atan2(var0.y, Math.hypot(var0.x, var0.z))));
   }

   private static float randomTriangle(float var0, float var1) {
      float var2 = random.nextFloat();
      float var3 = random.nextFloat();
      return var0 + (var1 - var0) * ((var2 + var3) / 2.0F);
   }

   private static 衣х rotationDelta(衣х var0, Ды var1) {
      衣х var2 = vecToRotation(var1);
      return new 衣х(УХ.wrapDegrees(var2.x - var0.x), var2.y - var0.y);
   }

   private static float randomUniform(float var0, float var1) {
      return var0 + (var1 - var0) * random.nextFloat();
   }

   public static void smoothRotation(衣х var0, 衣х var1, 衣х var2) {
      float var5 = Math.abs(УХ.wrapDegrees(var0.x - var1.x));
      float var6 = baseRotationSpeed + randomWeighted(speedRandomMin, speedRandomMax);
      float var7 = var6 * (1.0F + Math.min(var5, angleDiffClamp) / angleSpeedDivisor);
      float var8 = randomWeighted(var7 * yawSpeedFactor, var7);
      float var9 = randomWeighted(var7 * pitchSpeedMinFactor, var7 * pitchSpeedMaxFactor);
      float var10 = УХ.wrapDegrees(var0.x - var1.x) + var1.x;
      float var3 = lerp(var8, var1.x, var10);
      float var4 = УХ.clamp(lerp(var9, var1.y, var0.y), pitchClampMin, pitchClampMax);
      var1.x = MouseSensitivityUtil.fromSteps(var3);
      var1.y = MouseSensitivityUtil.fromSteps(var4);
      RotationHelper.aimAtSimple(new Rotation(var1.x, var1.y), snapThresholdX, snapThresholdY, 1, 1);
   }

   public static float toDegrees(double var0) {
      return (float)(var0 * (double)radToDeg);
   }

   private static float randomWeighted(float var0, float var1) {
      switch (random.nextInt(4)) {
         case 0:
            return randomTriangle(var0, var1);
         case 1:
            return randomGaussianBias(var0, var1);
         case 2:
            return randomMath(var0, var1);
         default:
            return randomUniform(var0, var1);
      }
   }

   public static SecureRandom getRandom() {
      return random;
   }

   private static void initRandom() {
      random = new SecureRandom();
   }

   private static long randomLongRange(long var0, long var2) {
      return random.nextLong(var0, var2);
   }

   private static float randomMath(float var0, float var1) {
      return var0 + (var1 - var0) * (float)Math.random();
   }

   public static void init() {
      radToDeg = MathUtil2.roundToFloat(radToDegDouble);
      random = new SecureRandom();
      smoothedPlayerPos = Ды.ZERO;
      smoothedTargetPos = Ды.ZERO;
      lastUpdateTime = 0L;
   }

   public static void reset() {
      initRandom();
      smoothedPlayerPos = Ды.ZERO;
      smoothedTargetPos = Ды.ZERO;
      xzLerpFactorX = randomWeighted(yLerpSpeedMin, yLerpSpeedMax);
      xzLerpFactorZ = randomWeighted(xzLerpSpeedXMin, xzLerpSpeedXMax);
      lerpSpeedG = randomWeighted(xzLerpSpeedZMin, xzLerpSpeedZMax);
      currentYawOffset = 0.0F;
      currentPitchOffset = 0.0F;
      isInitialized = false;
   }

   private static float randomGaussianBias(float var0, float var1) {
      double var2 = random.nextDouble();
      double var4 = random.nextDouble();
      double var6 = random.nextGaussian() * gaussianStdDev;
      double var8 = Math.pow(var2, 1.0 + random.nextDouble() * powExponent);
      double var10 = (var4 * polyFactorA + polyOffsetB) * (Math.log1p(var2 * polyLogFactor) * polyScaleC + polyOffsetC);
      return (float)((double)var0 + (double)(var1 - var0) * var8 * var10 + var6);
   }

   public static boolean isReady() {
      return isInitialized;
   }

   public static void aimAt(ск var0, 衣х var1, boolean var2) {
      Ды var3 = getTargetVec(var0, var2);
      衣х var4 = rotationDelta(var1, var3);
      float var5 = (float)Math.toDegrees(Math.atan2(var3.z, var3.x)) - yawBaseOffset;
      float var6 = var4.y;
      float var7 = var1.x + (var5 - var1.x + yawWrapOffset) % yawWrapPeriod - yawHalfWrap;
      float var8 = var1.y + var6;
      boolean var9 = !var2;
      float var10 = (float)Math.ceil(
         (double)(var9 ? randomLongRange(oscYawTicksMin, oscYawTicksMax) : randomLongRange(oscYawTicksMin2, oscYawTicksMax2))
            * Math.cos((double)System.currentTimeMillis() / oscCosTimeDivisor)
      );
      float var11 = (float)Math.ceil((double)randomLongRange(oscSinRangeMin, oscSinRangeMax) * Math.sin((double)System.currentTimeMillis() / oscSinTimeDivisor));
      if (var2) {
         var10 = -var10;
         var11 = -var11;
      }

      if ((long)mc.playerController.snapTicks > randomLongRange(snapTickRangeStartA, snapTickRangeEndA)
         && (long)mc.playerController.snapTicks < randomLongRange(snapTickRangeStartB, snapTickRangeEndB)) {
         var10 += (float)randomLongRange(snapOffsetYaw, 1L);
      }

      if ((long)mc.playerController.snapTicks > randomLongRange(snapTickRangeStartC, snapTickRangeEndC)
         && (long)mc.playerController.snapTicks < randomLongRange(snapTickRangeStartD, snapTickRangeEndD)) {
         var11 += (float)randomLongRange(snapOffsetPitch, 1L);
      }

      currentYawOffset = lerp(randomWeighted(yawLerpSpeedMinA, yawLerpSpeedMaxA), currentYawOffset, var10);
      currentPitchOffset = lerp(randomWeighted(pitchLerpSpeedMinA, pitchLerpSpeedMaxA), currentPitchOffset, var11);
      if (!isInitialized && mc.player.ticksExisted % 760 == 0) {
         isInitialized = true;
      }

      smoothRotation(new 衣х(var7 + currentYawOffset, var8 + currentPitchOffset), var1, null);
   }

   public static void setInitialized(boolean var0) {
      isInitialized = var0;
   }

   public static Ды getTargetVec(ск var0, boolean var1) {
      boolean var2 = mc.player.getBoundingBox().intersects(var0.getBoundingBox());
      xzLerpFactorZ = УХ.lerp(
         randomWeighted(var1 ? yawLerpFactorPlayer : yawLerpFactorPlayerB, var1 ? yawLerpSpeedPlayerMax : yawLerpSpeedPlayerMaxB),
         xzLerpFactorZ,
         var2 ? randomWeighted(xzCloseMin, xzCloseMax) : randomWeighted(xzFarMin, xzFarMax)
      );
      lerpSpeedG = УХ.lerp(
         randomWeighted(var1 ? pitchLerpFactorPlayer : pitchLerpFactorPlayerB, var1 ? pitchLerpSpeedPlayerMax : pitchLerpSpeedPlayerMaxB),
         lerpSpeedG,
         var2 ? randomWeighted(pitchCloseMin, pitchCloseMax) : randomWeighted(pitchFarMin, pitchFarMax)
      );
      if (smoothedTargetPos == Ды.ZERO) {
         smoothedTargetPos = var0.getEyePosition(eyeHeightPartial);
      }

      double var3 = var0.getPosX();
      double var5 = var0.getPosZ();
      Ды var7 = mc.player.getEyePosition(1.0F);
      if (smoothedPlayerPos == Ды.ZERO) {
         smoothedPlayerPos = var7;
      }

      double var8 = Math.abs(var0.getPosY() - mc.player.getPosY());
      boolean var10 = var8 > 1.0;
      if (System.currentTimeMillis() - lastUpdateTime > randomLongRange(updateIntervalMin, updateIntervalMax)) {
         lastUpdateTime = System.currentTimeMillis();
         double var11 = var0.getPosY();
         double var13 = var11 + (var10 ? (double)var0.getHeight() * targetYFraction : (double)(var0.getHeight() / xzLerpFactorX));
         smoothedTargetPos.y = УХ.lerp((double)randomWeighted(yLerpFacingDown, var10 ? yLerpFacingDownB : yLerpFacingUp), smoothedTargetPos.y, var13);
      }

      if (System.currentTimeMillis() - lastUpdateTime > randomLongRange(playerYUpdateIntervalMin, playerYUpdateIntervalMax)) {
         smoothedPlayerPos.y = УХ.lerp((double)randomWeighted(playerYLerpMin, playerYLerpMax), smoothedPlayerPos.y, var7.y);
      }

      smoothedPlayerPos.x = УХ.lerp((double)xzLerpFactorZ, smoothedPlayerPos.x, var7.x);
      smoothedPlayerPos.z = УХ.lerp((double)lerpSpeedG, smoothedPlayerPos.z, var7.z);
      smoothedTargetPos.x = УХ.lerp((double)xzLerpFactorZ, smoothedTargetPos.x, var3);
      smoothedTargetPos.z = УХ.lerp((double)lerpSpeedG, smoothedTargetPos.z, var5);
      return smoothedTargetPos.subtract(smoothedPlayerPos);
   }

   private AimUtil() {
      throw new UnsupportedOperationException(utilityClassError);
   }

   private static float lerp(float var0, float var1, float var2) {
      return УХ.lerp(var0, var1, var2);
   }
}
