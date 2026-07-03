package sg;

import java.util.List;

public class Аl extends КУ implements аЭ$西 {
   List inventorySlots;
   ЬЕ inventory;

   @Override
   public мЕ transferStackInSlot(М3 var1, int var2) {
      мЕ var3 = мЕ.EMPTY;
      иЛ var4 = (иЛ)this.inventorySlots.get(var2);
      if (var4 != null && var4.getHasStack()) {
         мЕ var5 = var4.getStack();
         var3 = var5.copy();
         if (var2 < this.inventory.getSizeInventory()) {
            if (!this.mergeItemStack(var5, this.inventory.getSizeInventory(), this.inventorySlots.size(), true)) {
               return мЕ.EMPTY;
            }
         } else if (!this.mergeItemStack(var5, 0, this.inventory.getSizeInventory(), false)) {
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

   public Аl(int var1, ЭЯ var2, ЬЕ var3) {
      super(аЭ.SHULKER_BOX, var1);
      assertInventorySize(var3, 27);
      this.inventory = var3;
      var3.openInventory(var2.player);
      byte var4 = 3;
      byte var5 = 9;

      for (int var6 = 0; var6 < 3; var6++) {
         for (int var7 = 0; var7 < 9; var7++) {
            this.addSlot(new фв(var3, var7 + var6 * 9, 8 + var7 * 18, 18 + var6 * 18));
         }
      }

      for (int var8 = 0; var8 < 3; var8++) {
         for (int var10 = 0; var10 < 9; var10++) {
            this.addSlot(new иЛ(var2, var10 + var8 * 9 + 9, 8 + var10 * 18, 84 + var8 * 18));
         }
      }

      for (int var9 = 0; var9 < 9; var9++) {
         this.addSlot(new иЛ(var2, var9, 8 + var9 * 18, 142));
      }
   }

   @Override
   public void onContainerClosed(М3 var1) {
      super.onContainerClosed(var1);
      this.inventory.closeInventory(var1);
   }

   public Аl(int var1, ЭЯ var2) {
      this(var1, var2, new ыO(27));
   }

   @Override
   public boolean canInteractWith(М3 var1) {
      return this.inventory.isUsableByPlayer(var1);
   }
}
