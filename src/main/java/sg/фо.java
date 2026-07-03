package sg;

import java.util.List;

public class фо extends КУ implements аЭ$西 {
   гO field_217001_f;
   бС worldPosCallable;
   ЬЕ tableInventory = new з诶(this, 2);
   List inventorySlots;

   @Override
   public void onContainerClosed(М3 var1) {
      super.onContainerClosed(var1);
      this.field_217001_f.removeStackFromSlot(2);
      this.worldPosCallable.consume((var2, var3) -> this.clearContainer(var1, var1.world, this.tableInventory));
   }

   private void func_216993_a(мЕ var1, мЕ var2, мЕ var3) {
      this.worldPosCallable.consume((var4, var5) -> {
         ф9 var6 = var2.getItem();
         м4 var7 = OД.getData(var1, var4);
         if (var7 != null) {
            мЕ var8;
            if (var6 == оТ.PAPER && !var7.locked && var7.scale < 4) {
               var8 = var1.copy();
               var8.setCount(1);
               var8.getOrCreateTag().putInt("map_scale_direction", 1);
               this.detectAndSendChanges();
            } else if (var6 == оТ.GLASS_PANE && !var7.locked) {
               var8 = var1.copy();
               var8.setCount(1);
               var8.getOrCreateTag().putBoolean("map_to_lock", true);
               this.detectAndSendChanges();
            } else {
               if (var6 != оТ.MAP) {
                  this.field_217001_f.removeStackFromSlot(2);
                  this.detectAndSendChanges();
                  return;
               }

               var8 = var1.copy();
               var8.setCount(2);
               this.detectAndSendChanges();
            }

            if (!мЕ.areItemStacksEqual(var8, var3)) {
               this.field_217001_f.setInventorySlotContents(2, var8);
               this.detectAndSendChanges();
            }
         }
      });
   }

   @Override
   public мЕ transferStackInSlot(М3 var1, int var2) {
      мЕ var3 = мЕ.EMPTY;
      иЛ var4 = (иЛ)this.inventorySlots.get(var2);
      if (var4 != null && var4.getHasStack()) {
         мЕ var5 = var4.getStack();
         ф9 var6 = var5.getItem();
         var3 = var5.copy();
         if (var2 == 2) {
            var6.onCreated(var5, var1.world, var1);
            if (!this.mergeItemStack(var5, 3, 39, true)) {
               return мЕ.EMPTY;
            }

            var4.onSlotChange(var5, var3);
         } else if (var2 != 1 && var2 != 0) {
            if (var6 == оТ.FILLED_MAP) {
               if (!this.mergeItemStack(var5, 0, 1, false)) {
                  return мЕ.EMPTY;
               }
            } else if (var6 != оТ.PAPER && var6 != оТ.MAP && var6 != оТ.GLASS_PANE) {
               if (var2 >= 3 && var2 < 30) {
                  if (!this.mergeItemStack(var5, 30, 39, false)) {
                     return мЕ.EMPTY;
                  }
               } else if (var2 >= 30 && var2 < 39 && !this.mergeItemStack(var5, 3, 30, false)) {
                  return мЕ.EMPTY;
               }
            } else if (!this.mergeItemStack(var5, 1, 2, false)) {
               return мЕ.EMPTY;
            }
         } else if (!this.mergeItemStack(var5, 3, 39, false)) {
            return мЕ.EMPTY;
         }

         if (var5.isEmpty()) {
            var4.putStack(мЕ.EMPTY);
         }

         var4.onSlotChanged();
         if (var5.getCount() == var3.getCount()) {
            return мЕ.EMPTY;
         }

         var4.onTake(var1, var5);
         this.detectAndSendChanges();
      }

      return var3;
   }

   @Override
   public boolean canInteractWith(М3 var1) {
      return isWithinUsableDistance(this.worldPosCallable, var1, Рщ.CARTOGRAPHY_TABLE);
   }

   public фо(int var1, ЭЯ var2, бС var3) {
      super(аЭ.CARTOGRAPHY_TABLE, var1);
      this.field_217001_f = new 弟Щ(this);
      this.worldPosCallable = var3;
      this.addSlot(new 2С(this, this.tableInventory, 0, 15, 15));
      this.addSlot(new 8Н(this, this.tableInventory, 1, 15, 52));
      this.addSlot(new ХЧ(this, this.field_217001_f, 2, 145, 39, var3));

      for (int var4 = 0; var4 < 3; var4++) {
         for (int var5 = 0; var5 < 9; var5++) {
            this.addSlot(new иЛ(var2, var5 + var4 * 9 + 9, 8 + var5 * 18, 84 + var4 * 18));
         }
      }

      for (int var6 = 0; var6 < 9; var6++) {
         this.addSlot(new иЛ(var2, var6, 8 + var6 * 18, 142));
      }
   }

   public фо(int var1, ЭЯ var2) {
      this(var1, var2, бС.DUMMY);
   }

   @Override
   public boolean canMergeSlot(мЕ var1, иЛ var2) {
      return var2.inventory != this.field_217001_f && super.canMergeSlot(var1, var2);
   }

   @Override
   public void onCraftMatrixChanged(ЬЕ var1) {
      мЕ var2 = this.tableInventory.getStackInSlot(0);
      мЕ var3 = this.tableInventory.getStackInSlot(1);
      мЕ var4 = this.field_217001_f.getStackInSlot(2);
      if (var4.isEmpty() || !var2.isEmpty() && !var3.isEmpty()) {
         if (!var2.isEmpty() && !var3.isEmpty()) {
            this.func_216993_a(var2, var3, var4);
         }
      } else {
         this.field_217001_f.removeStackFromSlot(2);
      }
   }
}
