package catlavan.render;

import catlavan.module.render.GhostTrailModule;
import java.lang.constant.Constable;
import sg.Ды;
import sg.УХ;
import sg.до;
import sg.ск;

class AnimationEntry implements Constable, Comparable {
   static float easingInRatio = 0.16F;
   GhostTrailModule easeInCurve;
   static float easingMidRatio = 0.22F;
   static float easingOutRatio = 0.78F;
   long startTimeMs;
   float randomSeed;
   ск easeOutCurve;
   до target;
   boolean flag0;
   boolean flag1;
   boolean flag2;
   Ды animationDef;
   float param0;
   float param1;
   float param2;
   float param3;
   float param4;
   float param5;
   float duration;
   boolean flag3;
   boolean flag4;
   boolean flag5;
   boolean flag6;
   boolean flag7;
   boolean flag8;

   float getEasedProgress() {
      float var1 = this.getRawProgress();
      float var2 = УХ.clamp(var1 / easingInRatio, 0.0F, 1.0F);
      float var3 = 1.0F - this.easeInCurve.computeRiseCurve(УХ.clamp((var1 - easingMidRatio) / easingOutRatio, 0.0F, 1.0F));
      return this.easeInCurve.computeRiseCurve(var2) * var3;
   }

   boolean isComplete() {
      return this.getRawProgress() >= 1.0F;
   }

   AnimationEntry(
      GhostTrailModule var1,
      ск var2,
      до var3,
      boolean var4,
      boolean var5,
      boolean var6,
      Ды var7,
      float var8,
      float var9,
      float var10,
      float var11,
      float var12,
      float var13,
      float var14,
      boolean var15,
      boolean var16,
      boolean var17,
      boolean var18,
      boolean var19,
      boolean var20
   ) {
      this.easeInCurve = var1;
      super();
      this.startTimeMs = System.currentTimeMillis();
      this.randomSeed = (float)Math.random();
      this.easeOutCurve = var2;
      this.target = var3;
      this.flag0 = var4;
      this.flag1 = var5;
      this.flag2 = var6;
      this.animationDef = var7;
      this.param0 = var8;
      this.param1 = var9;
      this.param2 = var10;
      this.param3 = var11;
      this.param4 = var12;
      this.param5 = var13;
      this.duration = Math.max(1.0F, var14);
      this.flag3 = var15;
      this.flag4 = var16;
      this.flag5 = var17;
      this.flag6 = var18;
      this.flag7 = var19;
      this.flag8 = var20;
   }

   float getRawProgress() {
      return УХ.clamp((float)(System.currentTimeMillis() - this.startTimeMs) / this.easeInCurve.lifetimeSetting.get().floatValue(), 0.0F, 1.0F);
   }
}
