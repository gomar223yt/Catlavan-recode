package catlavan.util;

import catlavan.module.combat.KillAuraModule;
import catlavan.module.player.EatModule;
import catlavan.network.PacketEntry;
import sg.0Щ;
import sg.8衣;
import sg._8;
import sg.Вя;
import sg.Ды;
import sg.М3;
import sg.ММ;
import sg.Чх;
import sg.Шж;
import sg.мЕ;
import sg.мъ;
import sg.о4;
import sg.оТ;
import sg.ф;
import sg.ф9;
import sg.цМ;
import sg.чЛ;
import sg.ъй;
import sg.弟l;
import sg.西ж;

public class InventoryUtil implements McContextHolder {
   static 西ж mc;
   float hitOffsetX;
   float hitOffsetY;
   float hitOffsetZ;
   static Timer timer;
   static long swapDelay = 50L;
   static int savedHotbarSlot = -1;
   static boolean pendingSwapBack = false;
   int swapBackSourceSlot;
   ф9 savedItem;
   о4 savedAction;
   цМ savedBlockPos;
   int targetInventorySlot;

   public static void performAction(о4 var0, ф var1, цМ var2) {
      if (var0 == о4.USE_ITEM) {
         mc.player.connection.sendPacket(new ъй(var1));
      }

      if (var0 == о4.ATTACK) {
         mc.playerController.attackEntity(mc.player, KillAuraModule.target);
      }

      if (var0 == о4.PLACE_BLOCK) {
         8衣 var3 = new 8衣(
            new Ды((double)((float)var2.getX() + hitOffsetX), (double)((float)var2.getY() + hitOffsetY), (double)((float)var2.getZ() + hitOffsetZ)),
            弟l.UP,
            var2,
            false
         );
         if (mc.playerController.processRightClickBlock(mc.player, mc.world, ф.MAIN_HAND, var3) == _8.SUCCESS) {
            mc.player.swingArm(ф.MAIN_HAND);
         }
      }
   }

   public static void method8344(PacketEntry var0) {
      if (EatModule.modeOption.getIndex() == 1 && mc.player.ticksExisted > 100) {
         Вя var2 = var0.getPacket();
         if (var2 instanceof Шж) {
            Шж var1 = (Шж)var2;
            if (mc.player.inventory.getStackInSlot(mc.player.inventory.currentItem).getUseAction() == 0Щ.NONE
               && var1.getHeldItemHotbarIndex() != mc.player.inventory.currentItem) {
               mc.player.connection.sendPacket(new чЛ(mc.player.inventory.currentItem));
               mc.player.inventory.currentItem = mc.player.inventory.currentItem;
               var0.setCancelled(true);
            }
         }
      }
   }

   public static void onPreMotion() {
      if (timer.hasElapsed(swapDelay)) {
         if (savedHotbarSlot != -1 || pendingSwapBack) {
            if (pendingSwapBack && swapBackSourceSlot != -1) {
               if (mc.player.inventory.getStackInSlot(mc.player.inventory.currentItem).getItem() == savedItem) {
                  performAction(savedAction, ф.MAIN_HAND, savedBlockPos);
                  mc.playerController.windowClick(0, swapBackSourceSlot, mc.player.inventory.currentItem, ММ.SWAP, mc.player);
                  pendingSwapBack = false;
                  swapBackSourceSlot = -1;
               }
            } else {
               if (mc.player.inventory.getStackInSlot(mc.player.inventory.currentItem).getItem() == savedItem) {
                  performAction(savedAction, ф.MAIN_HAND, savedBlockPos);
                  mc.player.swingArm(ф.MAIN_HAND);
               }

               mc.player.inventory.currentItem = savedHotbarSlot;
               savedHotbarSlot = -1;
            }
         }
      }
   }

   public static void equipItem(ф9 var0) {
      boolean var1 = false;

      for (int var2 = 0; var2 < 9; var2++) {
         if (mc.player.inventory.getStackInSlot(var2).getItem() == var0) {
            var1 = true;
            mc.playerController.windowClick(0, 6, var2, ММ.SWAP, mc.player);
            break;
         }
      }

      if (!var1) {
         for (int var3 = 0; var3 < 36; var3++) {
            if (mc.player.inventory.getStackInSlot(var3).getItem() == var0) {
               mc.playerController.windowClick(0, var3, mc.player.inventory.currentItem % 8 + 1, ММ.SWAP, mc.player);
               mc.playerController.windowClick(0, 6, mc.player.inventory.currentItem % 8 + 1, ММ.SWAP, mc.player);
               mc.playerController.windowClick(0, var3, mc.player.inventory.currentItem % 8 + 1, ММ.SWAP, mc.player);
               break;
            }
         }
      }
   }

   public static int method228(ф9 var0) {
      for (мЕ var2 : mc.player.getArmorInventoryList()) {
         if (var2.getItem() == var0) {
            return -2;
         }
      }

      int var4 = -1;

      for (int var5 = 0; var5 < 36; var5++) {
         мЕ var3 = mc.player.inventory.getStackInSlot(var5);
         if (var3.getItem() == var0) {
            var4 = var5;
            break;
         }
      }

      if (var4 < 9 && var4 != -1) {
         var4 += 36;
      }

      return var4;
   }

   public static int findEmptyHotbarSlot() {
      for (int var0 = 0; var0 < 9; var0++) {
         if (mc.player.inventory.getStackInSlot(var0).getItem() == оТ.AIR) {
            return var0;
         }
      }

      return -1;
   }

   public static void performActionFromSlot(int var0, о4 var1, цМ var2) {
      if (findEmptyHotbarSlot() != -1) {
         mc.playerController.pickItem(var0);
         performAction(var1, ф.MAIN_HAND, var2);
      } else if (findEmptyHotbarSlot() == -1) {
         mc.playerController.pickItem(var0);
         performAction(var1, ф.MAIN_HAND, var2);
         mc.playerController.pickItem(var0);
      }
   }

   public static void init() {
      targetInventorySlot = -1;
      savedHotbarSlot = -1;
      timer = new Timer();
   }

   public static void useItem(ф9 var0, boolean var1, о4 var2, М3 var3, цМ var4) {
      if (!mc.player.getCooldownTracker().hasCooldown(var0)) {
         if (findItemSlot(var0) != -1) {
            int var5 = method228(var0);
            if (EatModule.modeOption.getIndex() == 2 && targetInventorySlot == -1) {
               boolean var6 = false;

               for (int var7 = 0; var7 < 9; var7++) {
                  if (mc.player.inventory.getStackInSlot(var7).getItem() == var0) {
                     savedHotbarSlot = mc.player.inventory.currentItem;
                     savedItem = mc.player.inventory.getStackInSlot(var7).getItem();
                     mc.player.inventory.currentItem = var7;
                     savedAction = var2;
                     savedBlockPos = var4;
                     var6 = true;
                     timer.reset();
                     break;
                  }
               }

               if (!var6) {
                  for (int var11 = 0; var11 < 36; var11++) {
                     if (mc.player.inventory.getStackInSlot(var11).getItem() == var0) {
                        mc.playerController.windowClick(0, var11, mc.player.inventory.currentItem, ММ.SWAP, mc.player);
                        pendingSwapBack = true;
                        swapBackSourceSlot = var11;
                        timer.reset();
                        break;
                     }
                  }
               }
            }

            if (EatModule.modeOption.getIndex() == 1) {
               for (int var8 = 0; var8 < 36; var8++) {
                  if (mc.player.inventory.getStackInSlot(var8).getItem() == var0) {
                     if (var8 >= 9) {
                        performActionFromSlot(var8, var2, var4);
                     } else if (var8 <= 8) {
                        if (var8 != mc.player.inventory.currentItem) {
                           mc.player.connection.sendPacket(new чЛ(var8));
                        }

                        performAction(var2, ф.MAIN_HAND, var4);
                        if (var8 != mc.player.inventory.currentItem) {
                           mc.player.connection.sendPacket(new чЛ(mc.player.inventory.currentItem));
                        }
                     }
                     break;
                  }
               }
            } else if (EatModule.modeOption.getIndex() == 0) {
               if (mc.player.isHandActive() && EatModule.customizeUnderRwOption.getValue()
                  || EatModule.withInvIfNotRunOption.getValue() && mc.player.isHandActive()) {
                  if (var5 != -1 && (!MovementUtil.isMoving() || !EatModule.bypassResetEatOption.getValue() || !EatModule.bypassResetEatOption.getVisibility())
                     )
                   {
                     mc.playerController.windowClick(0, var5, 40, ММ.SWAP, mc.player);
                     if (var1) {
                        mc.player.connection.sendPacket(new мъ(mc.player.rotationYaw, mc.player.rotationPitch, mc.player.isOnGround()));
                     }

                     performAction(var2, ф.OFF_HAND, var4);
                     mc.playerController.windowClick(0, var5, 40, ММ.SWAP, mc.player);
                  }
               } else if (isItemInHotbar(var0) && EatModule.customizeUnderRwOption.getValue() || EatModule.withHotbarOption.getValue() && isItemInHotbar(var0)) {
                  for (int var10 = 0; var10 < 9; var10++) {
                     if (mc.player.inventory.getStackInSlot(var10).getItem() == var0) {
                        if (var10 != mc.player.inventory.currentItem) {
                           mc.player.connection.sendPacket(new чЛ(var10));
                        }

                        if (var1) {
                           mc.player.connection.sendPacket(new мъ(mc.player.rotationYaw, mc.player.rotationPitch, mc.player.isOnGround()));
                        }

                        performAction(var2, ф.MAIN_HAND, var4);
                        if (var10 != mc.player.inventory.currentItem) {
                           mc.player.connection.sendPacket(new чЛ(mc.player.inventory.currentItem));
                        }
                        break;
                     }
                  }
               } else if (!isItemInHotbar(var0) && EatModule.customizeUnderRwOption.getValue()
                  || EatModule.withInventoryOption.getValue() && !isItemInHotbar(var0)) {
                  for (int var9 = 0; var9 < 36; var9++) {
                     if (mc.player.inventory.getStackInSlot(var9).getItem() == var0
                        && (!MovementUtil.isMoving() || !EatModule.bypassResetEatOption.getValue() || !EatModule.bypassResetEatOption.getVisibility())) {
                        mc.playerController.windowClick(0, var9, mc.player.inventory.currentItem % 8 + 1, ММ.SWAP, mc.player);
                        mc.player.connection.sendPacket(new чЛ(mc.player.inventory.currentItem % 8 + 1));
                        if (var1) {
                           mc.player.connection.sendPacket(new мъ(mc.player.rotationYaw, mc.player.rotationPitch, mc.player.isOnGround()));
                        }

                        performAction(var2, ф.MAIN_HAND, var4);
                        mc.player.connection.sendPacket(new чЛ(mc.player.inventory.currentItem));
                        mc.playerController.windowClick(0, var9, mc.player.inventory.currentItem % 8 + 1, ММ.SWAP, mc.player);
                        break;
                     }
                  }
               }
            }
         }
      }
   }

   public static int findSwordSlot(boolean var0) {
      int var1 = var0 ? 0 : 9;
      int var2 = var0 ? 9 : 36;

      for (int var3 = var1; var3 < var2; var3++) {
         мЕ var4 = mc.player.inventory.getStackInSlot(var3);
         if (var4.getItem() instanceof Чх) {
            return var3;
         }
      }

      return -1;
   }

   public static int findItemSlotFull(ф9 var0) {
      if (mc != null && mc.player != null) {
         for (int var1 = 0; var1 < 36; var1++) {
            мЕ var2 = mc.player.inventory.getStackInSlot(var1);
            if (!var2.isEmpty() && var2.getItem() == var0) {
               return var1;
            }
         }

         return -1;
      } else {
         return -1;
      }
   }

   public static boolean isItemInHotbar(ф9 var0) {
      for (int var1 = 0; var1 < 9; var1++) {
         mc.player.inventory.getStackInSlot(var1);
         if (mc.player.inventory.getStackInSlot(var1).getItem() == var0) {
            return true;
         }
      }

      return false;
   }

   public static int findItemSlot(ф9 var0) {
      for (int var1 = 0; var1 < 45; var1++) {
         if (西ж.getInstance().player.inventory.getStackInSlot(var1).getItem() == var0) {
            return var1;
         }
      }

      return -1;
   }
}
