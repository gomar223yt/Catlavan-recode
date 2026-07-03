package sg;

import java.util.List;

public class Ич extends КУ implements аЭ$西 {
   List inventorySlots;
   юр merchantInventory;
   boolean field_223433_g;
   мЮ merchant;
   int merchantLevel;
   boolean field_217055_f;

   private void func_217053_c(int var1, мЕ var2) {
      if (!var2.isEmpty()) {
         for (int var3 = 3; var3 < 39; var3++) {
            мЕ var4 = ((иЛ)this.inventorySlots.get(var3)).getStack();
            if (!var4.isEmpty() && this.areItemStacksEqual(var2, var4)) {
               мЕ var5 = this.merchantInventory.getStackInSlot(var1);
               int var6 = var5.isEmpty() ? 0 : var5.getCount();
               int var7 = Math.min(var2.getMaxStackSize() - var6, var4.getCount());
               мЕ var8 = var4.copy();
               int var9 = var6 + var7;
               var4.shrink(var7);
               var8.setCount(var9);
               this.merchantInventory.setInventorySlotContents(var1, var8);
               if (var9 >= var2.getMaxStackSize()) {
                  break;
               }
            }
         }
      }
   }

   public boolean func_223432_h() {
      return this.field_223433_g;
   }

   public int getXp() {
      return this.merchant.getXp();
   }

   @Override
   public void onCraftMatrixChanged(ЬЕ var1) {
      this.merchantInventory.resetRecipeAndSlots();
      super.onCraftMatrixChanged(var1);
   }

   public void setXp(int var1) {
      this.merchant.setXP(var1);
   }

   @Override
   public boolean canInteractWith(М3 var1) {
      return this.merchant.getCustomer() == var1;
   }

   private boolean areItemStacksEqual(мЕ var1, мЕ var2) {
      return var1.getItem() == var2.getItem() && мЕ.areItemStackTagsEqual(var1, var2);
   }

   public void func_223431_b(boolean var1) {
      this.field_223433_g = var1;
   }

   public Ич(int var1, ЭЯ var2) {
      this(var1, var2, new кЭ(var2.player));
   }

   public int getPendingExp() {
      return this.merchantInventory.getClientSideExp();
   }

   public int getMerchantLevel() {
      return this.merchantLevel;
   }

   @Override
   public boolean canMergeSlot(мЕ var1, иЛ var2) {
      return false;
   }

   public void setCurrentRecipeIndex(int var1) {
      this.merchantInventory.setCurrentRecipeIndex(var1);
   }

   public void func_217045_a(boolean var1) {
      this.field_217055_f = var1;
   }

   @Override
   public мЕ transferStackInSlot(М3 var1, int var2) {
      мЕ var3 = мЕ.EMPTY;
      иЛ var4 = (иЛ)this.inventorySlots.get(var2);
      if (var4 != null && var4.getHasStack()) {
         мЕ var5 = var4.getStack();
         var3 = var5.copy();
         if (var2 == 2) {
            if (!this.mergeItemStack(var5, 3, 39, true)) {
               return мЕ.EMPTY;
            }

            var4.onSlotChange(var5, var3);
            this.playMerchantYesSound();
         } else if (var2 != 0 && var2 != 1) {
            if (var2 >= 3 && var2 < 30) {
               if (!this.mergeItemStack(var5, 30, 39, false)) {
                  return мЕ.EMPTY;
               }
            } else if (var2 >= 30 && var2 < 39 && !this.mergeItemStack(var5, 3, 30, false)) {
               return мЕ.EMPTY;
            }
         } else if (!this.mergeItemStack(var5, 3, 39, false)) {
            return мЕ.EMPTY;
         }

         if (var5.isEmpty()) {
            var4.putStack(мЕ.EMPTY);
         } else {
            var4.onSlotChanged();
         }

         if (var5.getCount() == var3.getCount()) {
            return мЕ.EMPTY;
         }

         var4.onTake(var1, var5);
      }

      return var3;
   }

   public жа getOffers() {
      return this.merchant.getOffers();
   }

   public void setMerchantLevel(int var1) {
      this.merchantLevel = var1;
   }

   private void playMerchantYesSound() {
      if (!this.merchant.getWorld().isRemote) {
         ЪЮ var1 = (ЪЮ)this.merchant;
         this.merchant.getWorld().playSound(var1.getPosX(), var1.getPosY(), var1.getPosZ(), this.merchant.getYesSound(), А衣.NEUTRAL, 1.0F, 1.0F, false);
      }
   }

   public boolean func_217042_i() {
      return this.field_217055_f;
   }

   @Override
   public void onContainerClosed(М3 var1) {
      super.onContainerClosed(var1);
      this.merchant.setCustomer((М3)null);
      if (!this.merchant.getWorld().isRemote) {
         if (!var1.isAlive() || var1 instanceof ГЕ && ((ГЕ)var1).hasDisconnected()) {
            мЕ var2 = this.merchantInventory.removeStackFromSlot(0);
            if (!var2.isEmpty()) {
               var1.dropItem(var2, false);
            }

            var2 = this.merchantInventory.removeStackFromSlot(1);
            if (!var2.isEmpty()) {
               var1.dropItem(var2, false);
            }
         } else {
            var1.inventory.placeItemBackInInventory(var1.world, this.merchantInventory.removeStackFromSlot(0));
            var1.inventory.placeItemBackInInventory(var1.world, this.merchantInventory.removeStackFromSlot(1));
         }
      }
   }

   public Ич(int var1, ЭЯ var2, мЮ var3) {
      super(аЭ.MERCHANT, var1);
      this.merchant = var3;
      this.merchantInventory = new юр(var3);
      this.addSlot(new иЛ(this.merchantInventory, 0, 136, 37));
      this.addSlot(new иЛ(this.merchantInventory, 1, 162, 37));
      this.addSlot(new IЮ(var2.player, var3, this.merchantInventory, 2, 220, 37));

      for (int var4 = 0; var4 < 3; var4++) {
         for (int var5 = 0; var5 < 9; var5++) {
            this.addSlot(new иЛ(var2, var5 + var4 * 9 + 9, 108 + var5 * 18, 84 + var4 * 18));
         }
      }

      for (int var6 = 0; var6 < 9; var6++) {
         this.addSlot(new иЛ(var2, var6, 108 + var6 * 18, 142));
      }
   }

   public void setClientSideOffers(жа var1) {
      this.merchant.setClientSideOffers(var1);
   }

   public void func_217046_g(int var1) {
      if (this.getOffers().size() > var1) {
         мЕ var2 = this.merchantInventory.getStackInSlot(0);
         if (!var2.isEmpty()) {
            if (!this.mergeItemStack(var2, 3, 39, true)) {
               return;
            }

            this.merchantInventory.setInventorySlotContents(0, var2);
         }

         мЕ var3 = this.merchantInventory.getStackInSlot(1);
         if (!var3.isEmpty()) {
            if (!this.mergeItemStack(var3, 3, 39, true)) {
               return;
            }

            this.merchantInventory.setInventorySlotContents(1, var3);
         }

         if (this.merchantInventory.getStackInSlot(0).isEmpty() && this.merchantInventory.getStackInSlot(1).isEmpty()) {
            мЕ var4 = ((зК)this.getOffers().get(var1)).getDiscountedBuyingStackFirst();
            this.func_217053_c(0, var4);
            мЕ var5 = ((зК)this.getOffers().get(var1)).getBuyingStackSecond();
            this.func_217053_c(1, var5);
         }
      }
   }
}
