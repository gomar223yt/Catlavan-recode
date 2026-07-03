package catlavan.module.render;

import catlavan.config.AbstractModuleSetting;
import catlavan.config.BooleanSetting;
import catlavan.config.FloatSliderSetting;
import catlavan.config.ModeSetting;
import catlavan.config.MultiBoxSetting;
import catlavan.event.Event;
import catlavan.event.RenderEventContext;
import catlavan.module.Module;
import catlavan.module.world.MobSpawnParamsSupplier;
import catlavan.render.CosmicParticle;
import catlavan.render.MatrixStack;
import catlavan.render.RenderUtil;
import catlavan.util.ColorUtil;
import catlavan.util.EntityConsumerNode;
import catlavan.util.McContextHolder;
import java.awt.Color;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;
import org.lwjgl.opengl.GL11;
import sg.0с;
import sg.2Т;
import sg.Ды;
import sg.ЖБ;
import sg.УХ;
import sg.ЪЮ;
import sg.Я3;
import sg.до;
import sg.лМ;
import sg.цМ;
import sg.эл;
import sg.西ж;

public class ParticleEffectModule extends Module implements McContextHolder {
   static float easeThreshold = 0.5F;
   static float easeCoefficient = -2.0F;
   static double easeExponent = 2.0;
   MultiBoxSetting field_Lsg;
   static String spawnByWorldKey = "По миру";
   static 西ж particleTypeList;
   static String spawnByAttackKey = "От ударов";
   BooleanSetting bloomEnabled;
   static float alphaFuncRef = 0.003921569F;
   String texNameCross;
   String texNameCrown;
   String texNameDollar;
   String texNameHeart;
   String texNameLightning;
   String texNameLine;
   String texNamePoint;
   String texNameRhombus;
   String texNameSnowflake;
   String texNameStar;
   String texNameTriangle;
   static до[] textureArray;
   FloatSliderSetting worldCountSetting;
   FloatSliderSetting worldDistSetting;
   static String categoryWorldKey = "По миру";
   static String categoryAttackKey = "От ударов";
   BooleanSetting rainbowEnabled;
   SecureRandom random;
   float rainbowSaturation;
   static String motionTypeAttackKey = "От ударов";
   static float quadTexU0 = -0.5F;
   static float quadTexV0 = -0.5F;
   static float quadTexU1 = 0.5F;
   static float quadTexV1 = -0.5F;
   static float quadTexU2 = 0.5F;
   static float quadTexV2 = 0.5F;
   static float quadTexU3 = -0.5F;
   static float quadTexV3 = 0.5F;
   static double yawOffsetConstant = 90.0;
   static String attackLifeKey = "По миру";
   static String attackMotionKey = "От ударов";
   static String motionTypeWorldKey = "По миру";
   static float noMotionSentinel = -1337.1488F;
   static String worldSpawnKey = "По миру";
   static double easeOutExponent = 5.0;
   static String worldMotionKeyLabel = "По миру";
   static String attackMotionNoneLabel = "Не использовать";
   ModeSetting worldMotionSetting;
   static String attackSpawnKey = "От ударов";
   static String attackMotionNoneVal = "Не использовать";
   ModeSetting field_Lsg2;
   static String worldSpawnAttackLabel = "По миру";
   FloatSliderSetting attackDistSetting;
   FloatSliderSetting attackLifetimeSetting;
   static float yawMin = -180.0F;
   static float yawMax = 180.0F;
   static float pitchMin = -90.0F;
   static float pitchMax = 90.0F;
   static float distDivisor = 5.0F;
   static String LABEL_EVENTS_RU = "События";
   static String LABEL_EVENTS_EN = "Events";
   static String LABEL_WORLD_EN;
   static String LABEL_ATTACK_EN = "World";
   static String LABEL_TEXTURES_RU;
   static String LABEL_TEXTURES_EN = "Attack";
   static String TEX_CROSS = "Текстуры";
   static String TEX_CROWN = "Textures";
   static String TEX_DOLLAR;
   static String TEX_HEART = "Cross";
   static String TEX_LIGHTNING;
   static String TEX_LINE = "Crown";
   static String TEX_POINT;
   static String TEX_RHOMBUS = "Dollar";
   static String TEX_SNOWFLAKE;
   static String TEX_STAR = "Heart";
   static String TEX_TRIANGLE;
   static String field_String = "Lightning";
   static String MOTION_NONE;
   static String MOTION_RANDOM = "Line";
   static String MOTION_TO_TARGET;
   static String MOTION_FROM_SOURCE = "Point";
   static String MOTION_LEFT_CAMERA;
   static String MOTION_RIGHT_CAMERA = "Rhombus";
   static String MOTION_FORWARD_CAMERA;
   static String field_String2 = "Snowflake";
   static String MOTION_BACKWARD_CAMERA;
   static String renderModeKey = "Star";
   static String renderModeLabel;
   static String texturesCategoryLabel = "Triangle";
   MultiBoxSetting textureSettings;
   static String renderDisplayLabel = "Отображать как...";
   static String renderLabel = "Render";
   static String texturesCategoryLabelRu = "Текстуры";
   static String maxScaleLabel;
   static String dynamicScaleLabel;
   ModeSetting field_Lsg3;
   static String scaleAlphaLabel = "Макс. масштаб";
   static float maxScaleDefault = 0.5F;
   static float scaleMin = 0.1F;
   static float scaleMinAlt = 0.05F;
   static String scaleLabel = "Scale";
   FloatSliderSetting worldLifeSetting;
   static String smoothLabel = "Динам. масштаб";
   static String bloomLabel = "Scale Alpha";
   BooleanSetting smoothEnabled;
   static String rainbowLabel = "Сгладить пиксели текстуры";
   static String bloomLabelEn = "Smooth";
   BooleanSetting dynamicScaleEnabled;
   static String worldCountLabel = "Яркий режим";
   static String worldDistLabel = "Bloom";
   static String worldSpawnLabel = "Радужные цвета";
   static String worldSpawnLabelRu = "Rainbow";
   static String worldMotionNoneLabel = "Добавлять за тик по миру";
   static float worldCountMin = 4.0F;
   static float worldCountMax = 15.0F;
   static String worldCountKey = "World Count";
   FloatSliderSetting attackCountSetting;
   static String worldDistKey = "Макс. разброс дистанции по миру";
   static float worldDistMin = 10.0F;
   static float worldDistMax = 24.0F;
   static String worldSpawnKey2 = "World Dist";
   static String worldSpawnAlwaysLabel = "Направить при спавне по миру";
   static String worldMotionNoneKey = "World Spawn";
   static String worldMotionKeyLabel2 = "Случайно";
   static String worldMotionAlwaysLabel;
   static String worldMotionKey;
   static String worldLifeKey;
   static String worldLifeMin;
   static String worldLifeLabel;
   static String attackCountKey;
   static String attackCountLabel;
   static String attackDistKey;
   ModeSetting worldMotionSettingAlt;
   static String attackDistKeyLabel = "Толкать всегда для мира";
   static String attackSpawnLabel = "World Motion";
   static String attackSpawnNoneLabel = "Не использовать";
   static String attackMotionKey2;
   static String attackLifeKey2;
   static String attackLifeLabel;
   static String attackLifeRuLabel;
   static String attackAlwaysMotionLabel;
   static String attackMotionAlwaysKey;
   static String attackMotionLabel;
   static String speedKey;
   static String speedLabel;
   static String gravityKey;
   static String gravityLabel;
   static String influenceKey = "Время жизни частиц в мире";
   static float speedInitDefault = 2500.0F;
   static float speedMinDefault = 500.0F;
   static float speedMaxDefault = 4000.0F;
   static float speedStepDefault = 50.0F;
   static String magnetismKey = "World Life";
   FloatSliderSetting speedSetting;
   static String collideKey = "Добавлять частиц за 1 удар";
   static float gravityInit = 40.0F;
   static float gravityMin = 5.0F;
   static float gravityMax = 150.0F;
   static float gravityStep = 5.0F;
   static String attackCountLabelEn = "Attack Count";
   static String attackDistLabelEn = "Макс. разброс дистанции от ударов";
   static float influenceInit = 0.5F;
   static float influenceMin = 12.0F;
   static float influenceMax = 0.5F;
   static String magnetismLabel = "Attack Dist";
   static String collideBounceLabel = "Направить при спавне от ударов";
   static String collideLabel = "Attack Spawn";
   static String collideFromSourceLabel = "От источника";
   static String alwaysForTargetLabel;
   static String attackMotionNoneLabel2;
   static String attackMotionFromLabel;
   static String attackMotionLeftCamLabel;
   static String attackMotionRightCamLabel;
   static String attackMotionForwardCamLabel;
   static String attackMotionBackwardCamLabel;
   static String particleCollideLabel;
   ModeSetting attackMotionSetting;
   static String alwaysForAttackLabel = "Толкать всегда для цели";
   static String attackMotionKey3 = "Attack Motion";
   static String attackMotionNoneKey = "Не использовать";
   static String attackLifeKey3;
   static String attackLifeMinLabel;
   static String attackLifeMaxLabel;
   static String speedInitLabel;
   static String gravityFactorKey;
   static String gravityFactorLabel;
   static String influenceKey2;
   static String magnetismKey2;
   static String collideKey2;
   static String particleCollideKey;
   static String bounceLabel;
   static String attackLifeMinKey = "Время жизни частиц от удара";
   static float attackLifeMin = 1250.0F;
   static float attackLifeMinDefault = 500.0F;
   static float field_F = 4000.0F;
   static float field_F2 = 50.0F;
   static String attackLifeKey4 = "Attack Life";
   static String speedInitKey = "Стартовая скорость";
   static float speedInitDefault2 = 0.3F;
   static float speedInitMin = 0.05F;
   static float field_F3 = 0.05F;
   static String speedKey2 = "Speed";
   FloatSliderSetting gravitySetting;
   static String field_String3 = "Фактор уровня гравитации";
   static float gravityFactorDefault = 0.2F;
   static float field_F4 = -0.5F;
   static float gravityFactorMin = 0.05F;
   static String gravityKey2 = "Gravity";
   FloatSliderSetting influenceSetting;
   static String influenceLabel = "Замедление/ускорение";
   static float field_F5 = -1.0F;
   static float influenceDefault = 0.05F;
   static String magnetismLabel2 = "Influence";
   FloatSliderSetting magnetismSetting;
   static String magnetismKey3 = "Резкость поворотов движения";
   static float magnetismInit = 0.1F;
   static float magnetismMin = 0.05F;
   static String field_String4 = "Magnetism";
   FloatSliderSetting collideSetting;
   static String collideKey3 = "При столкновении";
   static String collideLabel2 = "Collide";
   static String collideBounceKey = "Отскок";
   static String particleCollideKey2;
   static String field_String5;
   static String particleCollideNoneLabel;
   static String worldSpawnKey3;
   static String field_String6;
   static String field_String7;
   static String byWorldLabel;
   static String byAttackLabel;
   static String categoryEventsLabel;
   static String field_String8;
   ModeSetting particleCollideSetting;
   static String field_String9 = "Столкновения частиц с другими";
   static String categoryTexturesLabel = "Particle Collide";
   BooleanSetting particleCollideEnabled;
   CopyOnWriteArrayList activeParticles;
   static float alphaFuncReset = 0.1F;
   static String worldCountLabelRu = "От ударов";
   static float halfPoint = 0.5F;
   static String worldMotionKey3 = "По миру";
   float thirdPersonYawOffset;
   float boxSizeDivisor;
   static String attackDistLabelRu = "От ударов";
   static String motionNoXZLabel = "Без толчка по XZ";
   float motionSentinelVal;
   static String motionRandomLabel = "Случайно";
   static float randomYawRange = 360.0F;
   static float field_F6 = -90.0F;
   static float randomPitchMin = 90.0F;
   static String motionToTargetLabel = "На источник";
   static String motionFromSourceLabel = "От источника";
   static String motionLeftCameraLabel = "Влево от камеры";
   float cameraLeftOffset;
   static String motionRightCameraLabel = "Вправо от камеры";
   float cameraRightOffset;
   static String field_String10 = "Вперед от камеры";
   String motionBackwardCameraLabel;
   float backwardAngle;
   static String attackLifeMaxKey = "От ударов";
   static float eyeHeightFraction = 0.5F;

   private float easeInOut(float var1) {
      return var1 < easeThreshold ? 2.0F * var1 * var1 : 1.0F - (float)Math.pow((double)(easeCoefficient * var1 + 2.0F), easeExponent) / 2.0F;
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof 2Т) {
         this.clearOrTickParticles(false);
         if (this.field_Lsg.isCheckedByNameOnly(spawnByWorldKey) && particleTypeList.player != null) {
            this.spawnAttackParticles(particleTypeList.player);
         }
      }

      if (var1 instanceof EntityConsumerNode) {
         EntityConsumerNode var2 = (EntityConsumerNode)var1;
         if (this.field_Lsg.isCheckedByNameOnly(spawnByAttackKey) && var2.target != null) {
            this.spawnWorldParticles(var2.target);
         }
      }

      if (var1 instanceof RenderEventContext) {
         RenderEventContext var3 = (RenderEventContext)var1;
         this.renderParticles(var3);
      }
   }

   private void setupGlState() {
      GL11.glEnable(3553);
      GL11.glDisable(2884);
      GL11.glDepthMask(false);
      GL11.glEnable(3042);
      GL11.glBlendFunc(770, this.bloomEnabled.getValue() ? 1 : 771);
      GL11.glAlphaFunc(516, alphaFuncRef);
   }

   public static void initTextureArray() {
      textureArray = new до[]{
         new до(texNameCross),
         new до(texNameCrown),
         new до(texNameDollar),
         new до(texNameHeart),
         new до(texNameLightning),
         new до(texNameLine),
         new до(texNamePoint),
         new до(texNameRhombus),
         new до(texNameSnowflake),
         new до(texNameStar),
         new до(texNameTriangle)
      };
   }

   private void spawnWorldParticles(ЪЮ var1) {
      this.method1232(var1, this.worldCountSetting.get().intValue(), (long)Math.round(this.worldDistSetting.get().floatValue()));
   }

   private int getRandomColor() {
      return this.rainbowEnabled.getValue() ? Color.HSBtoRGB(this.random.nextFloat(), rainbowSaturation, 1.0F) : ColorUtil.getDefaultColor(0.0F);
   }

   private void method3170(MatrixStack var1, Я3 var2, ЖБ var3, int var4) {
      var3.begin(7, лМ.POSITION_TEX_COLOR);
      var3.Х(var1.peek().getKey(), quadTexU0, quadTexV0, 0.0F)
         .tex(0.0F, 0.0F)
         .color(ColorUtil.getRed(var4), ColorUtil.getGreen(var4), ColorUtil.getBlue(var4), ColorUtil.getAlphaChannel(var4))
         .endVertex();
      var3.Х(var1.peek().getKey(), quadTexU1, quadTexV1, 0.0F)
         .tex(1.0F, 0.0F)
         .color(ColorUtil.getRed(var4), ColorUtil.getGreen(var4), ColorUtil.getBlue(var4), ColorUtil.getAlphaChannel(var4))
         .endVertex();
      var3.Х(var1.peek().getKey(), quadTexU2, quadTexV2, 0.0F)
         .tex(1.0F, 1.0F)
         .color(ColorUtil.getRed(var4), ColorUtil.getGreen(var4), ColorUtil.getBlue(var4), ColorUtil.getAlphaChannel(var4))
         .endVertex();
      var3.Х(var1.peek().getKey(), quadTexU3, quadTexV3, 0.0F)
         .tex(0.0F, 1.0F)
         .color(ColorUtil.getRed(var4), ColorUtil.getGreen(var4), ColorUtil.getBlue(var4), ColorUtil.getAlphaChannel(var4))
         .endVertex();
      var2.draw();
   }

   private float[] method7699(double var1, double var3, double var5, double var7, double var9, double var11) {
      double var13 = var7 - var1;
      double var15 = var9 - var3;
      double var17 = var11 - var5;
      double var19 = Math.sqrt(var13 * var13 + var17 * var17);
      return new float[]{(float)(Math.toDegrees(Math.atan2(var17, var13)) - yawOffsetConstant), (float)(-Math.toDegrees(Math.atan2(var15, var19)))};
   }

   private boolean isAnyTextureEnabled() {
      return this.field_Lsg.isCheckedByNameOnly(attackLifeKey) || this.field_Lsg.isCheckedByNameOnly(attackMotionKey);
   }

   @Override
   public void onEnable() {
      this.clearOrTickParticles(true);
      super.onEnable();
   }

   private double[] method1531(double var1, float var3, float var4, double var5) {
      double var7 = !(var1 > 0.0) && var5 != 0.0 ? var5 : var1;
      double[] var9 = this.method9656(var3, var4, var7);
      if (var3 == noMotionSentinel) {
         var9[0] = 0.0;
         var9[2] = 0.0;
      }

      return var9;
   }

   private boolean isActiveWithTexture() {
      return this.isAnyTextureEnabled() && this.hasActiveTextures();
   }

   private void method7076(MatrixStack var1, double[] var2, float var3, float var4, Runnable var5) {
      var1.push();
      var1.translate(
         var2[0] - particleTypeList.getRenderManager().renderPosX(),
         var2[1] - particleTypeList.getRenderManager().renderPosY(),
         var2[2] - particleTypeList.getRenderManager().renderPosZ()
      );
      var1.scale(var4, var4, var4);
      var1.multiply(particleTypeList.getRenderManager().getCameraOrientation());
      var1.multiply(0с.ZP.rotationDegrees(var3));
      var5.run();
      var1.pop();
   }

   private float easeOut(float var1) {
      return 1.0F - (float)Math.pow((double)(1.0F - var1), easeOutExponent);
   }

   private float randomRange(float var1, float var2) {
      float var3 = Math.min(var1, var2);
      float var4 = Math.max(var1, var2);
      return var3 + this.random.nextFloat() * (var4 - var3);
   }

   private double lerp(double var1, double var3, double var5) {
      return var1 + (var3 - var1) * var5;
   }

   @Override
   public void onDisable() {
      this.clearOrTickParticles(true);
      super.onDisable();
   }

   private Ды findValidSpawnPos(Ды var1, ЪЮ var2) {
      if (particleTypeList.world == null) {
         return null;
      } else {
         float var3 = var2 != null && var2 != particleTypeList.player
            ? this.attackLifetimeSetting.get().floatValue()
            : this.attackDistSetting.get().floatValue();

         for (int var4 = 0; var4 < 10; var4++) {
            float var5 = this.randomRange(yawMin, yawMax);
            float var6 = this.randomRange(pitchMin, pitchMax);
            float var7 = this.randomRange(var3 / distDivisor, var3);
            double[] var8 = this.method9656(var5, var6, (double)var7);
            Ды var9 = var1.add(var8[0], var8[1], var8[2]);
            if (!particleTypeList.world.getBlockState(new цМ(var9.x, var9.y, var9.z)).getMaterial().blocksMovement()) {
               return var9;
            }
         }

         return null;
      }
   }

   public ParticleEffectModule() {
      this.field_Lsg = new MultiBoxSetting(
         LABEL_EVENTS_RU,
         LABEL_EVENTS_EN,
         new BooleanSetting(LABEL_WORLD_EN, true, LABEL_ATTACK_EN),
         new BooleanSetting(LABEL_TEXTURES_RU, true, LABEL_TEXTURES_EN)
      );
      this.textureSettings = new MultiBoxSetting(
            TEX_CROSS,
            TEX_CROWN,
            new BooleanSetting(TEX_DOLLAR, true, TEX_HEART),
            new BooleanSetting(TEX_LIGHTNING, true, TEX_LINE),
            new BooleanSetting(TEX_POINT, true, TEX_RHOMBUS),
            new BooleanSetting(TEX_SNOWFLAKE, true, TEX_STAR),
            new BooleanSetting(TEX_TRIANGLE, true, field_String),
            new BooleanSetting(MOTION_NONE, true, MOTION_RANDOM),
            new BooleanSetting(MOTION_TO_TARGET, true, MOTION_FROM_SOURCE),
            new BooleanSetting(MOTION_LEFT_CAMERA, true, MOTION_RIGHT_CAMERA),
            new BooleanSetting(MOTION_FORWARD_CAMERA, true, field_String2),
            new BooleanSetting(MOTION_BACKWARD_CAMERA, true, renderModeKey),
            new BooleanSetting(renderModeLabel, true, texturesCategoryLabel)
         )
         .setVisibilitySupplier(this::isAnyTextureEnabled);
      this.field_Lsg3 = new ModeSetting(renderDisplayLabel, renderLabel, texturesCategoryLabelRu, maxScaleLabel, dynamicScaleLabel)
         .setVisibility(this::isActiveWithTexture);
      this.worldLifeSetting = new FloatSliderSetting(scaleAlphaLabel, maxScaleDefault, scaleMin, 1.0F, scaleMinAlt, scaleLabel)
         .withSupplier(this::isActiveWithTexture);
      this.smoothEnabled = new BooleanSetting(smoothLabel, true, bloomLabel).setSupplier(this::isActiveWithTexture);
      this.dynamicScaleEnabled = new BooleanSetting(rainbowLabel, false, bloomLabelEn).setSupplier(this::isActiveWithTexture);
      this.bloomEnabled = new BooleanSetting(worldCountLabel, true, worldDistLabel).setSupplier(this::isActiveWithTexture);
      this.rainbowEnabled = new BooleanSetting(worldSpawnLabel, false, worldSpawnLabelRu).setSupplier(this::isActiveWithTexture);
      this.attackCountSetting = new FloatSliderSetting(worldMotionNoneLabel, worldCountMin, 1.0F, worldCountMax, 1.0F, worldCountKey)
         .withSupplier(() -> this.field_Lsg.isCheckedByNameOnly(worldSpawnKey) && this.hasActiveTextures());
      this.attackDistSetting = new FloatSliderSetting(worldDistKey, worldDistMin, 1.0F, worldDistMax, 1.0F, worldSpawnKey2)
         .withSupplier(() -> this.field_Lsg.isCheckedByNameOnly(motionTypeWorldKey) && this.hasActiveTextures());
      this.worldMotionSettingAlt = new ModeSetting(
            worldSpawnAlwaysLabel,
            worldMotionNoneKey,
            worldMotionKeyLabel2,
            worldMotionAlwaysLabel,
            worldMotionKey,
            worldLifeKey,
            worldLifeMin,
            worldLifeLabel,
            attackCountKey,
            attackCountLabel,
            attackDistKey
         )
         .setVisibility(() -> this.field_Lsg.isCheckedByNameOnly(worldSpawnAttackLabel) && this.hasActiveTextures());
      this.worldMotionSetting = new ModeSetting(
            attackDistKeyLabel,
            attackSpawnLabel,
            attackSpawnNoneLabel,
            attackMotionKey2,
            attackLifeKey2,
            attackLifeLabel,
            attackLifeRuLabel,
            attackAlwaysMotionLabel,
            attackMotionAlwaysKey,
            attackMotionLabel,
            speedKey,
            speedLabel,
            gravityKey,
            gravityLabel
         )
         .setVisibility(() -> this.field_Lsg.isCheckedByNameOnly(worldMotionKey3) && this.hasActiveTextures());
      this.speedSetting = new FloatSliderSetting(influenceKey, speedInitDefault, speedMinDefault, speedMaxDefault, speedStepDefault, magnetismKey)
         .withSupplier(() -> this.field_Lsg.isCheckedByNameOnly(categoryWorldKey) && this.hasActiveTextures());
      this.worldCountSetting = new FloatSliderSetting(collideKey, gravityInit, gravityMin, gravityMax, gravityStep, attackCountLabelEn)
         .withSupplier(() -> this.field_Lsg.isCheckedByNameOnly(attackLifeMaxKey) && this.hasActiveTextures());
      this.attackLifetimeSetting = new FloatSliderSetting(attackDistLabelEn, 2.0F, influenceInit, influenceMin, influenceMax, magnetismLabel)
         .withSupplier(() -> this.field_Lsg.isCheckedByNameOnly(attackDistLabelRu) && this.hasActiveTextures());
      this.attackMotionSetting = new ModeSetting(
            collideBounceLabel,
            collideLabel,
            collideFromSourceLabel,
            alwaysForTargetLabel,
            attackMotionNoneLabel2,
            attackMotionFromLabel,
            attackMotionLeftCamLabel,
            attackMotionRightCamLabel,
            attackMotionForwardCamLabel,
            attackMotionBackwardCamLabel,
            particleCollideLabel
         )
         .setVisibility(() -> this.field_Lsg.isCheckedByNameOnly(motionTypeAttackKey) && this.hasActiveTextures());
      this.field_Lsg2 = new ModeSetting(
            alwaysForAttackLabel,
            attackMotionKey3,
            attackMotionNoneKey,
            attackLifeKey3,
            attackLifeMinLabel,
            attackLifeMaxLabel,
            speedInitLabel,
            gravityFactorKey,
            gravityFactorLabel,
            influenceKey2,
            magnetismKey2,
            collideKey2,
            particleCollideKey,
            bounceLabel
         )
         .setVisibility(() -> this.field_Lsg.isCheckedByNameOnly(categoryAttackKey) && this.hasActiveTextures());
      this.worldDistSetting = new FloatSliderSetting(attackLifeMinKey, attackLifeMin, attackLifeMinDefault, field_F, field_F2, attackLifeKey4)
         .withSupplier(() -> this.field_Lsg.isCheckedByNameOnly(worldCountLabelRu) && this.hasActiveTextures());
      this.gravitySetting = new FloatSliderSetting(speedInitKey, speedInitDefault2, speedInitMin, 1.0F, field_F3, speedKey2)
         .withSupplier(this::isActiveWithTexture);
      this.influenceSetting = new FloatSliderSetting(field_String3, gravityFactorDefault, field_F4, 1.0F, gravityFactorMin, gravityKey2)
         .withSupplier(this::isActiveWithTexture);
      this.magnetismSetting = new FloatSliderSetting(influenceLabel, 0.0F, field_F5, 1.0F, influenceDefault, magnetismLabel2)
         .withSupplier(this::isActiveWithTexture);
      this.collideSetting = new FloatSliderSetting(magnetismKey3, 1.0F, magnetismInit, 2.0F, magnetismMin, field_String4)
         .withSupplier(
            () -> this.isActiveWithTexture()
                  && (
                     this.field_Lsg.isCheckedByNameOnly(worldMotionKeyLabel) && !attackMotionNoneLabel.equals(this.worldMotionSetting.getValue())
                        || this.field_Lsg.isCheckedByNameOnly(attackSpawnKey) && !attackMotionNoneVal.equals(this.field_Lsg2.getValue())
                  )
         );
      this.particleCollideSetting = new ModeSetting(
            collideKey3,
            collideLabel2,
            collideBounceKey,
            particleCollideKey2,
            field_String5,
            particleCollideNoneLabel,
            worldSpawnKey3,
            field_String6,
            field_String7,
            byWorldLabel,
            byAttackLabel,
            categoryEventsLabel,
            field_String8
         )
         .setVisibility(this::isActiveWithTexture);
      this.particleCollideEnabled = new BooleanSetting(field_String9, false, categoryTexturesLabel).setSupplier(this::isActiveWithTexture);
      this.random = new SecureRandom();
      this.activeParticles = new CopyOnWriteArrayList();
      this.addSettings(
         new AbstractModuleSetting[]{
            this.field_Lsg,
            this.textureSettings,
            this.field_Lsg3,
            this.worldLifeSetting,
            this.smoothEnabled,
            this.dynamicScaleEnabled,
            this.bloomEnabled,
            this.rainbowEnabled,
            this.attackCountSetting,
            this.attackDistSetting,
            this.worldMotionSettingAlt,
            this.worldMotionSetting,
            this.speedSetting,
            this.worldCountSetting,
            this.attackLifetimeSetting,
            this.attackMotionSetting,
            this.field_Lsg2,
            this.worldDistSetting,
            this.gravitySetting,
            this.influenceSetting,
            this.magnetismSetting,
            this.collideSetting,
            this.particleCollideSetting,
            this.particleCollideEnabled
         }
      );
   }

   private void renderParticles(RenderEventContext var1) {
      if (!this.activeParticles.isEmpty()) {
         Я3 var2 = Я3.getInstance();
         ЖБ var3 = var2.getBuffer();

         for (CosmicParticle var5 : this.activeParticles) {
            var5.render(var1, var2, var3);
         }
      }
   }

   private boolean containsIgnoreCase(String var1, String var2) {
      return var1 != null && var1.toLowerCase().contains(var2.toLowerCase());
   }

   private void resetGlState() {
      GL11.glAlphaFunc(516, alphaFuncReset);
      GL11.glBlendFunc(770, 771);
      GL11.glDisable(3042);
      GL11.glDepthMask(true);
      GL11.glEnable(2884);
   }

   private boolean hasActiveTextures() {
      for (BooleanSetting var2 : this.textureSettings.checkboxList) {
         if (var2.getValue()) {
            return true;
         }
      }

      return false;
   }

   private void spawnAttackParticles(ЪЮ var1) {
      this.method1232(var1, this.attackCountSetting.get().intValue(), (long)Math.round(this.speedSetting.get().floatValue()));
   }

   private double[] method9656(float var1, float var2, double var3) {
      float var5 = (float)Math.toRadians((double)var1);
      float var6 = (float)Math.toRadians((double)var2);
      return new double[]{(double)(-УХ.sin(var5) * УХ.cos(var6)) * var3, (double)(-УХ.sin(var6)) * var3, (double)(УХ.cos(var5) * УХ.cos(var6)) * var3};
   }

   private float lerpFloat(float var1, float var2, float var3) {
      return var1 + (var2 - var1) * var3;
   }

   private до selectRandomTexture() {
      ArrayList var1 = new ArrayList();

      for (int var2 = 0; var2 < textureArray.length && var2 < this.textureSettings.checkboxList.size(); var2++) {
         if (this.textureSettings.isCheckedByIndex(var2)) {
            var1.add(textureArray[var2]);
         }
      }

      return var1.isEmpty() ? null : (до)var1.get(this.random.nextInt(var1.size()));
   }

   private float[] method6005(double var1, double var3, double var5) {
      return this.method7699(0.0, 0.0, 0.0, var1, var3, var5);
   }

   private float triangleWave(float var1) {
      return var1 <= halfPoint ? var1 * 2.0F : (1.0F - var1) * 2.0F;
   }

   private float getPlayerYaw() {
      if (particleTypeList.player == null) {
         return 0.0F;
      } else {
         float var1 = particleTypeList.player.rotationYaw;
         if (particleTypeList.gameSettings.getPointOfView().func_243193_b()) {
            var1 += thirdPersonYawOffset;
         }

         return var1;
      }
   }

   private float[] method2572(Ды var1, Ды var2) {
      return this.method7699(var1.x, var1.y, var1.z, var2.x, var2.y, var2.z);
   }

   private float clampedAngle(float var1, float var2, float var3) {
      float var4 = УХ.wrapDegrees(var2 - var1);
      return var1 + УХ.clamp(var4, -var3, var3);
   }

   private void method7645(double[] var1, float var2, int var3) {
      Ды var4 = particleTypeList.getRenderManager().info.getProjectedView();
      float var5 = var2 / boxSizeDivisor;
      RenderUtil.drawAABBOutline(
         new эл(
            var1[0] - (double)var5 - var4.x,
            var1[1] - (double)var5 - var4.y,
            var1[2] - (double)var5 - var4.z,
            var1[0] + (double)var5 - var4.x,
            var1[1] + (double)var5 - var4.y,
            var1[2] + (double)var5 - var4.z
         ),
         ColorUtil.method6692(var3, Math.max(25, ColorUtil.getAlphaChannel(var3)))
      );
   }

   private float[] method7278(Ды var1, Ды var2, ЪЮ var3) {
      String var4 = var3 != null && var3 != particleTypeList.player ? this.attackMotionSetting.getValue() : this.worldMotionSettingAlt.getValue();
      if (motionNoXZLabel.equals(var4)) {
         return new float[]{motionSentinelVal, 0.0F};
      } else if (motionRandomLabel.equals(var4)) {
         return new float[]{this.randomRange(0.0F, randomYawRange), this.randomRange(field_F6, randomPitchMin)};
      } else if (motionToTargetLabel.equals(var4)) {
         return this.method2572(var1, var2);
      } else if (motionFromSourceLabel.equals(var4)) {
         return this.method2572(var2, var1);
      } else if (motionLeftCameraLabel.equals(var4)) {
         return new float[]{this.getPlayerYaw() - cameraLeftOffset, 0.0F};
      } else if (motionRightCameraLabel.equals(var4)) {
         return new float[]{this.getPlayerYaw() + cameraRightOffset, 0.0F};
      } else if (field_String10.equals(var4)) {
         return new float[]{this.getPlayerYaw(), 0.0F};
      } else {
         return motionBackwardCameraLabel.equals(var4) ? new float[]{this.getPlayerYaw() + backwardAngle, 0.0F} : new float[]{0.0F, 0.0F};
      }
   }

   private Ды getEyePos(ЪЮ var1, float var2) {
      Object var3 = var1 == null ? particleTypeList.player : var1;
      return var3 == null
         ? null
         : ((ЪЮ)var3).getEyePosition(particleTypeList.getRenderPartialTicks()).add(0.0, (double)(-((ЪЮ)var3).getEyeHeight() * var2), 0.0);
   }

   private void clearOrTickParticles(boolean var1) {
      if (var1) {
         this.activeParticles.clear();
      } else {
         this.activeParticles.removeIf(CosmicParticle::isDead);

         for (CosmicParticle var3 : this.activeParticles) {
            var3.method9045();
         }
      }
   }

   private void method1232(ЪЮ var1, int var2, long var3) {
      Object var5 = var1 == null ? particleTypeList.player : var1;
      if (var5 != null && var2 > 0 && this.hasActiveTextures()) {
         Ды var6 = this.getEyePos((ЪЮ)var5, eyeHeightFraction);
         if (var6 != null) {
            Ды var7 = ((ЪЮ)var5).getEyePosition(particleTypeList.getRenderPartialTicks()).add(0.0, (double)(-((ЪЮ)var5).getEyeHeight() / 2.0F), 0.0);

            for (int var8 = 0; var8 < var2; var8++) {
               Ды var9 = this.findValidSpawnPos(var7, (ЪЮ)var5);
               до var10 = this.selectRandomTexture();
               if (var9 != null && var10 != null) {
                  this.activeParticles
                     .add(
                        new CosmicParticle(
                           this,
                           var10,
                           var9,
                           null,
                           this.gravitySetting.get().floatValue(),
                           this.method7278(var6, var9, (ЪЮ)var5),
                           (float)var3,
                           this.getRandomColor(),
                           new MobSpawnParamsSupplier(this, (ЪЮ)var5)
                        )
                     );
               }
            }
         }
      }
   }

   static {
      еГ = 0.0F;
   }
}
