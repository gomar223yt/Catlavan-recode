package sg;

import java.util.List;

public class ЦФ extends КУ implements аЭ$西 {
   ЬЕ lowerChestInventory;
   int numRows;
   List inventorySlots;

   public static ЦФ createGeneric9X4(int var0, ЭЯ var1) {
      return new ЦФ(аЭ.GENERIC_9X4, var0, var1, 4);
   }

   public ЦФ(аЭ var1, int var2, ЭЯ var3, ЬЕ var4, int var5) {
      super(var1, var2);
      assertInventorySize(var4, var5 * 9);
      this.lowerChestInventory = var4;
      this.numRows = var5;
      var4.openInventory(var3.player);
      int var6 = (this.numRows - 4) * 18;

      for (int var7 = 0; var7 < this.numRows; var7++) {
         for (int var8 = 0; var8 < 9; var8++) {
            this.addSlot(new иЛ(var4, var8 + var7 * 9, 8 + var8 * 18, 18 + var7 * 18));
         }
      }

      for (int var9 = 0; var9 < 3; var9++) {
         for (int var11 = 0; var11 < 9; var11++) {
            this.addSlot(new иЛ(var3, var11 + var9 * 9 + 9, 8 + var11 * 18, 103 + var9 * 18 + var6));
         }
      }

      for (int var10 = 0; var10 < 9; var10++) {
         this.addSlot(new иЛ(var3, var10, 8 + var10 * 18, 161 + var6));
      }
   }

   public static ЦФ createGeneric9X3(int var0, ЭЯ var1, ЬЕ var2) {
      return new ЦФ(аЭ.GENERIC_9X3, var0, var1, var2, 3);
   }

   public static ЦФ createGeneric9X5(int var0, ЭЯ var1) {
      return new ЦФ(аЭ.GENERIC_9X5, var0, var1, 5);
   }

   @Override
   public мЕ transferStackInSlot(М3 var1, int var2) {
      мЕ var3 = мЕ.EMPTY;
      иЛ var4 = (иЛ)this.inventorySlots.get(var2);
      if (var4 != null && var4.getHasStack()) {
         мЕ var5 = var4.getStack();
         var3 = var5.copy();
         if (var2 < this.numRows * 9) {
            if (!this.mergeItemStack(var5, this.numRows * 9, this.inventorySlots.size(), true)) {
               return мЕ.EMPTY;
            }
         } else if (!this.mergeItemStack(var5, 0, this.numRows * 9, false)) {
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

   public static ЦФ createGeneric9X1(int var0, ЭЯ var1) {
      return new ЦФ(аЭ.GENERIC_9X1, var0, var1, 1);
   }

   public static ЦФ createGeneric9X3(int var0, ЭЯ var1) {
      return new ЦФ(аЭ.GENERIC_9X3, var0, var1, 3);
   }

   private ЦФ(аЭ var1, int var2, ЭЯ var3, int var4) {
      this(var1, var2, var3, new ыO(9 * var4), var4);
   }

   public static ЦФ createGeneric9X6(int var0, ЭЯ var1) {
      return new ЦФ(аЭ.GENERIC_9X6, var0, var1, 6);
   }

   public int getNumRows() {
      return this.numRows;
   }

   @Override
   public boolean canInteractWith(М3 var1) {
      return this.lowerChestInventory.isUsableByPlayer(var1);
   }

   public ЬЕ getLowerChestInventory() {
      return this.lowerChestInventory;
   }

   public static ЦФ createGeneric9X2(int var0, ЭЯ var1) {
      return new ЦФ(аЭ.GENERIC_9X2, var0, var1, 2);
   }

   public static ЦФ createGeneric9X6(int var0, ЭЯ var1, ЬЕ var2) {
      return new ЦФ(аЭ.GENERIC_9X6, var0, var1, var2, 6);
   }

   @Override
   public void onContainerClosed(М3 var1) {
      super.onContainerClosed(var1);
      this.lowerChestInventory.closeInventory(var1);
   }
}
