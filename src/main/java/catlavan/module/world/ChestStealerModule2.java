package catlavan.module.world;

import catlavan.config.AbstractModuleSetting;
import catlavan.config.BindSetting;
import catlavan.config.BooleanSetting;
import catlavan.config.FloatSliderSetting;
import catlavan.config.ModeSetting;
import catlavan.event.Event;
import catlavan.event.RenderEventData;
import catlavan.module.Module;
import catlavan.render.RenderUtil;
import catlavan.util.ChatMessageUtil;
import catlavan.util.KeyInputUtil;
import catlavan.util.MathUtil;
import catlavan.util.McContextHolder;
import catlavan.util.MovementUtil;
import catlavan.util.SmoothValueAnimation;
import catlavan.util.Timer;
import java.awt.Color;
import java.util.ArrayList;
import sg.8衣;
import sg._8;
import sg.Ды;
import sg.ММ;
import sg.Рщ;
import sg.УХ;
import sg.ЦФ;
import sg.жм;
import sg.ж诶;
import sg.йщ;
import sg.мЕ;
import sg.оТ;
import sg.ф;
import sg.цМ;
import sg.яН;
import sg.弟l;
import sg.西ж;

public class ChestStealerModule2 extends Module implements McContextHolder {
   цМ targetChestPos;
   static 西ж mc;
   static ModeSetting field_Lsg;
   static BooleanSetting rememberEmptyChestsToggle;
   static String useHoldButtonLabelRu = "Использовать (удерживать)";
   static String useHoldButtonLabelEn = "Use (hold)";
   BindSetting field_Lsg2 = new BindSetting(useHoldButtonLabelRu, 0, useHoldButtonLabelEn, null)
      .withSupplier(() -> field_Lsg.getIndex() == 1 && rememberEmptyChestsToggle.getValue());
   Timer useTimer = new Timer();
   boolean shouldSteal = true;
   static FloatSliderSetting stealDelay;
   static BooleanSetting useHoldToggle;
   ArrayList emptiedChests;
   float inventoryFullThreshold;
   Timer fullInventoryTimer;
   long FULL_INVENTORY_DELAY;
   String selectModeNameRu;
   String selectModeNameEn;
   String normalModeLabel;
   String stealDelayLabelRu;
   String stealDelayMin;
   String stealDelayLabel;
   float stealDelayDefault;
   float stealDelayMax;
   float stealDelayStep;
   String timeStealLabel;
   String rememberEmptyChestsLabelRu;
   String rememberEmptyChestsLabelEn;
   String useHoldLabelRu;
   String useHoldLabelEn;
   Timer openChestTimer;
   Timer chestScanTimer;
   float chestCenterOffset;
   double RAD_TO_DEG;
   double YAW_OFFSET;
   double PITCH_RAD_TO_DEG;
   long OPEN_CHEST_DELAY;

   public void setRotation(SmoothValueAnimation var1) {
      if (targetChestPos != null && !MovementUtil.isMoving()) {
         float var2 = this.getAnglesTo(targetChestPos)[0];
         float var3 = this.getAnglesTo(targetChestPos)[1];
         var1.setCurrentValue(var2);
         var1.setStartValue(var3);
         mc.player.rotationYawHead = var2;
      }
   }

   public boolean method6508(мЕ var1) {
      if (var1.getItem() == оТ.BLUE_STAINED_GLASS_PANE) {
         return true;
      } else if (var1.getItem() == оТ.LIGHT_BLUE_STAINED_GLASS_PANE) {
         return true;
      } else if (var1.getItem() == оТ.GLASS_PANE) {
         return true;
      } else if (var1.getItem() == оТ.WHITE_STAINED_GLASS_PANE) {
         return true;
      } else if (var1.getItem() == оТ.ORANGE_STAINED_GLASS_PANE) {
         return true;
      } else if (var1.getItem() == оТ.MAGENTA_STAINED_GLASS_PANE) {
         return true;
      } else if (var1.getItem() == оТ.YELLOW_STAINED_GLASS_PANE) {
         return true;
      } else if (var1.getItem() == оТ.LIME_STAINED_GLASS_PANE) {
         return true;
      } else if (var1.getItem() == оТ.PINK_STAINED_GLASS_PANE) {
         return true;
      } else if (var1.getItem() == оТ.GRAY_STAINED_GLASS_PANE) {
         return true;
      } else if (var1.getItem() == оТ.CYAN_STAINED_GLASS_PANE) {
         return true;
      } else if (var1.getItem() == оТ.PURPLE_STAINED_GLASS_PANE) {
         return true;
      } else if (var1.getItem() == оТ.GREEN_STAINED_GLASS_PANE) {
         return true;
      } else if (var1.getItem() == оТ.RED_STAINED_GLASS_PANE) {
         return true;
      } else if (var1.getItem() == оТ.BROWN_STAINED_GLASS_PANE) {
         return true;
      } else if (var1.getItem() == оТ.BLACK_STAINED_GLASS_PANE) {
         return true;
      } else {
         return var1.getItem() == оТ.BLACK_STAINED_GLASS_PANE ? true : var1.getItem() == оТ.LIGHT_GRAY_STAINED_GLASS_PANE;
      }
   }

   public ChestStealerModule2() {
      this.addSettings(new AbstractModuleSetting[]{field_Lsg, stealDelay, useHoldToggle, rememberEmptyChestsToggle, this.field_Lsg2});
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof жм) {
         if (!useHoldToggle.getValue() && !emptiedChests.isEmpty()) {
            emptiedChests.clear();
         }

         int var2 = stealDelay.get().intValue();
         if (field_Lsg.getIndex() == 1) {
            float var3 = MathUtil.method1659(0.0F, 1.0F);
            var2 = 150;
            if (var3 > inventoryFullThreshold) {
               var2 = 200;
            }
         }

         boolean var7 = true;

         for (int var4 = 0; var4 < 36; var4++) {
            if (mc.player.inventory.getStackInSlot(var4).getItem() == оТ.AIR) {
               var7 = false;
               break;
            }
         }

         boolean var8 = true;
         if (rememberEmptyChestsToggle.getValue() && rememberEmptyChestsToggle.getVisibility()) {
            if (KeyInputUtil.isKeyDown(this.field_Lsg2.getKeyCode(), false)) {
               var8 = true;
               if (var7 && fullInventoryTimer.hasElapsed(FULL_INVENTORY_DELAY)) {
                  ChatMessageUtil.sendPrefixedMessage(ж诶.RED + "");
                  fullInventoryTimer.reset();
               }
            } else {
               var8 = false;
            }
         }

         if (var7) {
            var8 = false;
         }

         this.shouldSteal = var8;
         if (this.shouldSteal) {
            this.stealChestContents((float)var2);
         }
      }

      if (var1 instanceof RenderEventData) {
         RenderEventData var5 = (RenderEventData)var1;
         if (var5.is3D() && field_Lsg.getIndex() == 1) {
            this.init();
         }
      }

      if (var1 instanceof SmoothValueAnimation) {
         SmoothValueAnimation var6 = (SmoothValueAnimation)var1;
         if (field_Lsg.getIndex() == 1 && this.shouldSteal) {
            this.setRotation(var6);
         }
      }

      if (var1 instanceof жм && field_Lsg.getIndex() == 1 && this.shouldSteal) {
         this.scanNearbyChests();
      }
   }

   public void init() {
      targetChestPos = null;
      цМ var1 = mc.player.getPosition();
      byte var2 = 3;
      byte var3 = 3;

      for (int var4 = var1.getX() - var2; var4 <= var1.getX() + var2; var4++) {
         for (int var5 = var1.getY() - var3; var5 <= var1.getY() + var3; var5++) {
            for (int var6 = var1.getZ() - var2; var6 <= var1.getZ() + var2; var6++) {
               цМ var7 = new цМ(var4, var5, var6);
               йщ var8 = mc.world.getBlockState(var7);
               int var9 = new Color(115, 23, 202, 255).getRGB();
               if (!emptiedChests.contains(var7)) {
                  boolean var10 = false;
                  if (var8.getBlock() == Рщ.CHEST) {
                     var10 = true;
                  }

                  if (var8.getBlock() == Рщ.ENDER_CHEST && field_Lsg.getIndex() == 1) {
                     var10 = true;
                  }

                  if (var10) {
                     RenderUtil.drawBlockOutline(var7, var9);
                     targetChestPos = var7;
                  }
               }
            }
         }
      }

      if (targetChestPos != null) {
         int var11 = new Color(255, 0, 0, 255).getRGB();
         RenderUtil.drawBlockOutline(targetChestPos, var11);
      }

      if (useHoldToggle.getValue()) {
         emptiedChests.removeIf(var0 -> !mc.world.getBlockState(var0).getBlock().equals(Рщ.CHEST));
      }
   }

   public static void onDisable() {
      field_Lsg = new ModeSetting(selectModeNameRu, selectModeNameEn, normalModeLabel, stealDelayLabelRu, stealDelayMin);
      stealDelay = new FloatSliderSetting(stealDelayLabel, stealDelayDefault, 0.0F, stealDelayMax, stealDelayStep, timeStealLabel)
         .withSupplier(() -> field_Lsg.getIndex() == 0);
      useHoldToggle = new BooleanSetting(rememberEmptyChestsLabelRu, true, rememberEmptyChestsLabelEn).setSupplier(() -> field_Lsg.getIndex() == 1);
      rememberEmptyChestsToggle = new BooleanSetting(useHoldLabelRu, true, useHoldLabelEn).setSupplier(() -> field_Lsg.getIndex() == 1);
      targetChestPos = null;
      emptiedChests = new ArrayList();
      openChestTimer = new Timer();
      fullInventoryTimer = new Timer();
      chestScanTimer = new Timer();
   }

   public float[] getAnglesTo(цМ var1) {
      double var2 = (double)((float)var1.getX() + chestCenterOffset) - mc.player.getPosX();
      double var4 = (double)(var1.getY() - 1) - mc.player.getPosY();
      double var6 = (double)var1.getZ() - mc.player.getPosZ();
      double var8 = (double)УХ.sqrt(var2 * var2 + var6 * var6);
      float var10 = (float)(УХ.atan2(var6, var2) * RAD_TO_DEG - YAW_OFFSET);
      float var11 = (float)(-УХ.atan2(var4, var8) * PITCH_RAD_TO_DEG);
      return new float[]{var10, var11};
   }

   public void stealChestContents(float var1) {
      if (mc.player.openContainer instanceof ЦФ) {
         ЦФ var2 = (ЦФ)mc.player.openContainer;
         boolean var3 = true;

         for (int var4 = 0; var4 < var2.inventorySlots.size(); var4++) {
            if (var2.getLowerChestInventory().getStackInSlot(var4).getItem() != оТ.AIR) {
               boolean var5 = true;
               if (field_Lsg.getIndex() == 1 && this.method6508(var2.getLowerChestInventory().getStackInSlot(var4))) {
                  var5 = false;
               }

               if (var5) {
                  if (this.useTimer.hasElapsed((long)var1)) {
                     mc.playerController.windowClick(var2.windowId, var4, 0, ММ.QUICK_MOVE, mc.player);
                     this.useTimer.reset();
                  }

                  var3 = false;
               }
            }
         }

         if (var3) {
            mc.player.closeScreen();
            if (targetChestPos != null) {
               emptiedChests.add(targetChestPos);
            }
         }
      }
   }

   public void onDisable2() {
      emptiedChests.clear();
      super.onDisable();
   }

   public void scanNearbyChests() {
      if (targetChestPos != null && !MovementUtil.isMoving() && !emptiedChests.contains(targetChestPos)) {
         double var1 = (double)targetChestPos.getX();
         double var3 = (double)targetChestPos.getY();
         double var5 = (double)targetChestPos.getZ();
         弟l var7 = 弟l.DOWN;
         if (mc.player.getPosY() > var3) {
            var7 = 弟l.UP;
         }

         8衣 var8 = new 8衣(new Ды(var1, var3, var5), var7, targetChestPos, false);
         if (!(mc.currentScreen instanceof яН) && openChestTimer.hasElapsed(OPEN_CHEST_DELAY)) {
            if (mc.playerController.processRightClickBlock(mc.player, mc.world, ф.MAIN_HAND, var8) == _8.SUCCESS) {
               mc.player.swingArm(ф.MAIN_HAND);
            }

            openChestTimer.reset();
         }
      }
   }

   static {
      сх = "\u0001У вас полный инвентарь!";
   }
}
