package catlavan.module.world;

import catlavan.config.AbstractModuleSetting;
import catlavan.config.FloatSliderSetting;
import catlavan.event.Event;
import catlavan.event.RenderEventData;
import catlavan.module.Module;
import catlavan.network.PlayerMovePacket;
import catlavan.render.RenderUtil;
import catlavan.util.MathUtil;
import catlavan.util.McContextHolder;
import catlavan.util.MouseSensitivityUtil;
import catlavan.util.MovementUtil;
import catlavan.util.SmoothValueAnimation;
import java.awt.Color;
import sg.8衣;
import sg._8;
import sg.Дц;
import sg.Ды;
import sg.ММ;
import sg.Рщ;
import sg.УХ;
import sg.жм;
import sg.йщ;
import sg.оТ;
import sg.ф;
import sg.цМ;
import sg.弟l;
import sg.衣х;
import sg.西ж;

public class NetherWartFarmerModule extends Module implements McContextHolder {
   static 西ж context;
   double targetOffsetX;
   double targetOffsetY;
   double targetOffsetZ;
   float yawOffset;
   衣х aimRotation;
   boolean isAiming;
   static цМ matureWartPos;
   static цМ emptySoulSandPos;
   static boolean hasNetherWart = false;
   FloatSliderSetting scanRange;
   boolean isSwitchingItems;
   double harvestDistanceSq;
   double placeDistanceSq;
   float placeHitY;
   boolean wasReset = false;
   float speedMultiplier = 1.0F;
   static String SCAN_RANGE_NAME_RU = "Дистанция сканирования";
   static float SCAN_X_DEFAULT = 35.0F;
   static float SCAN_Z_DEFAULT = 15.0F;
   static float SCAN_DIST_DEFAULT = 100.0F;
   static String SCAN_RANGE_NAME = "Distance scan";

   private void aimAtBlock(цМ var1) {
      Ды var2 = context.player.getEyePosition(1.0F);
      Ды var3 = new Ды((double)var1.getX() + targetOffsetX, (double)var1.getY() + targetOffsetY, (double)var1.getZ() + targetOffsetZ);
      double var4 = var3.x - var2.x;
      double var6 = var3.y - var2.y;
      double var8 = var3.z - var2.z;
      double var10 = Math.sqrt(var4 * var4 + var8 * var8);
      float var12 = (float)Math.toDegrees(Math.atan2(var8, var4)) - yawOffset;
      float var13 = (float)(-Math.toDegrees(Math.atan2(var6, var10)));
      float var14 = УХ.wrapDegrees(MathUtil.subtract(var12, context.player.rotationYaw));
      float var15 = MathUtil.subtract(var13, context.player.rotationPitch);
      float var16 = MouseSensitivityUtil.getSensitivityStep();
      var12 = (float)((double)var12 - (double)(var12 - context.player.rotationYaw) % (double)var16);
      var13 = (float)((double)var13 - (double)(var13 - context.player.rotationPitch) % (double)var16);
      aimRotation.x = var12;
      aimRotation.y = var13;
      this.isAiming = true;
   }

   public static void reset() {
      aimRotation = new 衣х(0.0F, 0.0F);
      matureWartPos = null;
      emptySoulSandPos = null;
      hasNetherWart = false;
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof RenderEventData) {
         цМ var2 = context.player.getPosition();
         boolean var3 = false;

         for (int var4 = var2.getX() - this.scanRange.get().intValue(); var4 <= var2.getX() + this.scanRange.get().intValue(); var4++) {
            for (int var5 = var2.getY() - 1; var5 <= var2.getY() + 1; var5++) {
               for (int var6 = var2.getZ() - this.scanRange.get().intValue(); var6 <= var2.getZ() + this.scanRange.get().intValue(); var6++) {
                  цМ var7 = new цМ(var4, var5, var6);
                  йщ var8 = context.world.getBlockState(var7);
                  if (var8.getBlock() == Рщ.NETHER_WART) {
                     int var9 = (Integer)var8.get(Дц.AGE);
                     var3 = true;
                     if (var9 == 3 && matureWartPos == null) {
                        matureWartPos = var7;
                     }
                  }

                  if (var8.getBlock() == Рщ.SOUL_SAND && emptySoulSandPos == null && !context.world.getBlockState(var7.up()).getBlock().equals(Рщ.NETHER_WART)) {
                     emptySoulSandPos = var7;
                  }
               }
            }
         }

         hasNetherWart = var3;
         if (matureWartPos != null) {
            int var14 = new Color(255, 0, 0, 255).getRGB();
            RenderUtil.drawBlockOutline(matureWartPos, var14);
         } else if (emptySoulSandPos != null) {
            int var15 = new Color(255, 255, 255, 255).getRGB();
            RenderUtil.drawBlockOutline(emptySoulSandPos, var15);
         }
      }

      if (var1 instanceof PlayerMovePacket) {
         PlayerMovePacket var10 = (PlayerMovePacket)var1;
         if (this.isSwitchingItems) {
            var10.setYaw(0.0F);
            var10.setPitch(0.0F);
            return;
         }

         if (matureWartPos != null) {
            var10.setYaw(1.0F);
         }

         if (emptySoulSandPos != null && context.player.getHeldItemOffhand().getItem() == оТ.NETHER_WART) {
            var10.setYaw(1.0F);
         }
      }

      if (var1 instanceof жм) {
         this.isAiming = false;
         if (matureWartPos != null) {
            if (!context.world.getBlockState(matureWartPos).getBlock().equals(Рщ.NETHER_WART)) {
               matureWartPos = null;
               return;
            }

            this.aimAtBlock(matureWartPos);
            if (context.player.getDistanceSq(Ды.copyCentered(matureWartPos)) < harvestDistanceSq) {
               context.playerController.clickBlock(matureWartPos, 弟l.UP);
            }
         } else if (emptySoulSandPos != null) {
            if (!context.world.getBlockState(emptySoulSandPos).getBlock().equals(Рщ.SOUL_SAND)) {
               emptySoulSandPos = null;
               return;
            }

            if (context.world.getBlockState(emptySoulSandPos.up()).getBlock().equals(Рщ.NETHER_WART)) {
               emptySoulSandPos = null;
               return;
            }

            if (context.player.getHeldItemOffhand().getItem() != оТ.NETHER_WART) {
               this.isSwitchingItems = true;
               if (!MovementUtil.isMoving()) {
                  for (int var13 = 0; var13 < 36; var13++) {
                     if (context.player.inventory.getStackInSlot(var13).getItem() == оТ.NETHER_WART) {
                        context.playerController.windowClick(0, 45, var13, ММ.SWAP, context.player);
                        break;
                     }
                  }
               }

               return;
            }

            this.isSwitchingItems = false;
            this.aimAtBlock(emptySoulSandPos);
            if (context.player.getDistanceSq(Ды.copyCentered(emptySoulSandPos)) < placeDistanceSq) {
               8衣 var11 = new 8衣(
                  new Ды((double)emptySoulSandPos.getX(), (double)((float)emptySoulSandPos.getY() + placeHitY), (double)emptySoulSandPos.getZ()),
                  弟l.UP,
                  emptySoulSandPos,
                  false
               );
               if (context.playerController.processRightClickBlock(context.player, context.world, ф.OFF_HAND, var11) == _8.SUCCESS) {
               }
            }
         }

         if (!this.isAiming) {
            aimRotation = new 衣х(context.player.rotationYaw, context.player.rotationPitch);
         }
      }

      if (var1 instanceof SmoothValueAnimation) {
         SmoothValueAnimation var12 = (SmoothValueAnimation)var1;
         var12.setCurrentValue(aimRotation.x);
         var12.setStartValue(aimRotation.y);
         context.player.rotationYawHead = aimRotation.x;
         context.player.renderYawOffset = aimRotation.x;
         context.player.rotationPitchHead = aimRotation.y;
      }
   }

   public NetherWartFarmerModule() {
      this.isAiming = false;
      this.isSwitchingItems = false;
      this.scanRange = new FloatSliderSetting(SCAN_RANGE_NAME_RU, SCAN_X_DEFAULT, SCAN_Z_DEFAULT, SCAN_DIST_DEFAULT, 1.0F, SCAN_RANGE_NAME);
      this.addSettings(new AbstractModuleSetting[]{this.scanRange});
   }

   @Override
   public void onEnable() {
      super.onEnable();
      emptySoulSandPos = null;
      matureWartPos = null;
      this.wasReset = false;
      this.isSwitchingItems = false;
      this.speedMultiplier = 1.0F;
   }

   @Override
   public void onDisable() {
      super.onDisable();
   }
}
