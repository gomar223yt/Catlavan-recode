package catlavan.render;

import catlavan.event.RenderEventContext;
import catlavan.module.render.ParticleEffectModule;
import catlavan.module.world.MobSpawnParamsSupplier;
import catlavan.util.ColorUtil;
import catlavan.util.McContextHolder;
import java.util.function.Predicate;
import java.util.function.Supplier;
import sg.Ды;
import sg.ЖБ;
import sg.Т3;
import sg.УХ;
import sg.Я3;
import sg.до;
import sg.цМ;

class CosmicParticle implements Predicate {
   double posX;
   double posY;
   double posZ;
   double posW;
   ParticleEffectModule particleSystem;
   до textureLocation;
   Supplier targetSupplier;
   MobSpawnParamsSupplier particleSettings;
   double prevPosX;
   double prevPosY;
   double prevPosZ;
   float yaw;
   float prevYaw;
   float pitch;
   float prevPitch;
   static float RAND_SPEED_MIN = 1.5F;
   static float RAND_SPEED_MAX = 1.5F;
   double velocityX;
   double velocityY;
   static float LIFETIME_SCALE_MIN = 0.5F;
   static float LIFETIME_SCALE_MAX = 1.5F;
   static float LIFETIME_DIVISOR = 50.0F;
   int age;
   int maxAge;
   static float YAW_MIN = -15.0F;
   static float YAW_MAX = 15.0F;
   float roll;
   float prevRoll;
   float rollSeed;
   float rollSpeed;
   byte rollDir;
   static float HEIGHT_DIVISOR = 5.0F;
   static float FADE_THRESHOLD = 0.5F;
   int prevAge;
   int ageStep;
   static float ROTATION_FRICTION = 60.0F;
   float CLUSTER_RADIUS_DIVISOR;
   static float SPEED_DIVISOR = 5.0F;
   static float YAW_SPREAD_H = 180.0F;
   static float YAW_SPREAD_V = 90.0F;
   float BOUNCE_SCALE_X;
   float BOUNCE_SCALE_Y;
   float BOUNCE_SCALE_Z;
   static float STOP_SPEED_THRESHOLD = 17.5F;
   boolean dead;
   boolean stuck;
   String SLIDE_MODE;
   static double MIN_STOP_SPEED = 0.008;
   static double VEL_MIN_X = -5.0;
   static double VEL_MAX_X = 5.0;
   static double VEL_MIN_Y = -5.0;
   static double VEL_MAX_Y = 5.0;
   static double VEL_MIN_Z = -5.0;
   static double VEL_MAX_Z = 5.0;
   float LERP_SPEED_FACTOR;
   static String DIR_LEFT_OF_CAMERA = "Влево от камеры";
   float DIR_OFFSET_LEFT;
   float DIR_LATERAL_DIVISOR;
   static String DIR_RIGHT_OF_CAMERA = "Вправо от камеры";
   float DIR_OFFSET_RIGHT;
   float DIR_RIGHT_DIV;
   static String DIR_FRONT_OF_CAMERA = "Вперед от камеры";
   float DIR_FRONT_DIV;
   static String DIR_BACK_OF_CAMERA = "Назад от камеры";
   float DIR_BACK_OFFSET;
   float DIR_BACK_DIV;
   static String DIR_SPIN_LEFT = "Закручивать влево";
   float DIR_SPIN_LEFT_DIV;
   static String DIR_SPIN_RIGHT = "Закручивать вправо";
   static float DIR_SPIN_RIGHT_DIV = 5.0F;
   static String DIR_SPIN_RANDOM = "Закручивать случайно";
   float DIR_SPIN_RANDOM_DIV;
   static String DIR_TO_TARGET = "На источник";
   static String DIR_FROM_TARGET = "От источника";
   static String DIR_FROM_TARGET_ALT = "От источника";

   private boolean isBlockingX(float var1) {
      return McContextHolder.mc.world != null
         && McContextHolder.mc.world.getBlockState(new цМ(this.posX + this.posY * (double)var1, this.posZ, this.posW)).getMaterial().blocksMovement();
   }

   private CosmicParticle(
      ParticleEffectModule var1, до var2, Ды var3, Supplier var4, float var5, float[] var6, float var7, int var8, MobSpawnParamsSupplier var9
   ) {
      this.particleSystem = var1;
      super();
      this.textureLocation = var2;
      this.targetSupplier = var4;
      this.particleSettings = var9;
      this.posX = this.prevPosX = var3.x;
      this.posZ = this.prevPosY = var3.y;
      this.posW = this.prevPosZ = var3.z;
      this.prevYaw = this.yaw = var6[0];
      this.prevPitch = this.pitch = var6[1];
      double[] var10 = var1.method1531((double)var1.randomRange(var5 / RAND_SPEED_MIN, var5 * RAND_SPEED_MAX), this.prevYaw, this.prevPitch, (double)var5);
      this.posY = var10[0];
      this.velocityX = var10[1];
      this.velocityY = var10[2];
      this.age = Math.max(1, Math.round(var1.randomRange(var7 * LIFETIME_SCALE_MIN, var7 * LIFETIME_SCALE_MAX) / LIFETIME_DIVISOR));
      this.maxAge = var8;
      this.prevRoll = this.roll = var1.randomRange(YAW_MIN, YAW_MAX);
      this.rollSeed = var1.random.nextFloat();
      this.rollSpeed = var1.easeInOut(var1.triangleWave(var1.random.nextFloat()));
      this.rollDir = (byte)(var1.random.nextBoolean() ? 1 : -1);
   }

   private boolean method5995(float var1) {
      return McContextHolder.mc.world != null
         && McContextHolder.mc.world.getBlockState(new цМ(this.posX, this.posZ, this.posW + this.velocityY * (double)var1)).getMaterial().blocksMovement();
   }

   private void render(RenderEventContext var1, Я3 var2, ЖБ var3) {
      float var4 = var1.getPartialTicks();
      int var5 = this.computeAlpha(var4);
      if (ColorUtil.getAlphaChannel(var5) > 0) {
         this.particleSettings.updateTextFlag();
         float var6 = ColorUtil.getAlphaF(var5);
         float var7 = this.particleSystem.smoothEnabled.getValue() ? this.getCurrentSize() * var6 : this.getCurrentSize();
         double[] var8 = new double[]{
            this.particleSystem.lerp(this.prevPosX, this.posX, (double)var4),
            this.particleSystem.lerp(this.prevPosY, this.posZ, (double)var4) + (double)(var7 / HEIGHT_DIVISOR),
            this.particleSystem.lerp(this.prevPosZ, this.posW, (double)var4)
         };
         if (this.particleSettings.containsText) {
            this.particleSystem.setupGlState();
            this.particleSystem.method7076(var1.getMatrixStack(), var8, this.particleSystem.lerpFloat(this.roll, this.prevRoll, var4), var7, () -> {
               Т3 var5x = McContextHolder.mc.getTextureManager().getTexture(this.textureLocation);
               if (var5x != null) {
                  var5x.setBlurMipmap(this.particleSystem.dynamicScaleEnabled.getValue(), false);
               }

               McContextHolder.mc.getTextureManager().bindTexture(this.textureLocation);
               this.particleSystem.method3170(var1.getMatrixStack(), var2, var3, var5);
            });
            this.particleSystem.resetGlState();
         }
      }
   }

   private int computeAlpha(float var1) {
      return ColorUtil.adjustAlpha(
         this.maxAge,
         this.particleSystem.easeOut((this.getLifeProgress(var1) > FADE_THRESHOLD ? 1.0F - this.getLifeProgress(var1) : this.getLifeProgress(var1)) * 2.0F)
      );
   }

   private void method9045() {
      this.ageStep = this.prevAge++;
      this.particleSettings.update(this.prevAge, this.age);
      float var1 = (float)Math.sqrt(this.posY * this.posY + this.velocityX * this.velocityX + this.velocityY * this.velocityY);
      this.prevPosX = this.posX;
      this.prevPosY = this.posZ;
      this.prevPosZ = this.posW;
      this.yaw = this.prevYaw;
      this.pitch = this.prevPitch;
      this.roll = this.prevRoll;
      this.prevRoll = this.prevRoll - ROTATION_FRICTION * (float)this.rollDir * var1;
      boolean var2 = false;
      boolean var3 = false;
      if (this.particleSettings.isText) {
         for (CosmicParticle var5 : this.particleSystem.activeParticles) {
            if (var5 != this) {
               double var6 = var5.posX - this.posX;
               double var8 = var5.posZ - this.posZ;
               double var10 = var5.posW - this.posW;
               if (var6 * var6 + var8 * var8 + var10 * var10 < (double)(this.getCurrentSize() / CLUSTER_RADIUS_DIVISOR)) {
                  float[] var12 = this.particleSystem.method7699(this.posX, this.posZ, this.posW, var5.posX, var5.posZ, var5.posW);
                  this.prevYaw = var12[0];
                  this.prevPitch = var12[1];
                  var3 = true;
                  break;
               }
            }
         }
      }

      if (!var3) {
         float var13 = var1 / SPEED_DIVISOR * this.particleSettings.speedMultiplier;
         float[] var15 = this.resolveDirection(
            this.particleSettings.resolvedDirection,
            this.targetSupplier == null ? null : (Ды)this.targetSupplier.get(),
            new float[]{var13 * YAW_SPREAD_H, var13 * YAW_SPREAD_V}
         );
         this.prevYaw = var15[0];
         this.prevPitch = var15[1];
      }

      double[] var14 = this.particleSystem.method1531((double)var1, this.prevYaw, this.prevPitch, 0.0);
      this.posY = var14[0] * (double)this.particleSettings.sizeMultiplier * (double)(var3 ? BOUNCE_SCALE_X : 1.0F);
      this.velocityX = var14[1] * (double)this.particleSettings.sizeMultiplier * (double)(var3 ? BOUNCE_SCALE_Y : 1.0F);
      this.velocityY = var14[2] * (double)this.particleSettings.sizeMultiplier * (double)(var3 ? BOUNCE_SCALE_Z : 1.0F);
      this.velocityX = this.velocityX - (double)(this.particleSettings.rotationSpeed / STOP_SPEED_THRESHOLD);
      if (!this.particleSettings.isFatalCollision) {
         if (!this.particleSettings.isSlow || !this.isBlockingX(1.0F) && !this.isBlockingY(1.0F) && !this.method5995(1.0F)) {
            if (!this.particleSettings.isIgnored || !this.isBlockingX(1.0F) && !this.isBlockingY(1.0F) && !this.method5995(1.0F)) {
               if (this.particleSettings.hasDelay || this.particleSystem.containsIgnoreCase(this.particleSystem.particleCollideSetting.getValue(), SLIDE_MODE)) {
                  boolean var16 = false;
                  if (this.stuck || this.isBlockingY(1.0F)) {
                     this.velocityX = this.particleSettings.hasDelay
                        ? -this.velocityX
                           * (double)this.particleSettings.strengthMultiplier
                           / (double)(Math.max(this.particleSettings.rotationSpeed, 0.0F) + 1.0F)
                        : 0.0;
                     if (!this.particleSettings.hasDelay) {
                        this.posY = this.posY * (double)this.particleSettings.delayMultiplier;
                        this.velocityY = this.velocityY * (double)this.particleSettings.delayMultiplier;
                     }

                     var16 = true;
                  }

                  if (this.stuck || this.isBlockingX(1.0F)) {
                     this.posY = this.particleSettings.hasDelay ? -this.posY * (double)this.particleSettings.strengthMultiplier : 0.0;
                     if (!this.particleSettings.hasDelay) {
                        this.velocityY = this.velocityY * (double)this.particleSettings.delayMultiplier;
                     }

                     var16 = true;
                  }

                  if (this.stuck || this.method5995(1.0F)) {
                     this.velocityY = this.particleSettings.hasDelay ? -this.velocityY * (double)this.particleSettings.strengthMultiplier : 0.0;
                     if (!this.particleSettings.hasDelay) {
                        this.posY = this.posY * (double)this.particleSettings.delayMultiplier;
                     }

                     var16 = true;
                  }

                  if (var16) {
                     this.stuck = Math.sqrt(this.posY * this.posY + this.velocityX * this.velocityX + this.velocityY * this.velocityY) < MIN_STOP_SPEED;
                  }
               }
            } else {
               this.posY = this.velocityX = this.velocityY = 0.0;
               this.stuck = true;
               var2 = true;
            }
         } else {
            this.dead = true;
            this.posY = this.velocityX = this.velocityY = 0.0;
            var2 = true;
         }
      }

      this.posY = УХ.clamp(this.posY, VEL_MIN_X, VEL_MAX_X);
      this.velocityX = УХ.clamp(this.velocityX, VEL_MIN_Y, VEL_MAX_Y);
      this.velocityY = УХ.clamp(this.velocityY, VEL_MIN_Z, VEL_MAX_Z);
      if (this.targetSupplier != null) {
         Ды var17 = (Ды)this.targetSupplier.get();
         if (var17 != null) {
            float var19 = Math.min(this.getLifeProgress(1.0F) * LERP_SPEED_FACTOR, 1.0F) / (float)this.age;
            this.posX = this.particleSystem.lerp(this.posX, var17.x, (double)var19);
            this.posZ = this.particleSystem.lerp(this.posZ, var17.y, (double)var19);
            this.posW = this.particleSystem.lerp(this.posW, var17.z, (double)var19);
         }
      }

      if (!var2) {
         float[] var18 = this.particleSystem.method6005(this.posY, this.velocityX, this.velocityY);
         this.prevYaw = var18[0];
         this.prevPitch = var18[1];
         this.posX = this.posX + this.posY;
         this.posZ = this.posZ + this.velocityX;
         this.posW = this.posW + this.velocityY;
      }
   }

   private boolean isDead() {
      return this.dead || this.textureLocation == null || this.maxAge == 0 || this.getLifeProgress(1.0F) >= 1.0F;
   }

   private float getLifeProgress(float var1) {
      return Math.min(this.particleSystem.lerpFloat((float)this.ageStep, (float)this.prevAge, var1) / (float)this.age, 1.0F);
   }

   private float getCurrentSize() {
      return this.particleSystem.lerpFloat(this.particleSettings.speedRatio, this.particleSettings.baseSpeed, this.rollSeed);
   }

   private float[] resolveDirection(String var1, Ды var2, float[] var3) {
      float var4 = this.prevYaw;
      float var5 = this.prevPitch;
      if (DIR_LEFT_OF_CAMERA.equals(var1)) {
         var4 = this.particleSystem.getPlayerYaw() - DIR_OFFSET_LEFT;
         var5 += var3[1] / DIR_LATERAL_DIVISOR;
      } else if (DIR_RIGHT_OF_CAMERA.equals(var1)) {
         var4 = this.particleSystem.getPlayerYaw() + DIR_OFFSET_RIGHT;
         var5 += var3[1] / DIR_RIGHT_DIV;
      } else if (DIR_FRONT_OF_CAMERA.equals(var1)) {
         var4 = this.particleSystem.getPlayerYaw();
         var5 += var3[1] / DIR_FRONT_DIV;
      } else if (DIR_BACK_OF_CAMERA.equals(var1)) {
         var4 = this.particleSystem.getPlayerYaw() + DIR_BACK_OFFSET;
         var5 += var3[1] / DIR_BACK_DIV;
      } else if (DIR_SPIN_LEFT.equals(var1)) {
         var4 -= var3[0];
         var5 += var3[1] / DIR_SPIN_LEFT_DIV;
      } else if (DIR_SPIN_RIGHT.equals(var1)) {
         var4 += var3[0];
         var5 += var3[1] / DIR_SPIN_RIGHT_DIV;
      } else if (DIR_SPIN_RANDOM.equals(var1)) {
         var4 += var3[0] * (float)this.rollDir;
         var5 += var3[1] / DIR_SPIN_RANDOM_DIV;
      } else if (DIR_TO_TARGET.equals(var1) || DIR_FROM_TARGET.equals(var1)) {
         Ды var6 = this.particleSystem.getEyePos(this.particleSettings.entity, this.rollSpeed);
         if (var2 != null) {
            var6 = var2;
         }

         if (var6 != null) {
            float[] var7 = DIR_FROM_TARGET_ALT.equals(var1)
               ? this.particleSystem.method7699(this.posX, this.posZ, this.posW, var6.x, var6.y, var6.z)
               : this.particleSystem.method7699(var6.x, var6.y, var6.z, this.posX, this.posZ, this.posW);
            var4 = var7[0];
            var5 = var7[1];
         }
      }

      return new float[]{this.particleSystem.clampedAngle(this.prevYaw, var4, var3[0]), this.particleSystem.clampedAngle(this.prevPitch, var5, var3[1])};
   }

   private boolean isBlockingY(float var1) {
      return McContextHolder.mc.world != null
         && McContextHolder.mc.world.getBlockState(new цМ(this.posX, this.posZ + this.velocityX * (double)var1, this.posW)).getMaterial().blocksMovement();
   }
}
