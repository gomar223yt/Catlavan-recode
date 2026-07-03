package sg;

import com.mojang.datafixers.util.Pair;

public class иЛ {
   ЬЕ inventory;
   int slotIndex;
   int xPos;
   int yPos;

   protected void onSwapCraft(int var1) {
   }

   public boolean canTakeStack(М3 var1) {
      return true;
   }

   public мЕ onTake(М3 var1, мЕ var2) {
      this.onSlotChanged();
      return var2;
   }

   public boolean getHasStack() {
      return !this.getStack().isEmpty();
   }

   public boolean isEnabled() {
      return true;
   }

   public boolean isItemValid(мЕ var1) {
      return true;
   }

   public void onSlotChanged() {
      this.inventory.markDirty();
   }

   public иЛ(ЬЕ var1, int var2, int var3, int var4) {
      this.inventory = var1;
      this.slotIndex = var2;
      this.xPos = var3;
      this.yPos = var4;
   }

   public int getItemStackLimit(мЕ var1) {
      return this.getSlotStackLimit();
   }

   public мЕ getStack() {
      return this.inventory.getStackInSlot(this.slotIndex);
   }

   public void onSlotChange(мЕ var1, мЕ var2) {
      int var3 = var2.getCount() - var1.getCount();
      if (var3 > 0) {
         this.onCrafting(var2, var3);
      }
   }

   public мЕ decrStackSize(int var1) {
      return this.inventory.decrStackSize(this.slotIndex, var1);
   }

   public void putStack(мЕ var1) {
      this.inventory.setInventorySlotContents(this.slotIndex, var1);
      this.onSlotChanged();
   }

   public Pair getBackground() {
      return null;
   }

   protected void onCrafting(мЕ var1, int var2) {
   }

   protected void onCrafting(мЕ var1) {
   }

   public int getSlotStackLimit() {
      return this.inventory.getInventoryStackLimit();
   }
}
