package catlavan.module.player;

import catlavan.event.Event;
import catlavan.module.Module;
import catlavan.util.BlockInfoEntry;
import catlavan.util.McContextHolder;
import sg.Ас;
import sg.ЗЖ;
import sg.Лм;
import sg.ММ;
import sg.йщ;
import sg.西ж;

public class AutoToolModule extends Module implements McContextHolder {
   boolean isSwitching;
   static 西ж mc;
   boolean needsSwapBack;
   int bestToolSlot = -1;
   int previousSlot = -1;

   @Override
   public void onDisable() {
      super.onDisable();
      if (this.isSwitching && mc.player != null) {
         if (this.needsSwapBack && this.bestToolSlot >= 9 && this.previousSlot != -1) {
            this.method7988(this.bestToolSlot, this.previousSlot);
         }

         if (this.previousSlot != -1) {
            mc.player.inventory.currentItem = this.previousSlot;
         }
      }

      this.isSwitching = false;
      this.bestToolSlot = -1;
      this.previousSlot = -1;
      this.needsSwapBack = false;
   }

   public AutoToolModule() {
      this.isSwitching = false;
      this.needsSwapBack = false;
   }

   private int findBestToolSlot(Лм var1) {
      int var2 = -1;
      float var3 = 1.0F;

      for (int var4 = 0; var4 < 9; var4++) {
         float var5 = mc.player.inventory.getStackInSlot(var4).getDestroySpeed(var1.getDefaultState());
         if (var5 > var3) {
            var3 = var5;
            var2 = var4;
         }
      }

      return var2;
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof BlockInfoEntry) {
         BlockInfoEntry var2 = (BlockInfoEntry)var1;
         if (mc.player == null || mc.player.isCreative()) {
            return;
         }

         if (var2.method1313() == ЗЖ.START_DESTROY_BLOCK) {
            йщ var3 = var2.getCategory();
            if (var3.isAir()) {
               return;
            }

            this.bestToolSlot = this.findBestToolSlot(var3.getBlock());
            if (this.bestToolSlot != -1) {
               this.isSwitching = true;
               if (this.previousSlot == -1) {
                  this.previousSlot = mc.player.inventory.currentItem;
               }

               if (this.bestToolSlot >= 9) {
                  this.method7988(this.bestToolSlot, this.previousSlot);
                  this.needsSwapBack = true;
                  mc.player.inventory.currentItem = this.previousSlot;
               } else {
                  mc.player.inventory.currentItem = this.bestToolSlot;
                  this.needsSwapBack = false;
               }
            }
         } else if (var2.method1313() == ЗЖ.STOP_DESTROY_BLOCK && this.isSwitching) {
            if (this.needsSwapBack && this.bestToolSlot >= 9) {
               this.method7988(this.bestToolSlot, this.previousSlot);
            }

            if (this.previousSlot != -1) {
               mc.player.inventory.currentItem = this.previousSlot;
            }

            this.bestToolSlot = -1;
            this.isSwitching = false;
            this.previousSlot = -1;
            this.needsSwapBack = false;
         }
      }
   }

   private void method7988(int var1, int var2) {
      mc.playerController.windowClick(mc.player.openContainer.windowId, var1, var2, ММ.SWAP, mc.player);
      mc.player.connection.sendPacket(new Ас(0));
   }
}
