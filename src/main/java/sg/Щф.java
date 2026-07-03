package sg;

import java.util.List;

public class Щф extends КУ implements аЭ$西 {
   ЬЕ hopperInventory;
   List inventorySlots;

   @Override
   public boolean canInteractWith(М3 var1) {
      return this.hopperInventory.isUsableByPlayer(var1);
   }

   @Override
   public void onContainerClosed(М3 var1) {
      super.onContainerClosed(var1);
      this.hopperInventory.closeInventory(var1);
   }

   public Щф(int var1, ЭЯ var2) {
      this(var1, var2, new ыO(5));
   }

   public Щф(int var1, ЭЯ var2, ЬЕ var3) {
      super(аЭ.HOPPER, var1);
      this.hopperInventory = var3;
      assertInventorySize(var3, 5);
      var3.openInventory(var2.player);
      byte var4 = 51;

      for (int var5 = 0; var5 < 5; var5++) {
         this.addSlot(new иЛ(var3, var5, 44 + var5 * 18, 20));
      }

      for (int var7 = 0; var7 < 3; var7++) {
         for (int var6 = 0; var6 < 9; var6++) {
            this.addSlot(new иЛ(var2, var6 + var7 * 9 + 9, 8 + var6 * 18, var7 * 18 + 51));
         }
      }

      for (int var8 = 0; var8 < 9; var8++) {
         this.addSlot(new иЛ(var2, var8, 8 + var8 * 18, 109));
      }
   }

   @Override
   public мЕ transferStackInSlot(М3 var1, int var2) {
      мЕ var3 = мЕ.EMPTY;
      иЛ var4 = (иЛ)this.inventorySlots.get(var2);
      if (var4 != null && var4.getHasStack()) {
         мЕ var5 = var4.getStack();
         var3 = var5.copy();
         if (var2 < this.hopperInventory.getSizeInventory()) {
            if (!this.mergeItemStack(var5, this.hopperInventory.getSizeInventory(), this.inventorySlots.size(), true)) {
               return мЕ.EMPTY;
            }
         } else if (!this.mergeItemStack(var5, 0, this.hopperInventory.getSizeInventory(), false)) {
            return мЕ.EMPTY;
         }

         if (var5.isEmpty()) {
            var4.putStack(мЕ.EMPTY);
         } else {
            var4.onSlotChanged();
         }
      }

      return var3;
   }
}
