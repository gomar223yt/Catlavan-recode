package catlavan.render;

import catlavan.util.MathUtil;
import catlavan.util.SmoothDouble;
import catlavan.util.Timer;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import sg.Ды;
import sg.ФВ;
import sg.бШ;
import sg.ц诶;

class ParticleTrajectory implements Predicate {
   float angleMod;
   float angleWrapThreshold;
   float angleWrapAmount;
   float angleNegBound;
   float anglePosBound;
   long lastDirectionTime;
   int directionIntervalMs;
   float directionIntervalMin;
   float directionIntervalMax;
   float currentAngle;
   float angleDeltaMin;
   float angleDeltaMax;
   float targetAngle;
   float angleSmoothing;
   float lateralSpeed;
   float lateralDamping;
   float phaseOffset;
   float lateralFreqScale;
   float lateralFreqFactor;
   double lateralAmplitude;
   float lateralSpeedMin;
   float lateralSpeedMax;
   float verticalSpeed;
   float verticalDamping;
   float verticalFreqScale;
   float verticalFreqFactor;
   double verticalAmplitude;
   Ды position;
   Ды targetPos;
   Ды originOffset;
   float originOffsetX;
   float originOffsetY;
   float originOffsetZ;
   Timer yulInstance = new Timer();
   static long LARVA_LIFETIME_MS = 400L;
   SmoothDouble particle4o = new SmoothDouble(LARVA_LIFETIME_MS);
   List trailPositions = new ArrayList();
   List field_ilList = new ArrayList();
   List sparkList = new ArrayList();
   static double VELOCITY_SCALE = 0.04F;
   Ды velocity;
   static double TARGET_VELOCITY_SCALE = 0.04F;
   long spawnTime;
   float prevLateralSpeed;
   Ды prevTargetPos;
   Ды prevPosition;
   бШ particleType;
   float INIT_ANGLE_MAX;
   float INIT_LATERAL_SPEED_MIN;
   float INIT_LATERAL_SPEED_MAX;
   float INIT_VERTICAL_SPEED_MIN;
   float INIT_VERTICAL_SPEED_MAX;
   float INIT_INTERVAL_MIN;
   float INIT_INTERVAL_MAX;
   static double VELOCITY_DECAY = 0.98;
   static double TARGET_VELOCITY_DECAY = 0.98;
   double SPARK_CHANCE_THRESHOLD;

   private float method2441(float var1) {
      var1 %= angleMod;
      if (var1 >= angleWrapThreshold) {
         var1 -= angleWrapAmount;
      }

      if (var1 < angleNegBound) {
         var1 += anglePosBound;
      }

      return var1;
   }

   void updateLarvaMovement() {
      if (System.currentTimeMillis() - this.lastDirectionTime >= (long)this.directionIntervalMs) {
         this.directionIntervalMs = (int)MathUtil.method1659(directionIntervalMin, directionIntervalMax);
         this.lastDirectionTime = System.currentTimeMillis();
         this.currentAngle = this.currentAngle + MathUtil.method1659(angleDeltaMin, angleDeltaMax);
      }

      float var1 = this.method2441(this.currentAngle - this.targetAngle);
      this.targetAngle = this.targetAngle + var1 * angleSmoothing;
      double var2 = Math.toRadians((double)this.targetAngle);
      this.lateralSpeed = (float)(
         (double)(this.lateralSpeed * lateralDamping)
            + Math.sin((double)(((float)System.currentTimeMillis() + this.phaseOffset * lateralFreqScale) * lateralFreqFactor)) * lateralAmplitude
      );
      this.lateralSpeed = Math.max(lateralSpeedMin, Math.min(lateralSpeedMax, this.lateralSpeed));
      float var4 = (float)(-Math.sin(var2) * (double)this.lateralSpeed);
      float var5 = (float)(Math.cos(var2) * (double)this.lateralSpeed);
      this.verticalSpeed = (float)(
         (double)(this.verticalSpeed * verticalDamping)
            + Math.sin((double)(((float)System.currentTimeMillis() + this.phaseOffset * verticalFreqScale) * verticalFreqFactor)) * verticalAmplitude
      );
      this.position = this.position.add((double)var4, (double)this.verticalSpeed, (double)var5);
      this.targetPos = this.targetPos
         .add(
            this.originOffset.x + (double)(var4 * originOffsetX),
            this.originOffset.y + (double)(this.verticalSpeed * originOffsetY),
            this.originOffset.z + (double)(var5 * originOffsetZ)
         );
   }

   public ParticleTrajectory(Ды var1, Ды var2, Ды var3, Ды var4, long var5, float var7, бШ var8) {
      this.position = var1;
      this.targetPos = var2;
      this.velocity = var3.scale(VELOCITY_SCALE);
      this.originOffset = var4.scale(TARGET_VELOCITY_SCALE);
      this.spawnTime = var5;
      this.prevLateralSpeed = var7;
      this.prevTargetPos = var2;
      this.prevPosition = var1;
      this.particleType = var8;
      this.phaseOffset = MathUtil.method1659(0.0F, 1.0F);
      this.particle4o.setTarget(1.0);
      if (var8 == бШ.LARVA) {
         this.currentAngle = MathUtil.method1659(0.0F, INIT_ANGLE_MAX);
         this.targetAngle = this.currentAngle;
         this.lateralSpeed = MathUtil.method1659(INIT_LATERAL_SPEED_MIN, INIT_LATERAL_SPEED_MAX);
         this.verticalSpeed = MathUtil.method1659(INIT_VERTICAL_SPEED_MIN, INIT_VERTICAL_SPEED_MAX);
         this.directionIntervalMs = (int)MathUtil.method1659(INIT_INTERVAL_MIN, INIT_INTERVAL_MAX);
         this.lastDirectionTime = System.currentTimeMillis();
      }
   }

   void tick() {
      this.prevPosition = this.position;
      this.prevTargetPos = this.targetPos;
      if (this.particleType == бШ.LARVA) {
         this.updateLarvaMovement();
      } else {
         this.position = this.position.add(this.velocity);
         this.targetPos = this.targetPos.add(this.originOffset);
         this.velocity = this.velocity.scale(VELOCITY_DECAY);
         this.originOffset = this.originOffset.scale(TARGET_VELOCITY_DECAY);
      }
   }

   void addTrailPoint() {
      this.trailPositions.add(this.position);
      if (this.trailPositions.size() > 42) {
         this.trailPositions.remove(0);
      }
   }

   void emitSparks() {
      this.sparkList.add(new ц诶(this.position, 760));
      this.sparkList.removeIf(ц诶::мЛ);

      while (this.sparkList.size() > 54) {
         this.sparkList.remove(0);
      }

      if (this.field_ilList.size() < 22) {
         this.field_ilList.add(new ФВ(this.position, 650));
         if (Math.random() > SPARK_CHANCE_THRESHOLD) {
            this.field_ilList.add(new ФВ(this.position, 520));
         }
      }

      for (ФВ var2 : this.field_ilList) {
         var2.я2();
      }

      this.field_ilList.removeIf(ФВ::яБ);
   }

   static {
      яР = 0;
   }
}
