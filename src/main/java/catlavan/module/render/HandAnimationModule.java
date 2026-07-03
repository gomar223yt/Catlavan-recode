package catlavan.module.render;

import catlavan.config.AbstractModuleSetting;
import catlavan.config.BooleanSetting;
import catlavan.config.FloatSliderSetting;
import catlavan.config.ModeSetting;
import catlavan.event.Event;
import catlavan.module.Module;
import catlavan.module.combat.KillAuraModule;
import catlavan.render.MatrixStack;
import catlavan.util.McContextHolder;
import sg.0Щ;
import sg.0с;
import sg.Иц;
import sg.Мщ;
import sg.УХ;
import sg.Чх;
import sg.аь;
import sg.жм;
import sg.мЕ;
import sg.ф;
import sg.хР;
import sg.юП;
import sg.西ж;

public class HandAnimationModule extends Module implements McContextHolder {
   ModeSetting field_Lsg;
   String modeRuLabel1;
   String modeRuLabel2;
   String modeRuLabel3;
   String modeRuLabel4;
   String modeRuLabel5;
   String modeRuLabel6;
   String modeRuLabel7;
   String modeEnLabel1;
   String modeEnLabel2;
   String modeEnLabel3;
   String modeEnLabel4;
   String modeEnLabel5;
   String modeEnLabel6;
   String modeEnLabel7;
   float mainHandFlipX;
   float swingThreshold;
   float swingClampMax1;
   float swingFreq1;
   float swingClampMin2;
   float swingClampMax2;
   float swingFreq2;
   float swingPiAngle;
   boolean swingPhaseFlipped;
   float axeTransX;
   float axeTransY;
   float axeTransZ;
   float axeRotY;
   float axeRotX;
   float axeRotZ;
   float axeSwordSwingRot;
   float axeSwingRot;
   double spearTransZ;
   double spearTransX;
   double spearTransY;
   double spearTransYAlt;
   double spearTransYBob;
   float spearRotY;
   float spearRotZ;
   float crossbowTransX;
   float crossbowTransY;
   float crossbowTransZ;
   float crossbowRotX;
   float crossbowRotZ;
   float crossbowSwingRot;
   float genericTransX;
   float genericTransY;
   float genericTransZ;
   float genericRotX;
   float genericRotZ;
   float genericSwingRot;
   float genericYaw;
   float blockTransX;
   float blockTransY;
   float blockTransZ;
   float blockRotX;
   float blockRotZ;
   float blockSwingRot;
   double bowTransY;
   double bowTransZ;
   double bowTransZBob;
   float bowRotY;
   float bowRotX;
   float bowSwingRot;
   float swordTransX;
   float swordTransY;
   float swordTransZ;
   float swordRotY;
   float swordRotX;
   float swordRotZ;
   float swordSwingRot;
   float shieldTransX;
   float shieldTransY;
   float shieldTransZ;
   float shieldRotX;
   float shieldRotZ;
   float shieldSwingRot;
   float defaultTransX;
   float defaultTransY;
   float defaultTransZ;
   float defaultRotX;
   float defaultRotZ;
   float defaultSwingRot;
   float defaultYaw;
   static String newModeKey = "New";
   static 西ж mc;
   аь mainHand;
   ModeSetting modeSettings;
   static String leftArmKey = "Левая рука";
   static String modeEnLabel1Alt = "Мод 1";
   static String modeEnLabel2Alt = "Mode 1";
   String modeEnLabel3Alt;
   String modeEnLabel4Alt;
   String modeEnLabel5Alt;
   String modeEnLabel6Alt;
   String modeRuLabel8;
   String modeEnLabel8;
   String modeRuLabel9;
   String modeEnLabel9;
   String fadeModeLabel;
   float swingStartThreshold;
   boolean prevSwingActive;
   static String settingModeRuLabel = "Мод";
   static String settingModeEnLabel = "Mode";
   static String settingMode1Label = "Мод 1";
   static String settingWorkAnRuLabel;
   static String settingWorkAnEnLabel;
   static String settingRightHandLabel;
   static String settingAngleRuLabel;
   static String settingAngleEnLabel;
   static String settingSwipePowerRuLabel;
   static String settingSwipePowerEnLabel;
   static String settingSwipePowerRuLabel2;
   static String settingSwipePowerEnLabel2;
   static String settingTransformLabel;
   static String settingTransformEnLabel;
   static String settingSwipeSpeedRuLabel = "Работать на";
   static String settingSwipeSpeedEnLabel = "Work an";
   static String settingSwipeSpeedRuLabel2 = "Правая рука";
   static String settingSwipeSpeedEnLabel2;
   static String settingLeftArmRuLabel;
   static String settingLeftArmEnLabel = "Angle";
   static float angleMin = 100.0F;
   static float angleMax = 360.0F;
   static String settingAngleLabel = "Angle";
   FloatSliderSetting angleSlider;
   static String settingSwipePowerLabel = "Swipe power";
   static float swipePowerMin = 8.0F;
   static float swipePowerMax = 10.0F;
   static String settingSwipePowerLabel2 = "Swipe power";
   FloatSliderSetting swipePowerSlider;
   static String settingTransformLabelAlt = "Transform";
   static float transformMax = 0.1F;
   static String settingTransformLabelAlt2 = "Transform";
   FloatSliderSetting transformSlider;
   static String settingSwipeSpeedLabel = "Swipe speed";
   static float swipeSpeedMin = 11.0F;
   static float swipeSpeedMax = 20.0F;
   static String settingSwipeSpeedLabel2 = "Swipe speed";
   FloatSliderSetting swipeSpeedSlider;
   static String settingLeftArmRuToggle = "Left arm";
   static String settingLeftArmEnToggle = "Left arm";
   BooleanSetting leftArmToggle;
   static String settingAuraOnlyRuLabel = "Only with active Aura";
   static String settingAuraOnlyEnLabel = "Only with active Aura";
   BooleanSetting auraOnlyToggle;
   static String leftArmInitialLabel = "Левая рука";
   String currentModeValue;
   static String modeUnknown2Label = "??? 2";
   static String modeEnLabel2Compat = "Mode 2";
   static String modeUnknown4Label = "??? 4";
   static String modeEnLabel4Compat = "Mode 4";
   float backEasingConstant;
   float easingMultiplier;
   float easingHalfPoint;
   double easingPower;
   double easingDivisorLow;
   double easingPower2;
   double easingAddHigh;
   double easingDivisorHigh;

   public String getCurrentMode() {
      String var1 = this.field_Lsg.getValue();
      String var10000;
      switch (var1) {
         case modeRuLabel1:
            var10000 = modeEnLabel1;
            break;
         case modeRuLabel2:
            var10000 = modeEnLabel2;
            break;
         case modeRuLabel3:
            var10000 = modeEnLabel3;
            break;
         case modeRuLabel4:
            var10000 = modeEnLabel4;
            break;
         case modeRuLabel5:
            var10000 = modeEnLabel5;
            break;
         case modeRuLabel6:
            var10000 = modeEnLabel6;
            break;
         case modeRuLabel7:
            var10000 = modeEnLabel7;
            break;
         default:
            var10000 = var1;
      }

      return var10000;
   }

   public boolean applyHandTransform(MatrixStack var1, Иц var2, ф var3, float var4, boolean var5) {
      мЕ var6 = var2.getHeldItem(var3);
      if (var6.isEmpty()) {
         return false;
      } else {
         this.updateSwingPhase(var4);
         float var7 = var5 ? mainHandFlipX : 1.0F;
         float var8 = var4 < swingThreshold
            ? УХ.sin(УХ.clamp(var4, 0.0F, swingClampMax1) * swingFreq1)
            : УХ.sin(УХ.clamp(var4, swingClampMin2, swingClampMax2) * swingFreq2);
         float var9 = this.backEasingInOut(УХ.sin(var4 * swingPiAngle));
         boolean var10 = var6.getItem() instanceof Мщ;
         boolean var11 = var6.getItem() instanceof Чх;
         boolean var12 = var6.getItem() instanceof юП;
         boolean var13 = var6.getItem() instanceof хР;
         boolean var14 = var6.getUseAction() == 0Щ.SPEAR;
         boolean var15 = var6.getUseAction() == 0Щ.BLOCK;
         boolean var16 = this.swingPhaseFlipped || var11 || var14 || var15;
         if (var16 && !var12) {
            if (var10 || var11) {
               var1.translate((double)(axeTransX * var7 * var8), (double)(axeTransY * var8), (double)(axeTransZ * var9));
               var1.multiply(0с.YP.rotationDegrees(axeRotY * var8 * var7));
               var1.multiply(0с.XN.rotationDegrees(axeRotX * var8));
               var1.multiply(0с.ZP.rotationDegrees(axeRotZ * var8 * var7));
               var1.multiply(0с.XN.rotationDegrees((var10 ? axeSwordSwingRot : axeSwingRot) * var9));
               return true;
            } else if (var14) {
               var1.translate(0.0, 0.0, spearTransZ * (double)var8);
               var1.translate(spearTransX * (double)var7 * (double)var9, spearTransY * (double)var8, spearTransYAlt * (double)var9);
               var1.translate(0.0, spearTransYBob * (double)var9, 0.0);
               var1.multiply(0с.YP.rotationDegrees(spearRotY * var8 * var7));
               var1.multiply(0с.ZP.rotationDegrees(spearRotZ * var8 * var7));
               return true;
            } else if (var13 && !var15) {
               var1.translate((double)(crossbowTransX * var7 * var8), (double)(crossbowTransY * var8), (double)(crossbowTransZ * var9));
               var1.multiply(0с.XN.rotationDegrees(crossbowRotX * var8));
               var1.multiply(0с.ZP.rotationDegrees(crossbowRotZ * var8 * var7));
               var1.multiply(0с.XN.rotationDegrees(crossbowSwingRot * var9));
               return true;
            } else if (!var15) {
               var1.translate((double)(genericTransX * var7 * var8), (double)(genericTransY * var8), (double)(genericTransZ * var9));
               var1.multiply(0с.XN.rotationDegrees(genericRotX * var8));
               var1.multiply(0с.ZP.rotationDegrees(genericRotZ * var8 * var7));
               var1.multiply(0с.XN.rotationDegrees(genericSwingRot * var9));
               var1.multiply(0с.YP.rotationDegrees(genericYaw * var9 * var7));
               return true;
            } else {
               var1.translate((double)(blockTransX * var7 * var8), (double)(blockTransY * var8), (double)(blockTransZ * var9));
               var1.multiply(0с.XN.rotationDegrees(blockRotX * var8));
               var1.multiply(0с.ZP.rotationDegrees(blockRotZ * var8 * var7));
               var1.multiply(0с.XN.rotationDegrees(blockSwingRot * var9));
               return true;
            }
         } else if (var12) {
            var1.translate(0.0, bowTransY * (double)var8, bowTransZ * (double)var8);
            var1.translate(0.0, 0.0, bowTransZBob * (double)var9);
            var1.multiply(0с.YP.rotationDegrees(bowRotY * var8));
            var1.multiply(0с.XP.rotationDegrees(bowRotX * var8));
            var1.multiply(0с.XP.rotationDegrees(bowSwingRot * var9));
            return true;
         } else if (var10) {
            var1.translate((double)(swordTransX * var7 * var8), (double)(swordTransY * var8), (double)(swordTransZ * var9));
            var1.multiply(0с.YP.rotationDegrees(swordRotY * var8 * var7));
            var1.multiply(0с.XN.rotationDegrees(swordRotX * var8));
            var1.multiply(0с.ZP.rotationDegrees(swordRotZ * var8 * var7));
            var1.multiply(0с.XN.rotationDegrees(swordSwingRot * var9));
            return true;
         } else if (var13) {
            var1.translate((double)(shieldTransX * var7 * var8), (double)(shieldTransY * var8), (double)(shieldTransZ * var9));
            var1.multiply(0с.XN.rotationDegrees(shieldRotX * var8));
            var1.multiply(0с.ZP.rotationDegrees(shieldRotZ * var8 * var7));
            var1.multiply(0с.XN.rotationDegrees(shieldSwingRot * var9));
            return true;
         } else {
            var1.translate((double)(defaultTransX * var7 * var8), (double)(defaultTransY * var8), (double)(defaultTransZ * var9));
            var1.multiply(0с.XN.rotationDegrees(defaultRotX * var8));
            var1.multiply(0с.ZP.rotationDegrees(defaultRotZ * var8 * var7));
            var1.multiply(0с.XN.rotationDegrees(defaultSwingRot * var9));
            var1.multiply(0с.YP.rotationDegrees(defaultYaw * var9 * var7));
            return true;
         }
      }
   }

   public boolean isModeOneOf(String... var1) {
      String var2 = this.field_Lsg.getValue();

      for (String var6 : var1) {
         if (var6.equals(var2)) {
            return true;
         }
      }

      return false;
   }

   @Override
   protected void onEnable() {
      super.onEnable();
      if (mc.gameSettings != null) {
         this.mainHand = mc.gameSettings.mainHand;
      }

      this.updateHandedness();
   }

   private void updateHandedness() {
      if (mc.gameSettings != null) {
         аь var1 = this.modeSettings.is(leftArmKey) ? аь.LEFT : аь.RIGHT;
         mc.gameSettings.mainHand = var1;
         if (mc.player != null) {
            mc.gameSettings.sendSettingsToServer();
         }
      }
   }

   private void updateSwingPhase(float var1) {
      boolean var2 = var1 > swingStartThreshold;
      if (var2 && !this.prevSwingActive) {
         this.swingPhaseFlipped = !this.swingPhaseFlipped;
      }

      this.prevSwingActive = var2;
   }

   public HandAnimationModule() {
      this.field_Lsg = new ModeSetting(
         settingModeRuLabel,
         settingModeEnLabel,
         settingMode1Label,
         settingWorkAnRuLabel,
         settingWorkAnEnLabel,
         settingRightHandLabel,
         settingAngleRuLabel,
         settingAngleEnLabel,
         settingSwipePowerRuLabel,
         settingSwipePowerEnLabel,
         settingSwipePowerRuLabel2,
         settingSwipePowerEnLabel2,
         settingTransformLabel,
         settingTransformEnLabel
      );
      this.modeSettings = new ModeSetting(
         settingSwipeSpeedRuLabel, settingSwipeSpeedEnLabel, settingSwipeSpeedRuLabel2, settingSwipeSpeedEnLabel2, settingLeftArmRuLabel
      );
      this.angleSlider = new FloatSliderSetting(settingLeftArmEnLabel, angleMin, 0.0F, angleMax, 1.0F, settingAngleLabel)
         .withSupplier(() -> this.isModeOneOf(modeUnknown2Label, modeEnLabel2Compat) || this.isModeOneOf(modeUnknown4Label, modeEnLabel4Compat));
      this.swipePowerSlider = new FloatSliderSetting(settingSwipePowerLabel, swipePowerMin, 1.0F, swipePowerMax, 1.0F, settingSwipePowerLabel2)
         .withSupplier(
            () -> this.isModeOneOf(modeEnLabel1Alt, modeEnLabel2Alt)
                  || this.isModeOneOf(modeEnLabel3Alt, modeEnLabel4Alt)
                  || this.isModeOneOf(modeEnLabel5Alt, modeEnLabel6Alt)
                  || this.isModeOneOf(modeRuLabel8, modeEnLabel8)
                  || this.isModeOneOf(modeRuLabel9, modeEnLabel9)
                  || this.isModeOneOf(fadeModeLabel)
         );
      this.transformSlider = new FloatSliderSetting(settingTransformLabelAlt, 0.0F, 0.0F, 1.0F, transformMax, settingTransformLabelAlt2);
      this.swipeSpeedSlider = new FloatSliderSetting(settingSwipeSpeedLabel, swipeSpeedMin, 1.0F, swipeSpeedMax, 1.0F, settingSwipeSpeedLabel2);
      this.leftArmToggle = new BooleanSetting(settingLeftArmRuToggle, false, settingLeftArmEnToggle).setSupplier(() -> this.field_Lsg.is(newModeKey));
      this.auraOnlyToggle = new BooleanSetting(settingAuraOnlyRuLabel, false, settingAuraOnlyEnLabel);
      this.currentModeValue = leftArmInitialLabel;
      this.mainHand = аь.RIGHT;
      this.addSettings(
         new AbstractModuleSetting[]{
            this.field_Lsg,
            this.modeSettings,
            this.angleSlider,
            this.swipePowerSlider,
            this.swipeSpeedSlider,
            this.transformSlider,
            this.leftArmToggle,
            this.auraOnlyToggle
         }
      );
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof жм) {
         String var2 = this.modeSettings.getValue();
         if (!var2.equals(this.currentModeValue)) {
            this.currentModeValue = var2;
            this.updateHandedness();
         }
      }
   }

   public boolean isInactive() {
      return !this.auraOnlyToggle.getValue() || KillAuraModule.target != null;
   }

   @Override
   protected void onDisable() {
      super.onDisable();
      if (mc.gameSettings != null) {
         mc.gameSettings.mainHand = this.mainHand;
         if (mc.player != null) {
            mc.gameSettings.sendSettingsToServer();
         }
      }
   }

   private float backEasingInOut(float var1) {
      float var2 = backEasingConstant;
      float var3 = var2 * easingMultiplier;
      return var1 < easingHalfPoint
         ? (float)(Math.pow((double)(2.0F * var1), easingPower) * (double)((var3 + 1.0F) * 2.0F * var1 - var3) / easingDivisorLow)
         : (float)(
            (Math.pow((double)(2.0F * var1 - 2.0F), easingPower2) * (double)((var3 + 1.0F) * (var1 * 2.0F - 2.0F) + var3) + easingAddHigh) / easingDivisorHigh
         );
   }
}
