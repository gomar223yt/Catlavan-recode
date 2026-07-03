package sg;

import java.util.List;

public class рж extends КУ implements аЭ$西 {
   Ы0 field_216983_d;
   ЬЕ tileBrewingStand;
   иЛ slot;
   List inventorySlots;

   public рж(int var1, ЭЯ var2) {
      this(var1, var2, new ыO(5), new ъъ(2));
   }

   public int func_216981_f() {
      return this.field_216983_d.get(0);
   }

   public рж(int var1, ЭЯ var2, ЬЕ var3, Ы0 var4) {
      super(аЭ.BREWING_STAND, var1);
      assertInventorySize(var3, 5);
      assertIntArraySize(var4, 2);
      this.tileBrewingStand = var3;
      this.field_216983_d = var4;
      this.addSlot(new 衣ъ(var3, 0, 56, 51));
      this.addSlot(new 衣ъ(var3, 1, 79, 58));
      this.addSlot(new 衣ъ(var3, 2, 102, 51));
      this.slot = this.addSlot(new еН(var3, 3, 79, 17));
      this.addSlot(new OВ(var3, 4, 17, 17));
      this.trackIntArray(var4);

      for (int var5 = 0; var5 < 3; var5++) {
         for (int var6 = 0; var6 < 9; var6++) {
            this.addSlot(new иЛ(var2, var6 + var5 * 9 + 9, 8 + var6 * 18, 84 + var5 * 18));
         }
      }

      for (int var7 = 0; var7 < 9; var7++) {
         this.addSlot(new иЛ(var2, var7, 8 + var7 * 18, 142));
      }
   }

   public int func_216982_e() {
      return this.field_216983_d.get(1);
   }

   @Override
   public мЕ transferStackInSlot(М3 var1, int var2) {
      мЕ var3 = мЕ.EMPTY;
      иЛ var4 = (иЛ)this.inventorySlots.get(var2);
      if (var4 != null && var4.getHasStack()) {
         мЕ var5 = var4.getStack();
         var3 = var5.copy();
         if ((var2 < 0 || var2 > 2) && var2 != 3 && var2 != 4) {
            if (OВ.isValidBrewingFuel(var3)) {
               if (this.mergeItemStack(var5, 4, 5, false) || this.slot.isItemValid(var5) && !this.mergeItemStack(var5, 3, 4, false)) {
                  return мЕ.EMPTY;
               }
            } else if (this.slot.isItemValid(var5)) {
               if (!this.mergeItemStack(var5, 3, 4, false)) {
                  return мЕ.EMPTY;
               }
            } else if (衣ъ.canHoldPotion(var3) && var3.getCount() == 1) {
               if (!this.mergeItemStack(var5, 0, 3, false)) {
                  return мЕ.EMPTY;
               }
            } else if (var2 >= 5 && var2 < 32) {
               if (!this.mergeItemStack(var5, 32, 41, false)) {
                  return мЕ.EMPTY;
               }
            } else if (var2 >= 32 && var2 < 41) {
               if (!this.mergeItemStack(var5, 5, 32, false)) {
                  return мЕ.EMPTY;
               }
            } else if (!this.mergeItemStack(var5, 5, 41, false)) {
               return мЕ.EMPTY;
            }
         } else {
            if (!this.mergeItemStack(var5, 5, 41, true)) {
               return мЕ.EMPTY;
            }

            var4.onSlotChange(var5, var3);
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

   @Override
   public boolean canInteractWith(М3 var1) {
      return this.tileBrewingStand.isUsableByPlayer(var1);
   }
}
