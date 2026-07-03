package catlavan.module.render;

import catlavan.config.AbstractModuleSetting;
import catlavan.config.BooleanSetting;
import catlavan.config.FloatSliderSetting;
import catlavan.event.Event;
import catlavan.event.RenderEventContext;
import catlavan.module.Module;
import catlavan.render.AnimationEntry;
import catlavan.render.MatrixStack;
import catlavan.render.RenderSystem;
import catlavan.util.ColorUtil;
import catlavan.util.EntityConsumerNode;
import catlavan.util.McContextHolder;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import org.lwjgl.opengl.GL11;
import sg.0с;
import sg.3弟;
import sg.4Щ;
import sg.54;
import sg.5г;
import sg._щ;
import sg.Аж;
import sg.Ды;
import sg.ЖБ;
import sg.Иц;
import sg.Ощ;
import sg.Т3;
import sg.УХ;
import sg.Ф8;
import sg.ЪЮ;
import sg.ЫК;
import sg.ЭЩ;
import sg.Я3;
import sg.до;
import sg.лМ;
import sg.лЮ;
import sg.ск;
import sg.西ж;

public class GhostTrailModule extends Module implements McContextHolder {
   static 西ж mc;
   static String SLIM_SKIN_TYPE = "slim";
   String playerSkinType;
   List ghostList = new ArrayList();
   FloatSliderSetting field_Lsgl;
   String skinTexturePath;
   static до skinResourceLocation;
   static float lineWidth = 1.35F;
   static float minAlphaThreshold = 0.01F;
   FloatSliderSetting glowPowerSetting;
   static float particleBaseSize = 0.86F;
   static float particleRiseCyclePi = (float) (Math.PI * 2);
   static float particlePhaseFreq = (float) (Math.PI * 2);
   static float particleSwayAmp = 0.14F;
   static float alphaLayer1 = 68.0F;
   static float particleStepU = 0.05F;
   static float alphaLayer2 = 138.0F;
   static double riseYFactor1 = 0.56;
   static float texU1 = 2.55F;
   static double riseYFactor2 = 0.95;
   static float texU2 = 1.35F;
   static double riseYBase = 0.18;
   static float texV1 = 1.85F;
   static float particleSizeMult = 0.35F;
   static float particleStepAdd = 0.12F;
   static float alphaLayer3 = 54.0F;
   static float orbitFreqPi2 = (float) (Math.PI * 2);
   static float orbitSpeedMult = (float) (Math.PI * 2);
   static float orbitAngleMult = 2.25F;
   static float orbitSegmentsPi2 = (float) (Math.PI * 2);
   static float orbitSegmentsDivisor = 8.0F;
   static float orbitBaseRadius = 0.48F;
   static float orbitRadiusAmp = 0.12F;
   static float orbitRadiusFreqPi2 = (float) (Math.PI * 2);
   static float orbitStartY = 0.25F;
   static float orbitSegmentCount = 7.0F;
   static float orbitRiseFreqPi2 = (float) (Math.PI * 2);
   static float orbitRiseFreqMult = 1.5F;
   static float orbitRiseAmp = 0.12F;
   static float orbitTexBase = 0.32F;
   static float orbitTexAmp = 0.12F;
   static float orbitTexFreqPi2 = (float) (Math.PI * 2);
   static float orbitColorStep = 0.03F;
   static float orbitAlphaMult = 112.0F;
   BooleanSetting field_Lsg;
   float trailSegmentDiv;
   long rainbowPeriodMs;
   float rainbowPeriodMsF;
   float rainbowSaturation;
   static float rainbowHueBaseColor = 140.0F;
   static float ghostAlphaBase = 48.0F;
   static float ghostAnimFreq = 0.28F;
   static float ghostAnimPhasePi2 = (float) (Math.PI * 2);
   static float ghostSwingFreqPi = (float) Math.PI;
   static float ghostSwingAmp = 0.32F;
   static float ghostLimbDecay = 0.65F;
   static float ghostPitchOscAmp = 5.5F;
   static float ghostLegDecay = 14.0F;
   static float ghostBodyRotFreqPi = (float) Math.PI;
   static float ghostBodyRotAmp = 0.08F;
   static float ghostRightArmDecay1 = 0.72F;
   static float ghostRightArmOscAmp = 0.05F;
   static float ghostLeftArmDecay1 = 0.72F;
   static float ghostLeftArmOscAmp = 0.05F;
   static float ghostRightArmZDecay = 0.18F;
   static float ghostLeftArmZDecay = 0.18F;
   static float ghostRightLegDecay = 0.35F;
   static float ghostLeftLegDecay = 0.35F;
   static float trailMinAlpha = 0.01F;
   static float trailSegmentCountF = 32.0F;
   static float trailFreqPi2A = (float) (Math.PI * 2);
   static float trailFreqPi2B = (float) (Math.PI * 2);
   static float trailSpeedMult = 2.8F;
   static float trailFreqPi2C = (float) (Math.PI * 2);
   static float trailFreqScale = 1.28F;
   static float trailOffsetPi2 = (float) (Math.PI * 2);
   static float trailOffsetDiv = 3.0F;
   static float trailBaseRadius = 0.34F;
   static float trailRadiusAmp = 0.16F;
   static float trailRadiusFreqPi = (float) Math.PI;
   static float trailRadiusGrowth = 0.42F;
   static double trailYOffset = 0.06;
   static double trailYGrowth = 0.36;
   static float trailAlphaStep = 0.08F;
   static float trailAlphaDecay = 0.35F;
   static float trailAlphaMult = 118.0F;
   FloatSliderSetting ghostAlphaSetting;
   static float glowAlphaMin = 0.01F;
   static float glowAlphaMult = 255.0F;
   static float glowColorBright = 0.44F;
   static float glowColorSat = 0.98F;
   static float glowSizeBase = 0.9375F;
   static float glowSizeFreqPi = (float) Math.PI;
   static float glowSizeAmp = 0.035F;
   float childScaleFactor;
   3弟 slimModel;
   3弟 slimModelGlow = new 3弟(0.0F, false);
   static float glowEnergyAlphaMin = 0.01F;
   static float glowEnergyBaseAlpha = 0.78F;
   static float glowEnergyAmp = 0.22F;
   static float glowEnergyFreqPi2 = (float) (Math.PI * 2);
   static float glowEnergyPhasePi2 = (float) (Math.PI * 2);
   static float glowEnergyFadeBase = 1.025F;
   static float glowEnergyFadeMult = 0.055F;
   3弟 normalModel;
   3弟 normalModelGlow;
   static float glowEnergyUSpeed = 0.18F;
   static float glowEnergyVSpeed = 0.12F;
   static float riseCurveExp = 3.0F;
   static float normalModelScale = 0.18F;
   static float slimModelScale = 0.18F;
   static String LIFETIME_LABEL = "Life time";
   static float lifetimeDefault = 1450.0F;
   static float lifetimeMin = 550.0F;
   static float lifetimeMax = 3000.0F;
   static float lifetimeStep = 50.0F;
   static String LIFETIME_SHORT_LABEL = "Life";
   FloatSliderSetting lifetimeSetting;
   static String RISE_HEIGHT_LABEL = "Rise height";
   static float riseHeightDefault = 1.85F;
   static float riseHeightMin = 0.45F;
   static float riseHeightMax = 4.0F;
   static float riseHeightStep = 0.05F;
   static String RISE_LABEL = "Rise";
   FloatSliderSetting riseHeightSetting;
   static String GHOST_ALPHA_LABEL = "Ghost alpha";
   static float ghostAlphaDefault = 0.58F;
   static float ghostAlphaMin = 0.15F;
   static float ghostAlphaMax = 0.01F;
   static String ALPHA_LABEL = "Alpha";
   static String GLOW_POWER_LABEL = "Glow power";
   static float glowPowerDefault = 0.2F;
   static float glowPowerMax = 2.2F;
   static float glowPowerMin = 0.05F;
   static String GLOW_LABEL = "Glow";
   static String MAX_GHOSTS_LABEL = "Max ghosts";
   static float maxGhostsDefault = 7.0F;
   static float maxGhostsMax = 16.0F;
   static String MAX_LABEL = "Max";
   static String RAINBOW_GLOW_LABEL = "Rainbow glow";
   static String RAINBOW_LABEL = "Rainbow";
   static double risePowerCurve = 2.4;
   static float ghostRotFreqPi = (float) Math.PI;
   static float ghostRotSideAmp = 7.0F;
   static float ghostRotForwardOffset = 18.0F;
   static float ghostRotYawBase = 180.0F;
   static double ghostVerticalOffset = -1.501;

   private void onEntityRender(ЪЮ var1) {
      if (mc.player != null && mc.world != null && var1 instanceof ск) {
         ск var2 = (ск)var1;
         до var3 = mc.player.getLocationSkin();
         boolean var4 = SLIM_SKIN_TYPE.equals(mc.player.getSkinType());
         boolean var5 = true;
         boolean var6 = true;
         boolean var7 = true;
         boolean var8 = true;
         boolean var9 = true;
         boolean var10 = true;
         if (var2 instanceof Иц) {
            Иц var11 = (Иц)var2;
            var3 = var11.getLocationSkin();
            var4 = playerSkinType.equals(var11.getSkinType());
            var5 = var11.isWearing(54.HAT);
            var6 = var11.isWearing(54.JACKET);
            var7 = var11.isWearing(54.LEFT_SLEEVE);
            var8 = var11.isWearing(54.RIGHT_SLEEVE);
            var9 = var11.isWearing(54.LEFT_PANTS_LEG);
            var10 = var11.isWearing(54.RIGHT_PANTS_LEG);
         }

         float var18 = mc.getRenderPartialTicks();
         Ды var12 = this.getInterpolatedPos(var2, var18);
         float var13 = УХ.interpolateAngle(var18, var2.prevRenderYawOffset, var2.renderYawOffset);
         float var14 = УХ.interpolateAngle(var18, var2.prevRotationYawHead, var2.rotationYawHead) - var13;
         float var15 = УХ.lerp(var18, var2.prevRotationPitch, var2.rotationPitch);
         float var16 = УХ.lerp(var18, var2.prevLimbSwingAmount, var2.limbSwingAmount);
         float var17 = var2.limbSwing - var2.limbSwingAmount * (1.0F - var18);
         this.ghostList
            .add(
               new AnimationEntry(
                  this,
                  var2,
                  var3,
                  var4,
                  var2.isCrouching(),
                  var2.isChild(),
                  var12,
                  var13,
                  var14,
                  var15,
                  var17,
                  Math.min(var16, 1.0F),
                  var2.getSwingProgress(var18),
                  var2.getHeight(),
                  var5,
                  var6,
                  var7,
                  var8,
                  var9,
                  var10
               )
            );

         while (this.ghostList.size() > this.field_Lsgl.get().intValue()) {
            this.ghostList.remove(0);
         }
      }
   }

   private void onRenderTick(RenderEventContext var1) {
      if (mc.player != null && mc.world != null && !this.ghostList.isEmpty()) {
         this.ghostList.removeIf(AnimationEntry::isComplete);
         if (!this.ghostList.isEmpty()) {
            this.renderGhostModels(var1);
            this.renderWispParticles(var1);
            this.renderTrailLines(var1);
         }
      }
   }

   public static void initSkinTexture() {
      skinResourceLocation = new до(skinTexturePath);
   }

   private void setupWispRenderState() {
      RenderSystem.enableTexture();
      RenderSystem.clearDepth();
      RenderSystem.disableDepthTest();
      RenderSystem.enableScissor();
      RenderSystem.disableTexture();
      RenderSystem.setLineSmooth(false);
      RenderSystem.texParameter2i(770, 1);
      GL11.glEnable(2848);
      GL11.glLineWidth(lineWidth);
   }

   private void renderGhostModels(RenderEventContext var1) {
      MatrixStack var2 = var1.getMatrixStack();
      Ды var3 = var1.getPosition().getProjectedView();
      Т3 var4 = null;
      this.setupGhostRenderState();
      mc.getTextureManager().bindTexture(skinResourceLocation);
      var4 = mc.getTextureManager().getTexture(skinResourceLocation);
      if (var4 != null) {
         var4.setBlurMipmap(true, false);
      }

      Я3 var5 = Я3.getInstance();
      ЖБ var6 = var5.getBuffer();
      var6.begin(7, лМ.POSITION_TEX_COLOR);

      for (AnimationEntry var8 : this.ghostList) {
         float var9 = var8.getRawProgress();
         float var10 = var8.getEasedProgress();
         if (!(var10 <= minAlphaThreshold)) {
            float var11 = this.computeRiseHeight(var9);
            float var12 = this.glowPowerSetting.get().floatValue();
            float var13 = particleBaseSize + УХ.sin(var9 * particleRiseCyclePi * 2.0F + var8.randomSeed * particlePhaseFreq) * particleSwayAmp;
            Ды var14 = var8.animationDef.add(0.0, (double)var11, 0.0);
            int var15 = this.getGhostColor(var8, var9, alphaLayer1 * var10 * var12);
            int var16 = this.getGhostColor(var8, var9 + particleStepU, alphaLayer2 * var10 * var12);
            this.renderBillboardParticle(var2, var6, var3, var14.add(0.0, (double)var8.duration * riseYFactor1, 0.0), texU1 * var13, var15);
            this.renderBillboardParticle(var2, var6, var3, var14.add(0.0, (double)var8.duration * riseYFactor2, 0.0), texU2 * var13, var16);
            this.renderBillboardParticle(
               var2,
               var6,
               var3,
               var14.add(0.0, riseYBase, 0.0),
               texV1 * (1.0F + var9 * particleSizeMult),
               this.getGhostColor(var8, var9 + particleStepAdd, alphaLayer3 * var10 * var12)
            );

            for (int var17 = 0; var17 < 8; var17++) {
               float var18 = var8.randomSeed * orbitFreqPi2 + var9 * orbitSpeedMult * orbitAngleMult + (float)var17 * orbitSegmentsPi2 / orbitSegmentsDivisor;
               float var19 = orbitBaseRadius + orbitRadiusAmp * УХ.sin(var9 * orbitRadiusFreqPi2 + (float)var17);
               float var20 = orbitStartY
                  + var8.duration * ((float)var17 / orbitSegmentCount)
                  + УХ.sin(var9 * orbitRiseFreqPi2 * orbitRiseFreqMult + (float)var17) * orbitRiseAmp;
               Ды var21 = var14.add((double)(УХ.cos(var18) * var19), (double)var20, (double)(УХ.sin(var18) * var19));
               float var22 = orbitTexBase + orbitTexAmp * УХ.sin(var18 + var9 * orbitTexFreqPi2);
               this.renderBillboardParticle(
                  var2, var6, var3, var21, var22, this.getGhostColor(var8, var9 + (float)var17 * orbitColorStep, orbitAlphaMult * var10 * var12)
               );
            }
         }
      }

      var5.draw();
      if (var4 != null) {
         var4.restoreLastBlurMipmap();
      }

      this.restoreWispRenderState();
   }

   private int getGhostColor(AnimationEntry var1, float var2, float var3) {
      int var4 = УХ.clamp((int)var3, 0, 255);
      if (this.field_Lsg.getValue()) {
         float var5 = (var1.randomSeed + var2 * trailSegmentDiv + (float)(System.currentTimeMillis() % rainbowPeriodMs) / rainbowPeriodMsF) % 1.0F;
         int var6 = Color.HSBtoRGB(var5, rainbowSaturation, 1.0F);
         return ColorUtil.setAlpha(var6, var4);
      } else {
         return ColorUtil.setAlpha(ColorUtil.getDefaultColor(var2 * rainbowHueBaseColor), var4);
      }
   }

   private void applyModelAnimations(3弟 var1, AnimationEntry var2, float var3) {
      float var4 = (float)(System.currentTimeMillis() - var2.startTimeMs) / ghostAlphaBase;
      float var5 = this.computeRiseCurve(var3);
      float var6 = УХ.sin(var4 * ghostAnimFreq + var2.randomSeed * ghostAnimPhasePi2);
      var1.setVisible(true);
      var1.isChild = var2.flag2;
      var1.isSitting = false;
      var1.isSneak = var2.flag1;
      var1.swingProgress = УХ.clamp(var2.param5 * (1.0F - var3) + УХ.sin(var3 * ghostSwingFreqPi) * ghostSwingAmp, 0.0F, 1.0F);
      var1.rightArmPose = лЮ.EMPTY;
      var1.leftArmPose = лЮ.EMPTY;
      var1.setLivingAnimations(var2.easeOutCurve, var2.param3, var2.param4, mc.getRenderPartialTicks());
      var1.setRotationAngles(
         var2.easeOutCurve,
         var2.param3 + var3 * 2.0F,
         var2.param4 * (1.0F - var3 * ghostLimbDecay),
         var4,
         var2.param1 + var6 * ghostPitchOscAmp,
         var2.param2 - var5 * ghostLegDecay
      );
      var1.bipedBody.rotateAngleY = var1.bipedBody.rotateAngleY + УХ.sin(var3 * ghostBodyRotFreqPi) * ghostBodyRotAmp;
      var1.bipedRightArm.rotateAngleX = var1.bipedRightArm.rotateAngleX - (var5 * ghostRightArmDecay1 + var6 * ghostRightArmOscAmp);
      var1.bipedLeftArm.rotateAngleX = var1.bipedLeftArm.rotateAngleX - (var5 * ghostLeftArmDecay1 - var6 * ghostLeftArmOscAmp);
      var1.bipedRightArm.rotateAngleZ = var1.bipedRightArm.rotateAngleZ + var5 * ghostRightArmZDecay;
      var1.bipedLeftArm.rotateAngleZ = var1.bipedLeftArm.rotateAngleZ - var5 * ghostLeftArmZDecay;
      var1.bipedRightLeg.rotateAngleX = var1.bipedRightLeg.rotateAngleX * (1.0F - var5 * ghostRightLegDecay);
      var1.bipedLeftLeg.rotateAngleX = var1.bipedLeftLeg.rotateAngleX * (1.0F - var5 * ghostLeftLegDecay);
      var1.bipedHeadwear.copyModelAngles(var1.bipedHead);
      var1.bipedBodyWear.copyModelAngles(var1.bipedBody);
      var1.bipedRightArmwear.copyModelAngles(var1.bipedRightArm);
      var1.bipedLeftArmwear.copyModelAngles(var1.bipedLeftArm);
      var1.bipedRightLegwear.copyModelAngles(var1.bipedRightLeg);
      var1.bipedLeftLegwear.copyModelAngles(var1.bipedLeftLeg);
      var1.bipedHeadwear.showModel = var2.flag3;
      var1.bipedBodyWear.showModel = var2.flag4;
      var1.bipedLeftArmwear.showModel = var2.flag5;
      var1.bipedRightArmwear.showModel = var2.flag6;
      var1.bipedLeftLegwear.showModel = var2.flag7;
      var1.bipedRightLegwear.showModel = var2.flag8;
   }

   private void renderTrailLines(RenderEventContext var1) {
      MatrixStack var2 = var1.getMatrixStack();
      Ды var3 = var1.getPosition().getProjectedView();
      this.setupWispRenderState();
      Я3 var4 = Я3.getInstance();
      ЖБ var5 = var4.getBuffer();
      var5.begin(1, лМ.POSITION_COLOR);

      for (AnimationEntry var7 : this.ghostList) {
         float var8 = var7.getRawProgress();
         float var9 = var7.getEasedProgress();
         if (!(var9 <= trailMinAlpha)) {
            float var10 = this.computeRiseHeight(var8);
            Ды var11 = var7.animationDef.add(0.0, (double)var10, 0.0);

            for (int var12 = 0; var12 < 3; var12++) {
               Ды var13 = null;

               for (int var14 = 0; var14 <= 32; var14++) {
                  float var15 = (float)var14 / trailSegmentCountF;
                  float var16 = var7.randomSeed * trailFreqPi2A
                     + var8 * trailFreqPi2B * trailSpeedMult
                     + var15 * trailFreqPi2C * trailFreqScale
                     + (float)var12 * trailOffsetPi2 / trailOffsetDiv;
                  float var17 = (trailBaseRadius + trailRadiusAmp * УХ.sin(var15 * trailRadiusFreqPi)) * (1.0F + var8 * trailRadiusGrowth);
                  Ды var18 = var11.add(
                     (double)(УХ.cos(var16) * var17),
                     trailYOffset + (double)(var7.duration * var15) + (double)var8 * trailYGrowth,
                     (double)(УХ.sin(var16) * var17)
                  );
                  if (var13 != null) {
                     int var19 = this.getGhostColor(
                        var7,
                        var8 + var15 * trailAlphaStep,
                        (1.0F - var15 * trailAlphaDecay) * var9 * trailAlphaMult * this.glowPowerSetting.get().floatValue()
                     );
                     this.renderLineBetween(var2, var5, var3, var13, var18, var19);
                  }

                  var13 = var18;
               }
            }
         }
      }

      var4.draw();
      this.restoreTrailRenderState();
   }

   private void renderModelPart(3弟 var1, MatrixStack var2, 5г var3, int var4, float var5, float var6, float var7, float var8) {
      this.renderSinglePart(var1.bipedHead, var2, var3, var4, var5, var6, var7, var8);
      this.renderSinglePart(var1.bipedHeadwear, var2, var3, var4, var5, var6, var7, var8);
      this.renderSinglePart(var1.bipedBody, var2, var3, var4, var5, var6, var7, var8);
      this.renderSinglePart(var1.bipedBodyWear, var2, var3, var4, var5, var6, var7, var8);
      this.renderSinglePart(var1.bipedRightArm, var2, var3, var4, var5, var6, var7, var8);
      this.renderSinglePart(var1.bipedRightArmwear, var2, var3, var4, var5, var6, var7, var8);
      this.renderSinglePart(var1.bipedLeftArm, var2, var3, var4, var5, var6, var7, var8);
      this.renderSinglePart(var1.bipedLeftArmwear, var2, var3, var4, var5, var6, var7, var8);
      this.renderSinglePart(var1.bipedRightLeg, var2, var3, var4, var5, var6, var7, var8);
      this.renderSinglePart(var1.bipedRightLegwear, var2, var3, var4, var5, var6, var7, var8);
      this.renderSinglePart(var1.bipedLeftLeg, var2, var3, var4, var5, var6, var7, var8);
      this.renderSinglePart(var1.bipedLeftLegwear, var2, var3, var4, var5, var6, var7, var8);
   }

   private void renderSinglePart(ЭЩ var1, MatrixStack var2, 5г var3, int var4, float var5, float var6, float var7, float var8) {
      var1.render(var2, var3, var4, Ощ.NO_OVERLAY, var5, var6, var7, var8);
   }

   private void renderWispParticles(RenderEventContext var1) {
      MatrixStack var2 = var1.getMatrixStack();
      Ды var3 = var1.getPosition().getProjectedView();
      _щ var4 = mc.getRenderTypeBuffers().getBufferSource();

      for (AnimationEntry var6 : this.ghostList) {
         float var7 = var6.getRawProgress();
         float var8 = var6.getEasedProgress();
         float var9 = var8 * this.ghostAlphaSetting.get().floatValue();
         if (!(var9 <= glowAlphaMin)) {
            int var10 = this.getGhostColor(var6, var7, glowAlphaMult);
            float[] var11 = this.getColorComponents(var10, glowColorBright, glowColorSat);
            float var12 = this.computeRiseHeight(var7);
            float var13 = (glowSizeBase + УХ.sin(var7 * glowSizeFreqPi) * glowSizeAmp) * (var6.flag2 ? childScaleFactor : 1.0F);
            this.renderGhostEntity(
               var2,
               var4,
               var6,
               var3,
               var12,
               var13,
               var6.flag0 ? this.slimModel : this.slimModelGlow,
               Аж.getEntityTranslucent(var6.target),
               var11[0],
               var11[1],
               var11[2],
               var9
            );
            float var14 = Math.min(1.0F, var8 * this.glowPowerSetting.get().floatValue());
            if (var14 > glowEnergyAlphaMin) {
               float var15 = glowEnergyBaseAlpha + glowEnergyAmp * УХ.sin(var7 * glowEnergyFreqPi2 * 2.0F + var6.randomSeed * glowEnergyPhasePi2);
               float[] var16 = this.getColorComponents(var10, 0.0F, 1.0F);
               this.renderGhostEntity(
                  var2,
                  var4,
                  var6,
                  var3,
                  var12,
                  var13 * (glowEnergyFadeBase + (1.0F - var8) * glowEnergyFadeMult),
                  var6.flag0 ? this.normalModel : this.normalModelGlow,
                  Аж.getEnergySwirl(var6.target, var7 * glowEnergyUSpeed + var6.randomSeed, -var7 * glowEnergyVSpeed),
                  var16[0] * var14 * var15,
                  var16[1] * var14 * var15,
                  var16[2] * var14 * var15,
                  var14
               );
            }
         }
      }

      var4.finish();
      RenderSystem.enableScissor();
      RenderSystem.setLineSmooth(true);
      RenderSystem.setupDefaultBlendFunc();
      RenderSystem.disableScissorTest();
      RenderSystem.clearBuffer();
      RenderSystem.enableLighting();
      RenderSystem.enableCull();
   }

   @Override
   protected void onDisable() {
      this.ghostList.clear();
      super.onDisable();
   }

   private float[] getColorComponents(int var1, float var2, float var3) {
      float var4 = ColorUtil.getRedRaw(var1);
      float var5 = ColorUtil.getGreenF(var1);
      float var6 = ColorUtil.getBlueF(var1);
      return new float[]{УХ.clamp(var2 + var4 * var3, 0.0F, 1.0F), УХ.clamp(var2 + var5 * var3, 0.0F, 1.0F), УХ.clamp(var2 + var6 * var3, 0.0F, 1.0F)};
   }

   private void renderTexturedQuad(MatrixStack var1, ЖБ var2, float var3, float var4, float var5, float var6, int var7) {
      Ф8 var8 = var1.peek().getKey();
      int var9 = ColorUtil.getRed(var7);
      int var10 = ColorUtil.getGreen(var7);
      int var11 = ColorUtil.getBlue(var7);
      int var12 = ColorUtil.getAlphaChannel(var7);
      var2.Х(var8, var3, var4 + var6, 0.0F).tex(0.0F, 1.0F).color(var9, var10, var11, var12).endVertex();
      var2.Х(var8, var3 + var5, var4 + var6, 0.0F).tex(1.0F, 1.0F).color(var9, var10, var11, var12).endVertex();
      var2.Х(var8, var3 + var5, var4, 0.0F).tex(1.0F, 0.0F).color(var9, var10, var11, var12).endVertex();
      var2.Х(var8, var3, var4, 0.0F).tex(0.0F, 0.0F).color(var9, var10, var11, var12).endVertex();
   }

   private void restoreWispRenderState() {
      RenderSystem.clearColor(1.0F, 1.0F, 1.0F, 1.0F);
      RenderSystem.texParameter2i(770, 771);
      RenderSystem.framebufferTextureTarget(7424);
      RenderSystem.setLineSmooth(true);
      RenderSystem.enableScissor();
      RenderSystem.enableLighting();
      RenderSystem.clearBuffer();
      RenderSystem.enableCull();
   }

   private float computeRiseCurve(float var1) {
      var1 = УХ.clamp(var1, 0.0F, 1.0F);
      return var1 * var1 * (riseCurveExp - 2.0F * var1);
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof EntityConsumerNode) {
         EntityConsumerNode var2 = (EntityConsumerNode)var1;
         this.onEntityRender(var2.target);
      } else if (var1 instanceof RenderEventContext) {
         RenderEventContext var3 = (RenderEventContext)var1;
         this.onRenderTick(var3);
      }
   }

   private void restoreTrailRenderState() {
      GL11.glLineWidth(1.0F);
      GL11.glDisable(2848);
      RenderSystem.texParameter2i(770, 771);
      RenderSystem.setLineSmooth(true);
      RenderSystem.enableLighting();
      RenderSystem.enableScissor();
      RenderSystem.disableScissorTest();
      RenderSystem.clearBuffer();
      RenderSystem.enableCull();
   }

   public GhostTrailModule() {
      this.slimModel = new 3弟(0.0F, true);
      this.normalModelGlow = new 3弟(normalModelScale, false);
      this.normalModel = new 3弟(slimModelScale, true);
      this.lifetimeSetting = new FloatSliderSetting(LIFETIME_LABEL, lifetimeDefault, lifetimeMin, lifetimeMax, lifetimeStep, LIFETIME_SHORT_LABEL);
      this.riseHeightSetting = new FloatSliderSetting(RISE_HEIGHT_LABEL, riseHeightDefault, riseHeightMin, riseHeightMax, riseHeightStep, RISE_LABEL);
      this.ghostAlphaSetting = new FloatSliderSetting(GHOST_ALPHA_LABEL, ghostAlphaDefault, ghostAlphaMin, 1.0F, ghostAlphaMax, ALPHA_LABEL);
      this.glowPowerSetting = new FloatSliderSetting(GLOW_POWER_LABEL, 1.0F, glowPowerDefault, glowPowerMax, glowPowerMin, GLOW_LABEL);
      this.field_Lsgl = new FloatSliderSetting(MAX_GHOSTS_LABEL, maxGhostsDefault, 1.0F, maxGhostsMax, 1.0F, MAX_LABEL);
      this.field_Lsg = new BooleanSetting(RAINBOW_GLOW_LABEL, false, RAINBOW_LABEL);
      this.addSettings(
         new AbstractModuleSetting[]{
            this.lifetimeSetting, this.riseHeightSetting, this.ghostAlphaSetting, this.glowPowerSetting, this.field_Lsgl, this.field_Lsg
         }
      );
   }

   private float computeRiseHeight(float var1) {
      return this.riseHeightSetting.get().floatValue() * (1.0F - (float)Math.pow((double)(1.0F - var1), risePowerCurve));
   }

   private void setupGhostRenderState() {
      RenderSystem.disableScissorTest();
      RenderSystem.clearDepth();
      RenderSystem.disableDepthTest();
      RenderSystem.enableLineSmooth();
      RenderSystem.disableTexture();
      RenderSystem.setLineSmooth(false);
      RenderSystem.framebufferTextureTarget(7425);
      RenderSystem.copyTexSubImage2D(770, 1, 0, 1);
      RenderSystem.clearColor(1.0F, 1.0F, 1.0F, 1.0F);
   }

   private void renderGhostEntity(
      MatrixStack var1, ЫК var2, AnimationEntry var3, Ды var4, float var5, float var6, 3弟 var7, Аж var8, float var9, float var10, float var11, float var12
   ) {
      Ды var13 = var3.animationDef.add(0.0, (double)var5, 0.0);
      float var14 = var3.getRawProgress();
      float var15 = УХ.sin(var14 * ghostRotFreqPi) * ghostRotSideAmp + var14 * ghostRotForwardOffset;
      var1.push();
      var1.translate(var13.x - var4.x, var13.y - var4.y, var13.z - var4.z);
      var1.multiply(0с.YP.rotationDegrees(ghostRotYawBase - var3.param0 + var15));
      var1.scale(-var6, -var6, var6);
      var1.translate(0.0, ghostVerticalOffset, 0.0);
      this.applyModelAnimations(var7, var3, var14);
      this.renderModelPart(var7, var1, var2.getBuffer(var8), 4Щ.MAX_BRIGHTNESS, var9, var10, var11, var12);
      var1.pop();
   }

   private void renderBillboardParticle(MatrixStack var1, ЖБ var2, Ды var3, Ды var4, float var5, int var6) {
      var1.push();
      var1.translate(var4.x - var3.x, var4.y - var3.y, var4.z - var3.z);
      var1.multiply(mc.getRenderManager().getCameraOrientation());
      this.renderTexturedQuad(var1, var2, -var5 / 2.0F, -var5 / 2.0F, var5, var5, var6);
      var1.pop();
   }

   private Ды getInterpolatedPos(ЪЮ var1, float var2) {
      return new Ды(
         УХ.lerp((double)var2, var1.lastTickPosX, var1.getPosX()),
         УХ.lerp((double)var2, var1.lastTickPosY, var1.getPosY()),
         УХ.lerp((double)var2, var1.lastTickPosZ, var1.getPosZ())
      );
   }

   private void renderLineBetween(MatrixStack var1, ЖБ var2, Ды var3, Ды var4, Ды var5, int var6) {
      Ф8 var7 = var1.peek().getKey();
      int var8 = ColorUtil.getRed(var6);
      int var9 = ColorUtil.getGreen(var6);
      int var10 = ColorUtil.getBlue(var6);
      int var11 = ColorUtil.getAlphaChannel(var6);
      var2.Х(var7, (float)(var4.x - var3.x), (float)(var4.y - var3.y), (float)(var4.z - var3.z)).color(var8, var9, var10, var11).endVertex();
      var2.Х(var7, (float)(var5.x - var3.x), (float)(var5.y - var3.y), (float)(var5.z - var3.z)).color(var8, var9, var10, var11).endVertex();
   }

   static {
      юз = 0.0F;
   }
}
