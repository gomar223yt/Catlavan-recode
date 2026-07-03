package catlavan.module.render;

import catlavan.config.AbstractModuleSetting;
import catlavan.config.BooleanSetting;
import catlavan.config.FloatSliderSetting;
import catlavan.config.ModeSetting;
import catlavan.event.Event;
import catlavan.event.RenderEventContext;
import catlavan.module.Module;
import catlavan.render.MatrixStack;
import catlavan.render.ParticleTrajectory;
import catlavan.render.RenderSystem;
import catlavan.util.ColorUtil;
import catlavan.util.MathUtil;
import catlavan.util.McContextHolder;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import org.lwjgl.opengl.GL11;
import sg.Ды;
import sg.ЖБ;
import sg.П诶;
import sg.Т3;
import sg.Ф8;
import sg.ФВ;
import sg.Я3;
import sg.бШ;
import sg.до;
import sg.жм;
import sg.лМ;
import sg.ц诶;
import sg.ъO;
import sg.эл;
import sg.西ж;

public class ParticleEffectModule2 extends Module implements McContextHolder {
   static float particleDashLength = 0.15F;
   static float particleGapLength = 0.1F;
   static float particleOffset = 0.005F;
   double trailAlphaMult;
   float trailMaxAlpha;
   float trailAlphaOffset;
   float colorAlphaCap;
   BooleanSetting rainbowColorSetting;
   long startTimeMs;
   float rainbowCycleSpeedMs;
   float rainbowHueOffset;
   float rainbowHueSpeed;
   float rainbowSaturation;
   static 西ж mc;
   float randomDirThresholdA;
   float randomDirThresholdB;
   float spawnHeightRange;
   float spawnVelXMin;
   float spawnVelXMax;
   float spawnVelYMin;
   float spawnVelYMax;
   float spawnVelZMin;
   float spawnVelZMax;
   float spawnAccXMin;
   float spawnAccXMax;
   float spawnAccZMin;
   float spawnAccZMax;
   float spawnLifetimeMin;
   float spawnLifetimeMax;
   float spawnSizeMin;
   float spawnSizeMax;
   float rainbowCycleSpeedColor;
   float rainbowSaturationColor;
   float colorAlphaCapColor;
   ModeSetting modeSetting;
   static String MODE_LARVA_KEY = "Личинки";
   static float cubeSpawnRadiusY = 5.0F;
   static float cubeVelXMin = -1.0F;
   static float cubeVelXMax = -1.0F;
   static float cubeVelZMin = -1.0F;
   static float cubeVelYMin = -1.0F;
   static float cubeVelYMax = -1.0F;
   static float cubeLifetimeMin = 1500.0F;
   static float cubeLifetimeMax = 4500.0F;
   static float cubeSizeMin = 0.1F;
   static float cubeSizeMax = 0.3F;
   FloatSliderSetting glowSizeSetting;
   float glowParticleAlphaOuter;
   float glowParticleAlphaHead;
   float glowHeadAlphaRef;
   float glowHeadAlphaOffset;
   float glowBodyAlphaRef;
   float glowBodyAlphaRef2;
   float glowBodyAlphaRef3;
   float glowBodyAlphaRef4;
   float larvaAlphaMinThreshold;
   float larvaGlowSizeMult1;
   float larvaGlowSizeOff;
   float larvaGlowMult2;
   float larvaAlphaMult1;
   float larvaAlphaMult2;
   float larvaAlphaMult3;
   float larvaBodyAlphaThreshold;
   float larvaBodyGlowBase;
   float larvaBodyGlowScale;
   float larvaBodyAlphaRef;
   float larvaBodyAlphaOffset;
   static float colorAlphaMax = 255.0F;
   List activeParticles = new ArrayList();
   static String MODE_LABEL_RU = "Мод";
   static String MODE_LABEL = "Mode";
   static String CUBES_LABEL_RU = "Кубы";
   static String MAX_PARTICLES_LABEL_RU;
   static String GLOW_SIZE_LABEL_RU;
   static String PARTICLE_SIZE_LABEL_RU = "Максимальное кол-во партиклов";
   static float maxParticlesDefault = 80.0F;
   static float maxParticlesMin = 20.0F;
   static float maxParticlesMax = 150.0F;
   static String MAX_PARTICLES_LABEL = "Max particles";
   FloatSliderSetting maxParticlesSetting;
   static String GLOW_SIZE_LABEL = "Размер свечения";
   static float glowSizeMin = 6.0F;
   static float glowSizeMax = 12.0F;
   static String SPAWN_RADIUS_LABEL = "Glow size";
   static String PARTICLE_SIZE_LABEL = "Размер партиклов";
   static float particleSizeMin = 0.2F;
   static float particleSizeMax = 0.1F;
   static String PARTICLE_SIZE_SHORT_LABEL = "Particle size";
   FloatSliderSetting particleSizeSetting;
   static String SPAWN_RADIUS_LABEL_RU = "Радиус спавна";
   static float spawnRadiusMin = 20.0F;
   static float spawnRadiusDefault = 5.0F;
   static float spawnRadiusMax = 40.0F;
   static String SPAWN_RADIUS_SHORT_LABEL = "Spawn radius";
   FloatSliderSetting spawnRadiusSetting;
   static String RAINBOW_LABEL_RU = "Радужный цвет";
   static String RAINBOW_LABEL = "Rainbow color";
   String currentModeCache;
   static double particleTrailAlpha = 0.01F;
   static до particleTextureLocation;
   static double cubeAlphaMult = 205.0;
   static double cubeMinX = -0.5;
   static double cubeMinY = -0.5;
   static double cubeMinZ = -0.5;
   static double cubeMaxX = 0.5;
   static double cubeMaxY = 0.5;
   static double cubeMaxZ = 0.5;
   static float glowAlphaOuter1 = 2.05F;
   static float glowAlphaRef1 = 42.0F;
   static float glowAlphaOuter2 = 1.08F;
   static float glowAlphaRef2 = 86.0F;
   static float glowAlphaOuter3 = 0.42F;
   static float glowAlphaRef3 = 155.0F;
   String particleTexturePath;

   private void translateMatrixToPos(MatrixStack var1, Ды var2, Ды var3) {
      var1.translate(var2.x - var3.x, var2.y - var3.y, var2.z - var3.z);
   }

   private static int extractRed(int var0) {
      return var0 & 0xFF;
   }

   private void renderParticleAABBOutline(MatrixStack var1, ЖБ var2, эл var3, int var4) {
      Ф8 var5 = var1.peek().getKey();
      int var6 = extractBlue(var4);
      int var7 = extractGreen(var4);
      int var8 = extractRed(var4);
      int var9 = extractAlpha(var4);
      float var10 = (float)var3.minX;
      float var11 = (float)var3.minY;
      float var12 = (float)var3.minZ;
      float var13 = (float)var3.maxX;
      float var14 = (float)var3.maxY;
      float var15 = (float)var3.maxZ;
      float var16 = particleDashLength;
      float var17 = particleGapLength;
      float var18 = particleOffset;
      float[][] var19 = new float[][]{
         {var10, var11, var12, var13, var11, var12},
         {var13, var11, var12, var13, var11, var15},
         {var13, var11, var15, var10, var11, var15},
         {var10, var11, var15, var10, var11, var12},
         {var10, var14, var12, var13, var14, var12},
         {var13, var14, var12, var13, var14, var15},
         {var13, var14, var15, var10, var14, var15},
         {var10, var14, var15, var10, var14, var12},
         {var10, var11, var12, var10, var14, var12},
         {var13, var11, var12, var13, var14, var12},
         {var13, var11, var15, var13, var14, var15},
         {var10, var11, var15, var10, var14, var15}
      };
      float[][] var20 = new float[][]{
         {0.0F, 0.0F, 0.0F},
         {var18, 0.0F, 0.0F},
         {-var18, 0.0F, 0.0F},
         {0.0F, var18, 0.0F},
         {0.0F, -var18, 0.0F},
         {0.0F, 0.0F, var18},
         {0.0F, 0.0F, -var18},
         {var18, var18, 0.0F},
         {-var18, -var18, 0.0F},
         {var18, 0.0F, var18},
         {-var18, 0.0F, -var18},
         {0.0F, var18, var18},
         {0.0F, -var18, -var18}
      };

      for (float[] var24 : var19) {
         float var25 = var24[3] - var24[0];
         float var26 = var24[4] - var24[1];
         float var27 = var24[5] - var24[2];
         float var28 = (float)Math.sqrt((double)(var25 * var25 + var26 * var26 + var27 * var27));
         if (var28 != 0.0F) {
            float var29 = var25 / var28;
            float var30 = var26 / var28;
            float var31 = var27 / var28;

            for (float[] var35 : var20) {
               for (float var36 = 0.0F; var36 < var28; var36 += var16 + var17) {
                  float var37 = Math.min(var36 + var16, var28);
                  var2.Х(var5, var24[0] + var29 * var36 + var35[0], var24[1] + var30 * var36 + var35[1], var24[2] + var31 * var36 + var35[2])
                     .color(var6, var7, var8, var9)
                     .endVertex();
                  var2.Х(var5, var24[0] + var29 * var37 + var35[0], var24[1] + var30 * var37 + var35[1], var24[2] + var31 * var37 + var35[2])
                     .color(var6, var7, var8, var9)
                     .endVertex();
               }
            }
         }
      }
   }

   private static int extractAlpha(int var0) {
      return var0 >> 24 & 0xFF;
   }

   private void renderTexturedQuad(MatrixStack var1, ЖБ var2, double var3, double var5, double var7, double var9, double var11, int var13) {
      Ф8 var14 = var1.peek().getKey();
      int var15 = extractBlue(var13);
      int var16 = extractGreen(var13);
      int var17 = extractRed(var13);
      int var18 = extractAlpha(var13);
      var2.Х(var14, (float)var3, (float)(var5 + var11), (float)var7).tex(0.0F, 1.0F).color(var15, var16, var17, var18).endVertex();
      var2.Х(var14, (float)(var3 + var9), (float)(var5 + var11), (float)var7).tex(1.0F, 1.0F).color(var15, var16, var17, var18).endVertex();
      var2.Х(var14, (float)(var3 + var9), (float)var5, (float)var7).tex(1.0F, 0.0F).color(var15, var16, var17, var18).endVertex();
      var2.Х(var14, (float)var3, (float)var5, (float)var7).tex(0.0F, 0.0F).color(var15, var16, var17, var18).endVertex();
   }

   private void renderLineSegment(MatrixStack var1, ЖБ var2, Ды var3, Ды var4, Ды var5, int var6) {
      Ф8 var7 = var1.peek().getKey();
      int var8 = extractBlue(var6);
      int var9 = extractGreen(var6);
      int var10 = extractRed(var6);
      int var11 = extractAlpha(var6);
      var2.Х(var7, (float)(var3.x - var5.x), (float)(var3.y - var5.y), (float)(var3.z - var5.z)).color(var8, var9, var10, var11).endVertex();
      var2.Х(var7, (float)(var4.x - var5.x), (float)(var4.y - var5.y), (float)(var4.z - var5.z)).color(var8, var9, var10, var11).endVertex();
   }

   private void restoreRenderState() {
      GL11.glDisable(2848);
      RenderSystem.setLineSmooth(true);
      RenderSystem.texParameter2i(770, 771);
      RenderSystem.enableLighting();
      RenderSystem.enableScissor();
      RenderSystem.disableScissorTest();
      RenderSystem.clearBuffer();
      RenderSystem.enableCull();
   }

   private void renderLarvaParticleGlows(MatrixStack var1, ЖБ var2, ParticleTrajectory var3, Ды var4, float var5) {
      int var6 = var3.trailPositions.size();
      if (var6 > 1) {
         Ды var7 = (Ды)var3.trailPositions.get(0);

         for (int var8 = 1; var8 < var6; var8++) {
            Ды var9 = (Ды)var3.trailPositions.get(var8);
            float var10 = (float)var8 / (float)(var6 - 1);
            float var11 = (float)(var3.particle4o.getCurrentValue() * (double)var10 * trailAlphaMult);
            this.renderLineSegment(var1, var2, var7, var9, var4, this.getLarvaParticleColor(var3, var11, 1.0F - var10));
            var7 = var9;
         }
      }

      for (ФВ var13 : var3.field_ilList) {
         float var14 = (1.0F - var13.яП()) * trailMaxAlpha * (float)var3.particle4o.getCurrentValue();
         this.renderLineSegment(var1, var2, var13.я(var5), var13.Ч(var5), var4, this.getLarvaParticleColor(var3, var14, var13.яП() + trailAlphaOffset));
      }
   }

   private int getLarvaParticleColor(ParticleTrajectory var1, float var2, float var3) {
      int var4 = (int)Math.min(colorAlphaCap, Math.max(0.0F, var2));
      if (!this.rainbowColorSetting.getValue()) {
         int var11 = ColorUtil.getDefaultColor(0.0F);
         int var12 = var11 >> 16 & 0xFF;
         int var13 = var11 >> 8 & 0xFF;
         int var14 = var11 & 0xFF;
         return var4 << 24 | var12 << 16 | var13 << 8 | var14;
      } else {
         float var5 = (float)(System.currentTimeMillis() - this.startTimeMs) / rainbowCycleSpeedMs;
         float var6 = (var1.phaseOffset + var3 * rainbowHueOffset + var5 * rainbowHueSpeed) % 1.0F;
         int var7 = Color.HSBtoRGB(var6, rainbowSaturation, 1.0F);
         int var8 = var7 >> 16 & 0xFF;
         int var9 = var7 >> 8 & 0xFF;
         int var10 = var7 & 0xFF;
         return var4 << 24 | var8 << 16 | var9 << 8 | var10;
      }
   }

   private static int extractGreen(int var0) {
      return var0 >> 8 & 0xFF;
   }

   private ParticleTrajectory spawnLarvaParticle(float var1) {
      Ды var2 = mc.player.getPositionVec();
      double var3 = MathUtil.method1659(0.0F, 1.0F) > randomDirThresholdA ? (double)var1 : (double)(-var1);
      boolean var5 = MathUtil.method1659(0.0F, 1.0F) > randomDirThresholdB;
      Ды var6 = var2.add(
         var5 ? var3 : (double)MathUtil.method1659(-var1, var1),
         (double)MathUtil.method1659(2.0F, spawnHeightRange),
         var5 ? (double)MathUtil.method1659(-var1, var1) : var3
      );
      Ды var7 = new Ды(
         (double)MathUtil.method1659(spawnVelXMin, 1.0F),
         (double)MathUtil.method1659(spawnVelXMax, spawnVelYMin),
         (double)MathUtil.method1659(spawnVelYMax, 1.0F)
      );
      Ды var8 = new Ды(
         (double)MathUtil.method1659(spawnVelZMin, spawnVelZMax),
         (double)MathUtil.method1659(spawnAccXMin, spawnAccXMax),
         (double)MathUtil.method1659(spawnAccZMin, spawnAccZMax)
      );
      long var9 = (long)MathUtil.method1659(spawnLifetimeMin, spawnLifetimeMax);
      float var11 = MathUtil.method1659(spawnSizeMin, spawnSizeMax);
      return new ParticleTrajectory(var6, Ды.ZERO, var7, var8, var9, var11, бШ.LARVA);
   }

   private int getParticleColorSolid(ParticleTrajectory var1, float var2) {
      if (this.rainbowColorSetting.getValue()) {
         float var3 = ((float)(System.currentTimeMillis() - this.startTimeMs) / rainbowCycleSpeedColor + var1.phaseOffset) % 1.0F;
         int var4 = Color.HSBtoRGB(var3, rainbowSaturationColor, 1.0F);
         int var5 = var4 >> 16 & 0xFF;
         int var6 = var4 >> 8 & 0xFF;
         int var7 = var4 & 0xFF;
         int var8 = (int)Math.min(colorAlphaCapColor, Math.max(0.0F, var2));
         return var8 << 24 | var5 << 16 | var6 << 8 | var7;
      } else {
         return this.method700(var2);
      }
   }

   private ParticleTrajectory spawnCubeParticle(float var1) {
      if (this.modeSetting.is(MODE_LARVA_KEY)) {
         return this.spawnLarvaParticle(var1);
      } else {
         Ды var2 = mc.player.getPositionVec();
         Ды var3 = var2.add(
            (double)MathUtil.method1659(-var1, var1), (double)MathUtil.method1659(0.0F, cubeSpawnRadiusY), (double)MathUtil.method1659(-var1, var1)
         );
         Ды var4 = new Ды(
            (double)MathUtil.method1659(cubeVelXMin, 1.0F), (double)MathUtil.method1659(0.0F, 2.0F), (double)MathUtil.method1659(cubeVelXMax, 1.0F)
         );
         Ды var5 = new Ды(
            (double)MathUtil.method1659(cubeVelZMin, 1.0F), (double)MathUtil.method1659(cubeVelYMin, 1.0F), (double)MathUtil.method1659(cubeVelYMax, 1.0F)
         );
         long var6 = (long)MathUtil.method1659(cubeLifetimeMin, cubeLifetimeMax);
         float var8 = MathUtil.method1659(cubeSizeMin, cubeSizeMax);
         return new ParticleTrajectory(var3, Ды.ZERO, var4, var5, var6, var8, бШ.CUBE);
      }
   }

   private static int extractBlue(int var0) {
      return var0 >> 16 & 0xFF;
   }

   private void setupGlowRenderState() {
      RenderSystem.disableScissorTest();
      RenderSystem.clearDepth();
      RenderSystem.disableDepthTest();
      RenderSystem.enableScissor();
      RenderSystem.genFramebuffers(515);
      RenderSystem.disableTexture();
      RenderSystem.setLineSmooth(false);
      RenderSystem.framebufferTextureTarget(7425);
      RenderSystem.copyTexSubImage2D(770, 1, 0, 1);
      RenderSystem.clearColor(1.0F, 1.0F, 1.0F, 1.0F);
   }

   private void renderCubeParticleGlows(MatrixStack var1, ЖБ var2, П诶 var3, Ды var4, ParticleTrajectory var5, Ды var6, float var7, float var8) {
      float var9 = (float)var5.particle4o.getCurrentValue();
      float var10 = this.glowSizeSetting.get().floatValue() * var5.prevLateralSpeed * var8 * glowParticleAlphaOuter;
      this.renderBillboardGlow(
         var1, var2, var3, var4, var6, var10 * glowParticleAlphaHead, this.getLarvaParticleColor(var5, glowHeadAlphaRef * var9, glowHeadAlphaOffset)
      );
      this.renderBillboardGlow(var1, var2, var3, var4, var6, var10 * glowBodyAlphaRef, this.getLarvaParticleColor(var5, glowBodyAlphaRef2 * var9, 0.0F));
      this.renderBillboardGlow(var1, var2, var3, var4, var6, var10 * glowBodyAlphaRef3, this.getLarvaParticleColor(var5, glowBodyAlphaRef4 * var9, 0.0F));

      for (int var11 = 0; var11 < var5.sparkList.size(); var11++) {
         if ((var11 & 1) == 0) {
            ц诶 var12 = (ц诶)var5.sparkList.get(var11);
            float var13 = var12.РА();
            float var14 = (1.0F - var13) * var9;
            if (!(var14 <= larvaAlphaMinThreshold)) {
               float var15 = var10 * (larvaGlowSizeMult1 - var13 * larvaGlowSizeOff);
               Ды var16 = new Ды(var12.I, var12.н, var12.Щ);
               this.renderBillboardGlow(var1, var2, var3, var4, var16, var15 * larvaGlowMult2, this.getLarvaParticleColor(var5, larvaAlphaMult1 * var14, var13));
               this.renderBillboardGlow(
                  var1, var2, var3, var4, var16, var15 * larvaAlphaMult2, this.getLarvaParticleColor(var5, larvaAlphaMult3 * var14, var13)
               );
            }
         }
      }

      for (ФВ var18 : var5.field_ilList) {
         float var19 = var18.яП();
         float var20 = (1.0F - var19) * var9;
         if (!(var20 <= larvaBodyAlphaThreshold)) {
            float var21 = var10 * (larvaBodyGlowBase + (1.0F - var19) * larvaBodyGlowScale);
            this.renderBillboardGlow(
               var1, var2, var3, var4, var18.Ч(var7), var21, this.getLarvaParticleColor(var5, larvaBodyAlphaRef * var20, var19 + larvaBodyAlphaOffset)
            );
         }
      }
   }

   private int method700(float var1) {
      int var2 = ColorUtil.getDefaultColor(0.0F);
      int var3 = var2 >> 16 & 0xFF;
      int var4 = var2 >> 8 & 0xFF;
      int var5 = var2 & 0xFF;
      int var6 = (int)Math.min(colorAlphaMax, Math.max(0.0F, var1));
      return var6 << 24 | var3 << 16 | var4 << 8 | var5;
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof RenderEventContext) {
         RenderEventContext var2 = (RenderEventContext)var1;
         this.renderParticles(var2);
      } else if (var1 instanceof жм) {
         this.setupLineRenderState();
      }
   }

   public ParticleEffectModule2() {
      this.modeSetting = new ModeSetting(MODE_LABEL_RU, MODE_LABEL, CUBES_LABEL_RU, MAX_PARTICLES_LABEL_RU, GLOW_SIZE_LABEL_RU);
      this.maxParticlesSetting = new FloatSliderSetting(
         PARTICLE_SIZE_LABEL_RU, maxParticlesDefault, maxParticlesMin, maxParticlesMax, 1.0F, MAX_PARTICLES_LABEL
      );
      this.glowSizeSetting = new FloatSliderSetting(GLOW_SIZE_LABEL, glowSizeMin, 2.0F, glowSizeMax, 1.0F, SPAWN_RADIUS_LABEL);
      this.particleSizeSetting = new FloatSliderSetting(PARTICLE_SIZE_LABEL, 1.0F, particleSizeMin, 2.0F, particleSizeMax, PARTICLE_SIZE_SHORT_LABEL);
      this.spawnRadiusSetting = new FloatSliderSetting(
         SPAWN_RADIUS_LABEL_RU, spawnRadiusMin, spawnRadiusDefault, spawnRadiusMax, 1.0F, SPAWN_RADIUS_SHORT_LABEL
      );
      this.rainbowColorSetting = new BooleanSetting(RAINBOW_LABEL_RU, false, RAINBOW_LABEL);
      this.startTimeMs = System.currentTimeMillis();
      this.currentModeCache = this.modeSetting.getValue();
      this.addSettings(
         new AbstractModuleSetting[]{
            this.modeSetting, this.maxParticlesSetting, this.glowSizeSetting, this.particleSizeSetting, this.spawnRadiusSetting, this.rainbowColorSetting
         }
      );
   }

   private void setupLineRenderState() {
      if (mc.player != null && mc.world != null) {
         if (!this.modeSetting.getValue().equals(this.currentModeCache)) {
            this.activeParticles.clear();
            this.currentModeCache = this.modeSetting.getValue();
         }

         this.activeParticles.removeIf(var0 -> var0.particle4o.getCurrentValue() <= particleTrailAlpha && var0.yulInstance.hasElapsed(var0.spawnTime));

         for (ParticleTrajectory var2 : this.activeParticles) {
            var2.tick();
            if (!var2.yulInstance.hasElapsed(var2.spawnTime)) {
               var2.addTrailPoint();
               if (var2.particleType == бШ.LARVA) {
                  var2.emitSparks();
               }
            } else if (var2.particleType == бШ.LARVA) {
               for (ФВ var4 : var2.field_ilList) {
                  var4.я2();
               }

               var2.field_ilList.removeIf(ФВ::яБ);
               var2.sparkList.removeIf(ц诶::мЛ);
            }
         }

         int var5 = this.maxParticlesSetting.get().intValue();
         float var6 = this.spawnRadiusSetting.get().floatValue();
         if (this.activeParticles.size() < var5) {
            ParticleTrajectory var7 = this.spawnCubeParticle(var6);
            if (var7 != null) {
               this.activeParticles.add(var7);
            }
         }
      }
   }

   private void renderBillboardGlow(MatrixStack var1, ЖБ var2, П诶 var3, Ды var4, Ды var5, float var6, int var7) {
      var1.push();
      this.translateMatrixToPos(var1, var5, var4);
      var1.multiply(mc.getRenderManager().getCameraOrientation());
      this.renderTexturedQuad(var1, var2, (double)(-var6 / 2.0F), (double)(-var6 / 2.0F), 0.0, (double)var6, (double)var6, var7);
      var1.pop();
   }

   @Override
   protected void onDisable() {
      this.activeParticles.clear();
      super.onDisable();
   }

   private Ды lerpVec3(Ды var1, Ды var2, float var3) {
      return new Ды(var1.x + (var2.x - var1.x) * (double)var3, var1.y + (var2.y - var1.y) * (double)var3, var1.z + (var2.z - var1.z) * (double)var3);
   }

   private void setupParticleTextureRenderState() {
      RenderSystem.clearDepth();
      RenderSystem.disableDepthTest();
      RenderSystem.texParameter2i(770, 1);
      RenderSystem.enableScissor();
      RenderSystem.genFramebuffers(515);
      RenderSystem.disableTexture();
      RenderSystem.setLineSmooth(false);
      RenderSystem.enableTexture();
      GL11.glEnable(2848);
   }

   private void renderParticles(RenderEventContext var1) {
      if (mc.player != null && mc.world != null && !this.activeParticles.isEmpty()) {
         MatrixStack var2 = var1.getMatrixStack();
         П诶 var3 = var1.getPosition();
         Ды var4 = var3.getProjectedView();
         Т3 var5 = null;
         var2.push();
         this.setupGlowRenderState();
         mc.getTextureManager().bindTexture(particleTextureLocation);
         var5 = mc.getTextureManager().getTexture(particleTextureLocation);
         if (var5 != null) {
            var5.setBlurMipmap(true, false);
         }

         Я3 var6 = Я3.getInstance();
         ЖБ var7 = var6.getBuffer();
         var7.begin(7, лМ.POSITION_TEX_COLOR);
         float var8 = this.particleSizeSetting.get().floatValue();

         for (ParticleTrajectory var10 : this.activeParticles) {
            Ды var11 = this.lerpVec3(var10.prevPosition, var10.position, var1.getPartialTicks());
            if (var10.particleType == бШ.LARVA) {
               this.renderCubeParticleGlows(var2, var7, var3, var4, var10, var11, var1.getPartialTicks(), var8);
            } else {
               this.renderCubeParticle(var2, var7, var3, var4, var10, var11, var8);
            }
         }

         var6.draw();
         if (var5 != null) {
            var5.restoreLastBlurMipmap();
         }

         this.restoreGlowRenderState();
         var2.pop();
         this.setupParticleTextureRenderState();
         ЖБ var15 = Я3.getInstance().getBuffer();
         var15.begin(1, лМ.POSITION_COLOR);

         for (ParticleTrajectory var17 : this.activeParticles) {
            var17.particle4o.setTarget(var17.yulInstance.hasElapsed(var17.spawnTime) ? 0.0 : 1.0);
            Ды var18 = this.lerpVec3(var17.prevPosition, var17.position, var1.getPartialTicks());
            Ды var19 = this.lerpVec3(var17.prevTargetPos, var17.targetPos, var1.getPartialTicks());
            if (var17.particleType == бШ.LARVA) {
               this.renderLarvaParticleGlows(var2, var15, var17, var4, var1.getPartialTicks());
            } else {
               var2.push();
               var2.translate(var18.x - var4.x, var18.y - var4.y, var18.z - var4.z);
               var2.multiply(new ъO((float)var19.x, (float)var19.y, (float)var19.z, false));
               float var20 = var17.prevLateralSpeed * this.particleSizeSetting.get().floatValue();
               var2.scale(var20, var20, var20);
               int var12 = this.getParticleColorSolid(var17, (float)(cubeAlphaMult * var17.particle4o.getCurrentValue()));
               this.renderParticleAABBOutline(var2, var15, new эл(cubeMinX, cubeMinY, cubeMinZ, cubeMaxX, cubeMaxY, cubeMaxZ), var12);
               var2.pop();
            }
         }

         Я3.getInstance().draw();
         this.restoreRenderState();
      }
   }

   private void renderCubeParticle(MatrixStack var1, ЖБ var2, П诶 var3, Ды var4, ParticleTrajectory var5, Ды var6, float var7) {
      float var8 = (float)var5.particle4o.getCurrentValue();
      float var9 = this.glowSizeSetting.get().floatValue() * var5.prevLateralSpeed * var7;
      this.renderBillboardGlow(var1, var2, var3, var4, var6, var9 * glowAlphaOuter1, this.getParticleColorSolid(var5, glowAlphaRef1 * var8));
      this.renderBillboardGlow(var1, var2, var3, var4, var6, var9 * glowAlphaOuter2, this.getParticleColorSolid(var5, glowAlphaRef2 * var8));
      this.renderBillboardGlow(var1, var2, var3, var4, var6, var9 * glowAlphaOuter3, this.getParticleColorSolid(var5, glowAlphaRef3 * var8));
   }

   private void restoreGlowRenderState() {
      RenderSystem.clearColor(1.0F, 1.0F, 1.0F, 1.0F);
      RenderSystem.texParameter2i(770, 771);
      RenderSystem.framebufferTextureTarget(7424);
      RenderSystem.setLineSmooth(true);
      RenderSystem.enableScissor();
      RenderSystem.enableLighting();
      RenderSystem.clearBuffer();
      RenderSystem.enableCull();
   }

   public static void initParticleTexture() {
      particleTextureLocation = new до(particleTexturePath);
   }
}
