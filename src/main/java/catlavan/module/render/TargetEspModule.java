package catlavan.module.render;

import catlavan.config.AbstractModuleSetting;
import catlavan.config.BooleanSetting;
import catlavan.config.FloatSliderSetting;
import catlavan.config.ModeSetting;
import catlavan.event.Event;
import catlavan.event.RenderEventContext;
import catlavan.event.RenderEventData;
import catlavan.module.Module;
import catlavan.module.combat.KillAuraModule;
import catlavan.render.MatrixStack;
import catlavan.render.RenderSystem;
import catlavan.render.RenderUtil;
import catlavan.util.ColorUtil;
import catlavan.util.MathUtil;
import catlavan.util.McContextHolder;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArrayList;
import org.lwjgl.opengl.GL11;
import sg.0с;
import sg.Ды;
import sg.ЖБ;
import sg.Ж必;
import sg.ЙМ;
import sg.П诶;
import sg.Т3;
import sg.ТЙ;
import sg.УТ;
import sg.УХ;
import sg.Ф8;
import sg.ЪЮ;
import sg.Юп;
import sg.Я3;
import sg.до;
import sg.жм;
import sg.лМ;
import sg.ск;
import sg.ъЬ;
import sg.西ж;

public class TargetEspModule extends Module implements McContextHolder {
   float glowBaseAlpha;
   float glowPulseAmplitude;
   float glowPulseFrequency;
   float rhombusColorBlendA;
   float rhombusColorBlendB;
   float crystalWidthScaleA;
   float crystalHeightScaleA;
   float crystalWidthScaleB;
   float crystalHeightScaleB;
   static String MODE_SETTING_LABEL_RU = "Мод";
   static String MODE_SETTING_KEY = "Mode";
   static String MODE_NORMAL_VALUE = "Обычный";
   static String MODE_ON_AIM_VALUE;
   static String AIM_ESP_VALUE;
   static String HEIGHT_SETTING_LABEL_RU;
   static String TRAIL_HEIGHT_DEFAULT_MIN;
   ModeSetting settingsContainer;
   static String TRAIL_HEIGHT_DEFAULT_MAX = "При наведении";
   static String TRAIL_HEIGHT_SETTING_KEY = "Aim ESP";
   BooleanSetting aimEspToggleSetting;
   static String HEIGHT_SETTING_LABEL = "Высота";
   static float trailHeightDefaultMin = 0.5F;
   static float trailHeightDefaultMax = 5.0F;
   static float trailHeightStep = 0.1F;
   static String TRAIL_HEIGHT_SETTING_KEY2 = "Trail height";
   FloatSliderSetting trailHeightSetting;
   static long RANDOM_SEED = 123123222L;
   Random random;
   CopyOnWriteArrayList trailParticles;
   float trailRotation;
   long lastUpdateTime;
   float rotationSpeed;
   float rotationAngle;
   boolean rotatingForward;
   ТЙ glowFadeAnimation;
   ТЙ rhombusFadeAnimation;
   ТЙ hurtFlashAnimation;
   ТЙ crystalFadeAnimation;
   String MODE_NORMAL_KEY;
   до espGlowTexture;
   static 西ж mc;
   ск currentTarget;
   static String MODE_NORMAL_MATCH = "Обычный";
   float glowTimeMod;
   float particlePointSize;
   static int EXCLUDED_ENTITY_ID = 14881488;
   float crystalAngleBase;
   float crystalAngleStep;
   float crystalAngleRange;
   float crystalRadiusWidthBase;
   float crystalRadiusWidthStep;
   float crystalRadiusHeightBase;
   float crystalRadiusSinAmplitude;
   float crystalRadiusSinFreq;
   float crystalVertOffsetWidthBase;
   float crystalVertOffsetWidthStep;
   float crystalVertOffsetSinAmplitude;
   float crystalVertOffsetSinFreq;
   float crystalVertOffsetSinStep;
   float crystalSizeBase;
   float crystalSizeAmplitude;
   float crystalSizeFreq;
   float crystalSizeScale;
   float crystalColor0AngleStep;
   float crystalColor0TimeFreq;
   float crystalColor0AlphaMax;
   float crystalColor1SizeScale;
   float crystalColor1AngleStep;
   float crystalColor1TimeFreq;
   float crystalColor1AlphaMax;
   float crystalColor2SizeScale;
   float crystalColor2AngleStep;
   float crystalColor2TimeFreq;
   float crystalColor2AlphaMax;
   float crystalRing2AngleBase;
   float crystalRing2AngleStep;
   float crystalRing2StepBase;
   float crystalRing2RadiusWidth;
   float crystalRing2OffsetBase;
   float crystalRing2OffsetSin;
   float crystalRing2HeightWidthBase;
   float crystalRing2HeightWidthStep;
   float crystalRing2HeightCosAmp;
   float crystalRing2HeightCosFreq;
   float crystalRing2SizeBase;
   float crystalRing2SizeAmp;
   float crystalRing2SizeFreq;
   float crystalRing2ColorScale;
   float crystalRing2ColorAngleStep;
   float crystalRing2ColorTimeFreq;
   float crystalRing2ColorAlphaMax;
   static float rotationIncrement = 0.01F;
   static double rotationMaxDouble = 2.3;
   static float rotationMaxFloat = 2.3F;
   static float rotationDecrement = 0.01F;
   static double rotationMinDouble = -2.3;
   float rotationMinFloat;
   static float ROTATION_WRAP_OFFSET = 360.0F;
   static float ROTATION_WRAP_MOD = 360.0F;
   float minVisibilityThreshold;
   long CYCLE_DURATION_MS;
   float TIME_DIVISOR;
   float maxAlphaFactor;
   float ghostAngleBase;
   float ghostAngleStep;
   float ghostAngleRange;
   float ghostRadiusWidthBase;
   float ghostRadiusWidthStep;
   float ghostRadiusOffsetBase;
   float ghostRadiusSinAmp;
   float ghostRadiusSinFreq;
   float ghostHeightWidthBase;
   float ghostHeightWidthStep;
   float ghostHeightSinAmp;
   float ghostHeightSinFreq;
   float ghostHeightSinStep;
   float ghostSizeBase;
   float ghostSizeStep;
   float ghostSizeSinAmp;
   float ghostSizeSinFreq;
   float ghostColorAngleStep;
   float ghostColorTimeFreq;
   float ghostRotSpeedBase;
   float ghostRotSpeedStep;
   float ghostRotAngleStep;
   float ghostParticleWidthX;
   float ghostParticleWidthY;
   float ghostRing2AngleBase;
   float ghostRing2AngleStep;
   float ghostRing2StepBase;
   float ghostRing2RadiusWidth;
   float ghostRing2OffsetBase;
   float ghostRing2OffsetSin;
   float ghostRing2HeightWidthBase;
   float ghostRing2HeightWidthStep;
   float ghostRing2HeightCosAmp;
   float ghostRing2HeightCosFreq;
   float ghostRing2RotSpeed;
   float ghostRing2RotStep;
   float ghostRing2SizeWidthBase;
   float ghostRing2SizeWidthStep;
   float ghostRing2AlphaMax;
   static String MODE_NORMAL_MATCH2 = "Обычный";
   static double ALPHA_SCALE_DOUBLE = 255.0;
   static double HURT_SIN_FACTOR = Math.PI / 10;
   static float glowHueBase = 90.0F;
   static float glowIconScale = 0.17F;
   static double hurtFlashScale = 0.04F;
   static String TARGET_GLOW_TEXTURE_PATH;
   static float glowQuadX1 = 4.5F;
   static float glowQuadX2 = 4.5F;
   static float glowQuadX3 = 4.5F;
   static float glowQuadY1 = -4.5F;
   static float glowQuadY2 = -4.5F;
   static float glowQuadY3 = -4.5F;
   static float glowQuadX4 = -4.5F;
   static float glowQuadY4 = 4.5F;
   float ghostAlphaMax;
   float DELTA_TIME_DIVISOR;
   float TRAIL_ROTATION_SPEED;
   String ESP_GLOW_TEXTURE_PATH;
   float trailAngleStep;
   float trailRadiusX;
   float trailRadiusY;
   double trailVerticalPower;
   float trailVertSinAmp;
   float trailVertSinFreq;
   float trailVertLayerOffset;
   float trailScaleBase;
   float trailScaleDivisor;
   double trailAlpha0;
   double trailAlpha1;
   double trailAlpha2;
   double trailAlpha3;
   float crystalDiamondBlend;
   float crystalDiamondCornerX1;
   float crystalDiamondCornerY1;
   float crystalDiamondCornerX2;
   float crystalDiamondCornerY2;
   float crystalDiamondCornerX3;
   float crystalDiamondCornerY3;
   float crystalDiamondCornerX4;
   float crystalDiamondCornerY4;
   static String MODE_NORMAL_TRAIL_KEY = "Обычный";
   static String MODE_NORMAL_PARTICLE_KEY = "Обычный";
   static String MODE_GHOSTS_KEY = "Призраки";
   static String MODE_RHOMBUS_KEY = "Ромб";
   static String MODE_CRYSTALS_KEY = "Кристаллы";

   private int computeCrystalColor(float var1, int var2) {
      int var3 = ColorUtil.getDefaultColor(var1);
      int var4 = ColorUtil.method6692(var3, var2);
      return ColorUtil.lerpColorsF(var4, ColorUtil.method5926(255, 255, 255, var2), glowBaseAlpha + glowPulseAmplitude * УХ.sin(var1 * glowPulseFrequency));
   }

   private void method3612(ЖБ var1, Я3 var2, MatrixStack var3, float var4, float var5, int var6, int var7) {
      int var8 = ColorUtil.getAlphaChannel(var6);
      int var9 = ColorUtil.lerpColorsF(ColorUtil.method5926(255, 255, 255, var8), var6, rhombusColorBlendA);
      int var10 = ColorUtil.lerpColorsF(ColorUtil.method5926(235, 238, 255, var8), var6, rhombusColorBlendB);
      int var11 = ColorUtil.method5926(255, 255, 255, var8);
      var1.begin(4, лМ.POSITION_COLOR);
      if ((var7 & 1) == 0) {
         this.method2571(var1, var3, 0.0F, var5, 0.0F, var11);
         this.method2571(var1, var3, -var4, 0.0F, 0.0F, var9);
         this.method2571(var1, var3, 0.0F, -var5, 0.0F, var10);
         this.method2571(var1, var3, 0.0F, var5, 0.0F, var11);
         this.method2571(var1, var3, 0.0F, -var5, 0.0F, var10);
         this.method2571(var1, var3, var4, 0.0F, 0.0F, var9);
      } else {
         float var12 = var4 * crystalWidthScaleA;
         float var13 = var5 * crystalHeightScaleA;
         this.method2571(var1, var3, -var12, var13, 0.0F, var11);
         this.method2571(var1, var3, -var12, -var13, 0.0F, var10);
         this.method2571(var1, var3, var12, -var13, 0.0F, var9);
         this.method2571(var1, var3, -var12, var13, 0.0F, var11);
         this.method2571(var1, var3, var12, -var13, 0.0F, var9);
         this.method2571(var1, var3, var12, var13, 0.0F, var11);
      }

      var2.draw();
      var1.begin(1, лМ.POSITION_COLOR);
      int var15 = ColorUtil.method5926(255, 255, 255, var8);
      if ((var7 & 1) == 0) {
         this.method8554(var1, var3, 0.0F, var5, -var4, 0.0F, var15);
         this.method8554(var1, var3, -var4, 0.0F, 0.0F, -var5, var15);
         this.method8554(var1, var3, 0.0F, -var5, var4, 0.0F, var15);
         this.method8554(var1, var3, var4, 0.0F, 0.0F, var5, var15);
      } else {
         float var16 = var4 * crystalWidthScaleB;
         float var14 = var5 * crystalHeightScaleB;
         this.method8554(var1, var3, -var16, var14, -var16, -var14, var15);
         this.method8554(var1, var3, -var16, -var14, var16, -var14, var15);
         this.method8554(var1, var3, var16, -var14, var16, var14, var15);
         this.method8554(var1, var3, var16, var14, -var16, var14, var15);
      }

      var2.draw();
   }

   public TargetEspModule() {
      this.settingsContainer = new ModeSetting(
         MODE_SETTING_LABEL_RU, MODE_SETTING_KEY, MODE_NORMAL_VALUE, MODE_ON_AIM_VALUE, AIM_ESP_VALUE, HEIGHT_SETTING_LABEL_RU, TRAIL_HEIGHT_DEFAULT_MIN
      );
      this.aimEspToggleSetting = new BooleanSetting(TRAIL_HEIGHT_DEFAULT_MAX, false, TRAIL_HEIGHT_SETTING_KEY);
      this.trailHeightSetting = new FloatSliderSetting(
            HEIGHT_SETTING_LABEL, 2.0F, trailHeightDefaultMin, trailHeightDefaultMax, trailHeightStep, TRAIL_HEIGHT_SETTING_KEY2
         )
         .withSupplier(() -> this.settingsContainer.is(MODE_NORMAL_MATCH2));
      this.random = new Random(RANDOM_SEED);
      this.trailParticles = new CopyOnWriteArrayList();
      this.trailRotation = 0.0F;
      this.lastUpdateTime = System.currentTimeMillis();
      this.rotationSpeed = 0.0F;
      this.rotationAngle = 0.0F;
      this.rotatingForward = false;
      this.glowFadeAnimation = new Ж必(300, 1.0, ъЬ.BACKWARDS);
      this.rhombusFadeAnimation = new Ж必(300, 1.0, ъЬ.BACKWARDS);
      this.hurtFlashAnimation = new Ж必(200, 1.0, ъЬ.BACKWARDS);
      this.crystalFadeAnimation = new Ж必(350, 1.0, ъЬ.BACKWARDS);
      this.addSettings(new AbstractModuleSetting[]{this.settingsContainer, this.aimEspToggleSetting, this.trailHeightSetting});
   }

   public static void initEspTexture() {
      espGlowTexture = new до(MODE_NORMAL_KEY);
   }

   private void method4515(List var1, double var2, double var4, double var6, List var8, float var9, int var10) {
      int var11 = 0;

      for (Юп var13 : var8) {
         if (this.random.nextInt(101) <= 2) {
            Юп var14 = (Юп)var8.get((var11 + 1) % var8.size());
            float var15 = this.random.nextFloat();
            float var16 = УХ.lerp(var15, var13.ее, var14.ее);
            float var17 = УХ.lerp(var15, var13.еЖ, var14.еЖ);
            var1.add(new УТ(this, var2 + (double)var16, var4, var6 + (double)var17, var9, var10, var13.Жэ));
         }

         var11++;
      }
   }

   private void renderTrailParticles(RenderEventData var1) {
      if (!this.trailParticles.isEmpty()) {
         this.setGlRenderState(true);
         this.trailParticles.forEach(var1x -> var1x.I(var1, 1.0F));
         this.setGlRenderState(false);
      }
   }

   private void updateTargetState() {
      if (mc.player != null && mc.world != null) {
         ск var1 = this.method775();
         if (var1 != null) {
            this.currentTarget = var1;
         }

         if (!this.settingsContainer.is(MODE_NORMAL_MATCH)) {
            this.trailParticles.clear();
         } else {
            ArrayList var2 = new ArrayList();
            if (var1 != null) {
               var2.add(var1);
               boolean var3 = this.trailParticles.stream().anyMatch(var1x -> var1x.I(var1));
               if (!var3) {
                  this.trailParticles.add(new ЙМ(this, var1));
               }
            }

            this.trailParticles.forEach(var1x -> var1x.I(var2));
            this.trailParticles.removeIf(ЙМ::нь);
         }
      } else {
         this.trailParticles.clear();
         this.currentTarget = null;
      }
   }

   private ск method775() {
      if (KillAuraModule.getCurrentTarget() != null && this.isValidTarget(KillAuraModule.getCurrentTarget())) {
         return KillAuraModule.getCurrentTarget();
      } else {
         if (this.aimEspToggleSetting.getValue()) {
            ЪЮ var2 = mc.pointedEntity;
            if (var2 instanceof ск) {
               ск var1 = (ск)var2;
               if (this.isValidTarget(var1)) {
                  return var1;
               }
            }
         }

         return null;
      }
   }

   @Override
   public void onDisable() {
      this.trailParticles.clear();
      super.onDisable();
   }

   private int computeTrailColor(float var1, int var2) {
      int var3 = ColorUtil.method6692(ColorUtil.getDefaultColor(var1), var2);
      return ColorUtil.lerpColorsF(var3, ColorUtil.method5926(255, 255, 245, var2), glowTimeMod);
   }

   private void setGlRenderState(boolean var1) {
      if (var1) {
         RenderSystem.clearDepth();
         RenderSystem.texParameter2i(770, 1);
         RenderSystem.enableTexture();
         RenderSystem.disableTexture();
         RenderSystem.setLineSmooth(false);
         RenderSystem.framebufferTextureTarget(7425);
         GL11.glEnable(2848);
         GL11.glHint(3154, 4354);
         GL11.glEnable(2832);
         GL11.glPointSize(particlePointSize);
         GL11.glLineWidth(2.0F);
      } else {
         RenderSystem.texParameter2i(770, 771);
         RenderSystem.disableScissorTest();
         RenderSystem.enableLighting();
         RenderSystem.setLineSmooth(true);
         RenderSystem.framebufferTextureTarget(7424);
         GL11.glDisable(2832);
         GL11.glPointSize(1.0F);
         GL11.glLineWidth(1.0F);
      }
   }

   private void renderTexturedQuad(MatrixStack var1, ЖБ var2, float var3, float var4, float var5, float var6, int var7) {
      Ф8 var8 = var1.peek().getKey();
      var2.Х(var8, var3, var4 + var6, 0.0F)
         .tex(0.0F, 1.0F)
         .color(ColorUtil.getRed(var7), ColorUtil.getGreen(var7), ColorUtil.getBlue(var7), ColorUtil.getAlphaChannel(var7))
         .endVertex();
      var2.Х(var8, var3 + var5, var4 + var6, 0.0F)
         .tex(1.0F, 1.0F)
         .color(ColorUtil.getRed(var7), ColorUtil.getGreen(var7), ColorUtil.getBlue(var7), ColorUtil.getAlphaChannel(var7))
         .endVertex();
      var2.Х(var8, var3 + var5, var4, 0.0F)
         .tex(1.0F, 0.0F)
         .color(ColorUtil.getRed(var7), ColorUtil.getGreen(var7), ColorUtil.getBlue(var7), ColorUtil.getAlphaChannel(var7))
         .endVertex();
      var2.Х(var8, var3, var4, 0.0F)
         .tex(0.0F, 0.0F)
         .color(ColorUtil.getRed(var7), ColorUtil.getGreen(var7), ColorUtil.getBlue(var7), ColorUtil.getAlphaChannel(var7))
         .endVertex();
   }

   private boolean isValidTarget(ск var1) {
      return var1 != null
         && var1.isAlive()
         && var1 != mc.player
         && var1.getEntityId() != EXCLUDED_ENTITY_ID
         && mc.world.getEntityByID(var1.getEntityId()) == var1;
   }

   private void method6535(MatrixStack var1, double var2, double var4, double var6, float var8, float var9, float var10, float var11) {
      Т3 var12 = null;
      RenderSystem.disableScissorTest();
      RenderSystem.clearDepth();
      RenderSystem.disableDepthTest();
      RenderSystem.enableLineSmooth();
      RenderSystem.disableTexture();
      RenderSystem.setLineSmooth(false);
      RenderSystem.framebufferTextureTarget(7425);
      RenderSystem.copyTexSubImage2D(770, 1, 0, 1);
      RenderSystem.clearColor(1.0F, 1.0F, 1.0F, 1.0F);
      mc.getTextureManager().bindTexture(espGlowTexture);
      var12 = mc.getTextureManager().getTexture(espGlowTexture);
      if (var12 != null) {
         var12.setBlurMipmap(true, false);
      }

      Я3 var13 = Я3.getInstance();
      ЖБ var14 = var13.getBuffer();
      var14.begin(7, лМ.POSITION_TEX_COLOR);
      byte var15 = 14;

      for (int var16 = 0; var16 < var15; var16++) {
         float var17 = (float)(var16 % 3);
         float var18 = var10 * (crystalAngleBase + var17 * crystalAngleStep) + (float)var16 * (crystalAngleRange / (float)var15);
         float var19 = (float)Math.toRadians((double)var18);
         float var20 = var8 * (crystalRadiusWidthBase + var17 * crystalRadiusWidthStep)
            + crystalRadiusHeightBase
            + crystalRadiusSinAmplitude * УХ.sin(var10 * crystalRadiusSinFreq + (float)var16);
         float var21 = var9 * (crystalVertOffsetWidthBase + var17 * crystalVertOffsetWidthStep)
            + crystalVertOffsetSinAmplitude * УХ.sin(var10 * crystalVertOffsetSinFreq + (float)var16 * crystalVertOffsetSinStep);
         float var22 = crystalSizeBase + crystalSizeAmplitude * УХ.sin(var10 * crystalSizeFreq + (float)var16);
         Ды var23 = new Ды(var2 + (double)(УХ.sin(var19) * var20), var4 + (double)var21, var6 + (double)(УХ.cos(var19) * var20));
         this.method1877(
            var1,
            var14,
            var23,
            crystalSizeScale * var22 * var11,
            this.computeTrailColor((float)var16 * crystalColor0AngleStep + var10 * crystalColor0TimeFreq, (int)(crystalColor0AlphaMax * var11))
         );
         this.method1877(
            var1,
            var14,
            var23,
            crystalColor1SizeScale * var22 * var11,
            this.computeTrailColor((float)var16 * crystalColor1AngleStep + var10 * crystalColor1TimeFreq, (int)(crystalColor1AlphaMax * var11))
         );
         this.method1877(
            var1,
            var14,
            var23,
            crystalColor2SizeScale * var22 * var11,
            this.computeTrailColor((float)var16 * crystalColor2AngleStep + var10 * crystalColor2TimeFreq, (int)(crystalColor2AlphaMax * var11))
         );
      }

      for (int var26 = 0; var26 < 18; var26++) {
         float var27 = -var10 * (crystalRing2AngleBase + (float)(var26 % 4) * crystalRing2AngleStep) + (float)var26 * crystalRing2StepBase;
         float var28 = (float)Math.toRadians((double)var27);
         float var29 = var8 * crystalRing2RadiusWidth + crystalRing2OffsetBase + crystalRing2OffsetSin * УХ.sin(var10 * 2.0F + (float)var26);
         float var30 = var9 * (crystalRing2HeightWidthBase + (float)(var26 % 6) * crystalRing2HeightWidthStep)
            + crystalRing2HeightCosAmp * УХ.cos(var10 * crystalRing2HeightCosFreq + (float)var26);
         float var31 = crystalRing2SizeBase + crystalRing2SizeAmp * УХ.sin(var10 * crystalRing2SizeFreq + (float)var26);
         Ды var32 = new Ды(var2 + (double)(УХ.sin(var28) * var29), var4 + (double)var30, var6 + (double)(УХ.cos(var28) * var29));
         this.method1877(
            var1,
            var14,
            var32,
            crystalRing2ColorScale * var31 * var11,
            this.computeTrailColor((float)var26 * crystalRing2ColorAngleStep + var10 * crystalRing2ColorTimeFreq, (int)(crystalRing2ColorAlphaMax * var11))
         );
      }

      var13.draw();
      if (var12 != null) {
         var12.restoreLastBlurMipmap();
      }

      RenderSystem.clearColor(1.0F, 1.0F, 1.0F, 1.0F);
      RenderSystem.texParameter2i(770, 771);
      RenderSystem.framebufferTextureTarget(7424);
      RenderSystem.setLineSmooth(true);
      RenderSystem.enableScissor();
      RenderSystem.enableLighting();
      RenderSystem.clearBuffer();
      RenderSystem.disableScissorTest();
      RenderSystem.enableCull();
   }

   public void updateRotationAnimation() {
      if (!this.rotatingForward) {
         this.rotationAngle = this.rotationAngle + rotationIncrement;
         if ((double)this.rotationAngle > rotationMaxDouble) {
            this.rotationAngle = rotationMaxFloat;
            this.rotatingForward = true;
         }
      } else {
         this.rotationAngle = this.rotationAngle - rotationDecrement;
         if ((double)this.rotationAngle < rotationMinDouble) {
            this.rotationAngle = rotationMinFloat;
            this.rotatingForward = false;
         }
      }

      this.rotationSpeed = this.rotationSpeed + this.rotationAngle;
      this.rotationSpeed = (this.rotationSpeed + ROTATION_WRAP_OFFSET) % ROTATION_WRAP_MOD;
   }

   private void renderCrystalEsp(RenderEventContext var1) {
      ск var2 = this.method775();
      if (var2 != null) {
         this.currentTarget = var2;
      }

      this.crystalFadeAnimation.8(var2 != null ? ъЬ.FORWARDS : ъЬ.BACKWARDS);
      float var3 = (float)this.crystalFadeAnimation.l();
      if (this.currentTarget != null && !(var3 <= minVisibilityThreshold)) {
         MatrixStack var4 = var1.getMatrixStack();
         Ды var5 = mc.getRenderManager().info.getProjectedView();
         double var6 = MathUtil.lerp3(this.currentTarget.getPosX(), this.currentTarget.lastTickPosX, (double)var1.getPartialTicks()) - var5.x;
         double var8 = MathUtil.lerp3(this.currentTarget.getPosY(), this.currentTarget.lastTickPosY, (double)var1.getPartialTicks()) - var5.y;
         double var10 = MathUtil.lerp3(this.currentTarget.getPosZ(), this.currentTarget.lastTickPosZ, (double)var1.getPartialTicks()) - var5.z;
         float var12 = this.currentTarget.getHeight();
         float var13 = this.currentTarget.getWidth();
         float var14 = (float)(System.currentTimeMillis() % CYCLE_DURATION_MS) / TIME_DIVISOR;
         int var15 = УХ.clamp((int)(maxAlphaFactor * var3), 0, 220);
         this.method6535(var4, var6, var8, var10, var13, var12, var14, var3);
         RenderSystem.clearDepth();
         RenderSystem.copyTexSubImage2D(770, 771, 0, 1);
         RenderSystem.enableTexture();
         RenderSystem.disableDepthTest();
         RenderSystem.disableTexture();
         RenderSystem.enableLineSmooth();
         RenderSystem.setLineSmooth(false);
         RenderSystem.framebufferTextureTarget(7425);
         Я3 var16 = Я3.getInstance();
         ЖБ var17 = var16.getBuffer();
         byte var18 = 14;

         for (int var19 = 0; var19 < var18; var19++) {
            float var20 = (float)(var19 % 3);
            float var21 = var14 * (ghostAngleBase + var20 * ghostAngleStep) + (float)var19 * (ghostAngleRange / (float)var18);
            float var22 = (float)Math.toRadians((double)var21);
            float var23 = var13 * (ghostRadiusWidthBase + var20 * ghostRadiusWidthStep)
               + ghostRadiusOffsetBase
               + ghostRadiusSinAmp * УХ.sin(var14 * ghostRadiusSinFreq + (float)var19);
            float var24 = var12 * (ghostHeightWidthBase + var20 * ghostHeightWidthStep)
               + ghostHeightSinAmp * УХ.sin(var14 * ghostHeightSinFreq + (float)var19 * ghostHeightSinStep);
            float var25 = (ghostSizeBase + var20 * ghostSizeStep + ghostSizeSinAmp * УХ.sin(var14 * ghostSizeSinFreq + (float)var19)) * var3;
            int var26 = this.computeCrystalColor((float)var19 * ghostColorAngleStep + var14 * ghostColorTimeFreq, var15);
            var4.push();
            var4.translate(var6 + (double)(УХ.sin(var22) * var23), var8 + (double)var24, var10 + (double)(УХ.cos(var22) * var23));
            var4.multiply(mc.getRenderManager().getCameraOrientation());
            var4.multiply(0с.ZP.rotationDegrees(var14 * (ghostRotSpeedBase + var20 * ghostRotSpeedStep) + (float)var19 * ghostRotAngleStep));
            this.method3612(var17, var16, var4, ghostParticleWidthX * var25, ghostParticleWidthY * var25, var26, var19);
            var4.pop();
         }

         for (int var27 = 0; var27 < 18; var27++) {
            float var28 = -var14 * (ghostRing2AngleBase + (float)(var27 % 4) * ghostRing2AngleStep) + (float)var27 * ghostRing2StepBase;
            float var29 = (float)Math.toRadians((double)var28);
            float var30 = var13 * ghostRing2RadiusWidth + ghostRing2OffsetBase + ghostRing2OffsetSin * УХ.sin(var14 * 2.0F + (float)var27);
            float var31 = var12 * (ghostRing2HeightWidthBase + (float)(var27 % 6) * ghostRing2HeightWidthStep)
               + ghostRing2HeightCosAmp * УХ.cos(var14 * ghostRing2HeightCosFreq + (float)var27);
            var4.push();
            var4.translate(var6 + (double)(УХ.sin(var29) * var30), var8 + (double)var31, var10 + (double)(УХ.cos(var29) * var30));
            var4.multiply(mc.getRenderManager().getCameraOrientation());
            var4.multiply(0с.ZP.rotationDegrees(var14 * ghostRing2RotSpeed + (float)var27 * ghostRing2RotStep));
            this.method5848(
               var17,
               var16,
               var4,
               (ghostRing2SizeWidthBase + (float)(var27 % 3) * ghostRing2SizeWidthStep) * var3,
               УХ.clamp((int)(ghostRing2AlphaMax * var3), 0, 210)
            );
            var4.pop();
         }

         RenderSystem.framebufferTextureTarget(7424);
         RenderSystem.setLineSmooth(true);
         RenderSystem.enableScissor();
         RenderSystem.enableLighting();
         RenderSystem.clearBuffer();
         RenderSystem.disableScissorTest();
         RenderSystem.texParameter2i(770, 771);
         RenderSystem.enableCull();
         RenderSystem.disableScissor();
      }
   }

   private void method1877(MatrixStack var1, ЖБ var2, Ды var3, float var4, int var5) {
      var1.push();
      var1.translate(var3.x, var3.y, var3.z);
      var1.multiply(mc.getRenderManager().getCameraOrientation());
      this.renderTexturedQuad(var1, var2, -var4 / 2.0F, -var4 / 2.0F, var4, var4, var5);
      var1.pop();
   }

   private void renderRhombusEsp(RenderEventContext var1) {
      ск var2 = this.method775();
      if (var2 != null) {
         this.currentTarget = var2;
      }

      this.rhombusFadeAnimation.8(var2 != null ? ъЬ.FORWARDS : ъЬ.BACKWARDS);
      float var3 = (float)(this.rhombusFadeAnimation.l() * ALPHA_SCALE_DOUBLE);
      if (this.currentTarget != null) {
         if (Math.sin((double)this.currentTarget.hurtTime * HURT_SIN_FACTOR) > 0.0) {
            this.hurtFlashAnimation.8(ъЬ.FORWARDS);
         } else {
            this.hurtFlashAnimation.8(ъЬ.BACKWARDS);
         }

         int var4 = ColorUtil.getDefaultColor(glowHueBase);
         MatrixStack var5 = var1.getMatrixStack();
         Я3 var6 = Я3.getInstance();
         ЖБ var7 = var6.getBuffer();
         var5.push();
         П诶 var8 = mc.gameRenderer.getActiveRenderInfo();
         var5.translate(
            this.currentTarget.lastTickPosX
               + (this.currentTarget.getPosX() - this.currentTarget.lastTickPosX) * (double)var1.getPartialTicks()
               - var8.getProjectedView().x,
            this.currentTarget.lastTickPosY
               + (this.currentTarget.getPosY() - this.currentTarget.lastTickPosY) * (double)var1.getPartialTicks()
               - var8.getProjectedView().y
               + (double)(this.currentTarget.getHeight() / 2.0F),
            this.currentTarget.lastTickPosZ
               + (this.currentTarget.getPosZ() - this.currentTarget.lastTickPosZ) * (double)var1.getPartialTicks()
               - var8.getProjectedView().z
         );
         var5.multiply(0с.YP.rotationDegrees(-var8.getYaw()));
         var5.multiply(0с.XP.rotationDegrees(var8.getPitch()));
         float var9 = glowIconScale;
         var5.scaleUniform((double)(var9 + var9) - this.rhombusFadeAnimation.l() * (double)var9 - this.hurtFlashAnimation.l() * hurtFlashScale);
         RenderSystem.disableDepthMask();
         RenderSystem.enableLineSmooth();
         RenderSystem.disableScissor();
         RenderSystem.disableDepthTest();
         RenderSystem.clearDepth();
         RenderSystem.setupDefaultBlendFunc();
         RenderSystem.framebufferTextureTarget(7425);
         RenderSystem.copyTexSubImage2D(770, 1, 0, 1);
         mc.getTextureManager().bindTexture(new до(TARGET_GLOW_TEXTURE_PATH));
         var7.begin(7, лМ.POSITION_COLOR_TEX);
         this.updateRotationAnimation();
         var5.multiply(0с.ZP.rotationDegrees(this.rotationSpeed));

         for (int var10 = 0; var10 < 2; var10++) {
            var7.Х(var5.peek().getKey(), glowQuadX1, glowQuadX2, 0.0F).Х(RenderUtil.applyAlpha(var4, (int)var3)).tex(0.0F, 0.0F).endVertex();
            var7.Х(var5.peek().getKey(), glowQuadX3, glowQuadY1, 0.0F).Х(RenderUtil.applyAlpha(var4, (int)var3)).tex(0.0F, 1.0F).endVertex();
            var7.Х(var5.peek().getKey(), glowQuadY2, glowQuadY3, 0.0F).Х(RenderUtil.applyAlpha(var4, (int)var3)).tex(1.0F, 1.0F).endVertex();
            var7.Х(var5.peek().getKey(), glowQuadX4, glowQuadY4, 0.0F).Х(RenderUtil.applyAlpha(var4, (int)var3)).tex(1.0F, 0.0F).endVertex();
         }

         var6.draw();
         RenderSystem.framebufferTextureTarget(7424);
         RenderSystem.enableCull();
         RenderSystem.clearBuffer();
         RenderSystem.disableScissor();
         RenderSystem.enableScissor();
         RenderSystem.disablePolygonOffset();
         var5.pop();
      }
   }

   private int computeOrbitAlpha(int var1, float var2) {
      int var3 = Math.max(0, Math.min(255, (int)(ghostAlphaMax * var2)));
      return ColorUtil.method6692(ColorUtil.getDefaultColor((float)var1), var3);
   }

   private void renderGhostEsp(RenderEventContext var1) {
      MatrixStack var2 = var1.getMatrixStack();
      ск var3 = this.method775();
      if (var3 != null) {
         this.currentTarget = var3;
      }

      this.glowFadeAnimation.8(var3 != null ? ъЬ.FORWARDS : ъЬ.BACKWARDS);
      long var4 = System.currentTimeMillis();
      float var6 = (float)(var4 - this.lastUpdateTime) / DELTA_TIME_DIVISOR;
      this.lastUpdateTime = var4;
      float var7 = TRAIL_ROTATION_SPEED;
      this.trailRotation += var7 * var6;
      if (this.currentTarget != null) {
         RenderSystem.disableScissorTest();
         mc.getTextureManager().bindTexture(new до(ESP_GLOW_TEXTURE_PATH));
         RenderSystem.clearDepth();
         RenderSystem.disableDepthTest();
         RenderSystem.copyTexSubImage2D(770, 1, 0, 1);
         RenderSystem.framebufferTextureTarget(7425);
         RenderSystem.disableTexture();
         RenderSystem.enableLineSmooth();
         RenderSystem.setLineSmooth(false);
         double var8 = MathUtil.lerp3(this.currentTarget.getPosX(), this.currentTarget.lastTickPosX, (double)var1.getPartialTicks())
            - mc.getRenderManager().info.getProjectedView().getX();
         double var10 = MathUtil.lerp3(this.currentTarget.getPosY(), this.currentTarget.lastTickPosY, (double)var1.getPartialTicks())
            - mc.getRenderManager().info.getProjectedView().getY();
         double var12 = MathUtil.lerp3(this.currentTarget.getPosZ(), this.currentTarget.lastTickPosZ, (double)var1.getPartialTicks())
            - mc.getRenderManager().info.getProjectedView().getZ();
         byte var14 = 3;
         byte var15 = 12;
         int var16 = 3 * var14;
         var2.push();
         Я3 var17 = Я3.getInstance();
         ЖБ var18 = var17.getBuffer();
         var18.begin(7, лМ.POSITION_TEX_COLOR);

         for (byte var19 = 0; var19 < var16; var19 += var14) {
            for (int var20 = 0; var20 < var15; var20++) {
               int var21 = ColorUtil.getDefaultColor((float)(var19 * 50));
               float var22 = this.trailRotation + (float)var20 * trailAngleStep;
               float var23 = trailRadiusX;
               float var24 = trailRadiusY;
               int var25 = (int)Math.pow((double)var19, trailVerticalPower);
               var2.push();
               var2.translate(
                  var8 + (double)(var23 * УХ.sin(var22 + (float)var25)),
                  var10
                     + (double)var24
                     + (double)(trailVertSinAmp * УХ.sin(this.trailRotation + (float)var20 * trailVertSinFreq))
                     + (double)(trailVertLayerOffset * (float)var19),
                  var12 + (double)(var23 * УХ.cos(var22 - (float)var25))
               );
               var2.scaleUniform(this.glowFadeAnimation.l() * (double)(trailScaleBase + (float)var20 / trailScaleDivisor));
               var2.multiply(mc.getRenderManager().getCameraOrientation());
               byte var26 = -25;
               byte var27 = 50;
               var18.Х(var2.peek().getKey(), (float)var26, (float)(var26 + var27), 0.0F)
                  .tex(0.0F, 1.0F)
                  .Х(RenderUtil.applyAlpha(var21, (int)(this.glowFadeAnimation.l() * trailAlpha0)))
                  .endVertex();
               var18.Х(var2.peek().getKey(), (float)(var26 + var27), (float)(var26 + var27), 0.0F)
                  .tex(1.0F, 1.0F)
                  .Х(RenderUtil.applyAlpha(var21, (int)(this.glowFadeAnimation.l() * trailAlpha1)))
                  .endVertex();
               var18.Х(var2.peek().getKey(), (float)(var26 + var27), (float)var26, 0.0F)
                  .tex(1.0F, 0.0F)
                  .Х(RenderUtil.applyAlpha(var21, (int)(this.glowFadeAnimation.l() * trailAlpha2)))
                  .endVertex();
               var18.Х(var2.peek().getKey(), (float)var26, (float)var26, 0.0F)
                  .tex(0.0F, 0.0F)
                  .Х(RenderUtil.applyAlpha(var21, (int)(this.glowFadeAnimation.l() * trailAlpha3)))
                  .endVertex();
               var2.pop();
            }
         }

         var17.draw();
         var2.pop();
         RenderSystem.enableScissor();
         RenderSystem.setLineSmooth(true);
         RenderSystem.framebufferTextureTarget(7424);
         RenderSystem.enableCull();
         RenderSystem.texParameter2i(770, 771);
         RenderSystem.clearBuffer();
         RenderSystem.enableLighting();
      }
   }

   private void method5848(ЖБ var1, Я3 var2, MatrixStack var3, float var4, int var5) {
      int var6 = ColorUtil.method5926(255, 255, 255, var5);
      int var7 = ColorUtil.lerpColorsF(
         ColorUtil.method5926(255, 255, 255, var5), ColorUtil.method6692(ColorUtil.getDefaultColor(0.0F), var5), crystalDiamondBlend
      );
      var1.begin(7, лМ.POSITION_COLOR);
      this.method2571(var1, var3, -var4 * crystalDiamondCornerX1, var4 * crystalDiamondCornerY1, 0.0F, var7);
      this.method2571(var1, var3, var4 * crystalDiamondCornerX2, var4 * crystalDiamondCornerY2, 0.0F, var6);
      this.method2571(var1, var3, var4 * crystalDiamondCornerX3, -var4 * crystalDiamondCornerY3, 0.0F, var7);
      this.method2571(var1, var3, -var4 * crystalDiamondCornerX4, -var4 * crystalDiamondCornerY4, 0.0F, var6);
      var2.draw();
   }

   private void method8554(ЖБ var1, MatrixStack var2, float var3, float var4, float var5, float var6, int var7) {
      this.method2571(var1, var2, var3, var4, 0.0F, var7);
      this.method2571(var1, var2, var5, var6, 0.0F, var7);
   }

   private void method2571(ЖБ var1, MatrixStack var2, float var3, float var4, float var5, int var6) {
      var1.Х(var2.peek().getKey(), var3, var4, var5)
         .color(ColorUtil.getRed(var6), ColorUtil.getGreen(var6), ColorUtil.getBlue(var6), ColorUtil.getAlphaChannel(var6))
         .endVertex();
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof жм) {
         this.updateTargetState();
         if (this.settingsContainer.is(MODE_NORMAL_TRAIL_KEY)) {
            this.lastUpdateTime = System.currentTimeMillis();
         }
      }

      if (var1 instanceof RenderEventData) {
         RenderEventData var2 = (RenderEventData)var1;
         if (var2.is3D() && this.settingsContainer.is(MODE_NORMAL_PARTICLE_KEY)) {
            this.renderTrailParticles(var2);
         }
      }

      if (var1 instanceof RenderEventContext) {
         RenderEventContext var3 = (RenderEventContext)var1;
         if (this.settingsContainer.is(MODE_GHOSTS_KEY)) {
            this.renderGhostEsp(var3);
         }

         if (this.settingsContainer.is(MODE_RHOMBUS_KEY)) {
            this.renderRhombusEsp(var3);
         }

         if (this.settingsContainer.is(MODE_CRYSTALS_KEY)) {
            this.renderCrystalEsp(var3);
         }
      }
   }

   static {
      Ан = 0;
   }
}
