package catlavan.module.combat;

import catlavan.config.AbstractModuleSetting;
import catlavan.config.BooleanSetting;
import catlavan.config.FloatSliderSetting;
import catlavan.config.MultiBoxSetting;
import catlavan.event.Event;
import catlavan.module.Module;
import catlavan.network.PlayerMovePacket;
import catlavan.util.BiConsumerImpl;
import catlavan.util.McContextHolder;
import catlavan.util.MouseSensitivityUtil;
import catlavan.util.MovementUtil;
import catlavan.util.SmoothValueAnimation;
import java.util.ArrayList;
import java.util.Comparator;
import sg.8衣;
import sg.Ды;
import sg.Л;
import sg.М3;
import sg.Тк;
import sg.УХ;
import sg.жФ;
import sg.жм;
import sg.мЕ;
import sg.оТ;
import sg.ск;
import sg.ч7;
import sg.衣х;
import sg.西ж;

public class ProjectileAimBotModule extends Module implements McContextHolder {
   static 西ж mc;
   float yawOffset;
   static ск currentTarget;
   static boolean isAiming = false;
   衣х aimRotation;
   static MultiBoxSetting field_Lsg;
   static FloatSliderSetting distanceSlider;
   float fovAngle;
   float pitchFov;
   double yawOffsetDeg;
   float pitchMin;
   float pitchMax;
   long jitterPeriodMs;
   long jitterHalfPeriodMs;
   float yawSmoothDivisor;
   float pitchSmoothDivisor;
   float pitchClampMin;
   float pitchClampMax;
   float yawSmoothFactor;
   float pitchSmoothFactor;
   float pitchClampMin2;
   float pitchClampMax2;
   String moduleNameRu;
   String moduleNameEn;
   String optionTridentName;
   String optionCrossbowName;
   String optionBowName;
   String unusedStrE;
   String unusedStrU;
   String unusedStrW;
   String distanceSliderName;
   float distanceDefault;
   float distanceMin;
   float distanceMax;
   String distanceDisplayName;

   private float[] calcYawPitchToEntity(ск var1) {
      double var2 = var1.getPosX() - mc.player.getPosX();
      double var4 = var1.getPosY() + (double)var1.getEyeHeight() - (mc.player.getPosY() + (double)mc.player.getEyeHeight());
      double var6 = var1.getPosZ() - mc.player.getPosZ();
      double var8 = Math.sqrt(var2 * var2 + var6 * var6);
      float var10 = (float)Math.toDegrees(Math.atan2(var6, var2)) - yawOffset;
      float var11 = (float)(-Math.toDegrees(Math.atan2(var4, var8)));
      return new float[]{var10, var11};
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof PlayerMovePacket) {
         PlayerMovePacket var2 = (PlayerMovePacket)var1;
         if (currentTarget != null && isAiming) {
            MovementUtil.setMovementInput(var2, aimRotation.x);
         }
      }

      if (var1 instanceof жм) {
         isAiming = false;
         мЕ var10 = mc.player.getHeldItemMainhand();
         if (!BiConsumerImpl.й.module0.enabled && (mc.player.isHandActive() || var10.getItem() == оТ.CROSSBOW)) {
            if (field_Lsg.isCheckedByIndex(0) && var10.getItem() == оТ.TRIDENT) {
               isAiming = true;
            }

            if (field_Lsg.isCheckedByIndex(1) && var10.getItem() == оТ.CROSSBOW) {
               isAiming = true;
            }

            if (field_Lsg.isCheckedByIndex(2) && var10.getItem() == оТ.BOW) {
               isAiming = true;
            }
         }

         if (currentTarget != null && isAiming) {
            this.updateAimRotation();
         } else if (currentTarget != null) {
            currentTarget = null;
         }
      }

      if (var1 instanceof жм) {
         ArrayList var11 = new ArrayList();

         for (М3 var4 : mc.world.getPlayers()) {
            boolean var5 = true;
            if (!this.hasLineOfSight(var4)) {
               var5 = false;
            }

            if (mc.player.getDistance(var4) > (float)distanceSlider.get().intValue()) {
               var5 = false;
            }

            if (var4 != mc.player && !BiConsumerImpl.й.contains(var4.getName().getString()) && var5) {
               float var6 = fovAngle;
               float[] var7 = this.calcYawPitchToEntity(var4);
               float var8 = УХ.wrapDegrees(var7[0] - mc.player.rotationYaw);
               float var9 = Math.abs(var7[1] - mc.player.rotationPitch);
               if (!(Math.abs(var8) > var6 / 2.0F) && !(var9 > pitchFov)) {
                  var11.add(var4);
               } else if (var4 == currentTarget) {
                  currentTarget = null;
               }
            }

            if (currentTarget != null && var4 == currentTarget && !var5) {
               currentTarget = null;
            }
         }

         if (currentTarget == null) {
            if (!var11.isEmpty()) {
               var11.sort(Comparator.comparingDouble(var0 -> mc.player.getDistanceSq(var0.getPosX(), var0.getPosY(), var0.getPosZ())));
               currentTarget = (ск)var11.get(0);
            } else {
               currentTarget = null;
            }
         }
      }

      if (var1 instanceof SmoothValueAnimation) {
         SmoothValueAnimation var12 = (SmoothValueAnimation)var1;
         if (currentTarget == null) {
            aimRotation = new 衣х(var12.getCurrentValue(), var12.getStartValue());
            isAiming = false;
         }

         if (currentTarget != null && isAiming) {
            mc.player.rotationYawHead = aimRotation.x;
            mc.player.renderYawOffset = aimRotation.x;
            mc.player.rotationPitchHead = aimRotation.y;
            var12.setCurrentValue(aimRotation.x);
            var12.setStartValue(aimRotation.y);
         }
      }
   }

   public ProjectileAimBotModule() {
      this.addSettings(new AbstractModuleSetting[]{field_Lsg, distanceSlider});
   }

   @Override
   public void onDisable() {
      currentTarget = null;
   }

   private boolean hasLineOfSight(ск var1) {
      Ды var2 = var1.getPositionVec().add(0.0, (double)var1.getEyeHeight(), 0.0);
      Ды var3 = mc.player.getPositionVec();
      Ды var4 = var3.add(0.0, (double)mc.player.getEyeHeight(), 0.0);
      8衣 var5 = mc.world.rayTraceBlocks(new жФ(var4, var2, Тк.OUTLINE, Л.NONE, mc.player));
      return var5.getType() == ч7.MISS;
   }

   private void updateAimRotation() {
      Ды var1 = currentTarget.getPositionVec().add(0.0, (double)currentTarget.getHeight(), 0.0).subtract(mc.player.getEyePosition(1.0F));
      float var2 = (float)УХ.wrapDegrees(Math.toDegrees(Math.atan2(var1.z, var1.x)) - yawOffsetDeg);
      float var3 = (float)(-Math.toDegrees(Math.atan2(var1.y, Math.hypot(var1.x, var1.z))));
      float var4 = УХ.wrapDegrees(var2 - aimRotation.x);
      float var5 = УХ.wrapDegrees(var3 - aimRotation.y);
      int var6 = (int)var4;
      float var7 = aimRotation.x + (float)var6;
      float var8 = УХ.clamp(aimRotation.y + var5, pitchMin, pitchMax);
      float var9 = MouseSensitivityUtil.getSensitivityStep();
      var7 -= (var7 - aimRotation.x) % var9;
      var8 -= (var8 - aimRotation.y) % var9;
      float var10;
      float var11;
      if (System.currentTimeMillis() % jitterPeriodMs > jitterHalfPeriodMs) {
         var10 = var7 - 0.0F;
         var11 = var8 + 0.0F;
      } else {
         var10 = var7 + 0.0F;
         var11 = var8 - 0.0F;
      }

      float var12 = aimRotation.x / yawSmoothDivisor;
      float var13 = УХ.clamp(aimRotation.y / pitchSmoothDivisor, pitchClampMin, pitchClampMax);
      var12 = aimRotation.x + (var10 - aimRotation.x) / yawSmoothFactor;
      var13 = УХ.clamp(aimRotation.y + (var11 - aimRotation.y) / pitchSmoothFactor, pitchClampMin2, pitchClampMax2);
      float var14 = MouseSensitivityUtil.getSensitivityStep();
      var12 -= (var12 - aimRotation.x) % var14;
      var13 -= (var13 - aimRotation.y) % var14;
      aimRotation = new 衣х(var12, var13);
   }

   @Override
   public void onEnable() {
   }

   public static void initModule() {
      aimRotation = new 衣х(0.0F, 0.0F);
      field_Lsg = new MultiBoxSetting(
         moduleNameRu,
         moduleNameEn,
         new BooleanSetting(optionTridentName, true, optionCrossbowName),
         new BooleanSetting(optionBowName, true, unusedStrE),
         new BooleanSetting(unusedStrU, true, unusedStrW)
      );
      distanceSlider = new FloatSliderSetting(distanceSliderName, distanceDefault, distanceMin, distanceMax, 1.0F, distanceDisplayName);
      isAiming = false;
   }
}
