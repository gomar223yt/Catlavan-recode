package sg;

import java.util.List;

public class ИС extends КУ implements аЭ$西 {
   ЬЕ dispenserInventory;
   List inventorySlots;

   @Override
   public мЕ transferStackInSlot(М3 var1, int var2) {
      мЕ var3 = мЕ.EMPTY;
      иЛ var4 = (иЛ)this.inventorySlots.get(var2);
      if (var4 != null && var4.getHasStack()) {
         мЕ var5 = var4.getStack();
         var3 = var5.copy();
         if (var2 < 9) {
            if (!this.mergeItemStack(var5, 9, 45, true)) {
               return мЕ.EMPTY;
            }
         } else if (!this.mergeItemStack(var5, 0, 9, false)) {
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

   public ИС(int var1, ЭЯ var2) {
      this(var1, var2, new ыO(9));
   }

   @Override
   public void onContainerClosed(М3 var1) {
      super.onContainerClosed(var1);
      this.dispenserInventory.closeInventory(var1);
   }

   @Override
   public boolean canInteractWith(М3 var1) {
      return this.dispenserInventory.isUsableByPlayer(var1);
   }

   public ИС(int var1, ЭЯ var2, ЬЕ var3) {
      super(аЭ.GENERIC_3X3, var1);
      assertInventorySize(var3, 9);
      this.dispenserInventory = var3;
      var3.openInventory(var2.player);

      for (int var4 = 0; var4 < 3; var4++) {
         for (int var5 = 0; var5 < 3; var5++) {
            this.addSlot(new иЛ(var3, var5 + var4 * 3, 62 + var5 * 18, 17 + var4 * 18));
         }
      }

      for (int var6 = 0; var6 < 3; var6++) {
         for (int var8 = 0; var8 < 9; var8++) {
            this.addSlot(new иЛ(var2, var8 + var6 * 9 + 9, 8 + var8 * 18, 84 + var6 * 18));
         }
      }

      for (int var7 = 0; var7 < 9; var7++) {
         this.addSlot(new иЛ(var2, var7, 8 + var7 * 18, 142));
      }
   }
}
