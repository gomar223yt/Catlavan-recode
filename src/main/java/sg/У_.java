package sg;

import java.util.List;

public class У_ extends КУ implements аЭ$西 {
   Ы0 field_216972_f;
   ЬЕ tileBeacon = new иы(this, 1);
   бС worldPosCallable;
   List inventorySlots;
   3Т beaconSlot;

   public lЭ func_216967_f() {
      return lЭ.get(this.field_216972_f.get(1));
   }

   public У_(int var1, ЬЕ var2) {
      this(var1, var2, new ъъ(3), бС.DUMMY);
   }

   @Override
   public void updateProgressBar(int var1, int var2) {
      super.updateProgressBar(var1, var2);
      this.detectAndSendChanges();
   }

   public boolean func_216970_h() {
      return !this.tileBeacon.getStackInSlot(0).isEmpty();
   }

   @Override
   public boolean canInteractWith(М3 var1) {
      return isWithinUsableDistance(this.worldPosCallable, var1, Рщ.BEACON);
   }

   public int func_216969_e() {
      return this.field_216972_f.get(0);
   }

   public lЭ func_216968_g() {
      return lЭ.get(this.field_216972_f.get(2));
   }

   @Override
   public мЕ transferStackInSlot(М3 var1, int var2) {
      мЕ var3 = мЕ.EMPTY;
      иЛ var4 = (иЛ)this.inventorySlots.get(var2);
      if (var4 != null && var4.getHasStack()) {
         мЕ var5 = var4.getStack();
         var3 = var5.copy();
         if (var2 == 0) {
            if (!this.mergeItemStack(var5, 1, 37, true)) {
               return мЕ.EMPTY;
            }

            var4.onSlotChange(var5, var3);
         } else if (!this.beaconSlot.getHasStack() && this.beaconSlot.isItemValid(var5) && var5.getCount() == 1) {
            if (!this.mergeItemStack(var5, 0, 1, false)) {
               return мЕ.EMPTY;
            }
         } else if (var2 >= 1 && var2 < 28) {
            if (!this.mergeItemStack(var5, 28, 37, false)) {
               return мЕ.EMPTY;
            }
         } else if (var2 >= 28 && var2 < 37) {
            if (!this.mergeItemStack(var5, 1, 28, false)) {
               return мЕ.EMPTY;
            }
         } else if (!this.mergeItemStack(var5, 1, 37, false)) {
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

   @Override
   public void onContainerClosed(М3 var1) {
      super.onContainerClosed(var1);
      if (!var1.world.isRemote) {
         мЕ var2 = this.beaconSlot.decrStackSize(this.beaconSlot.getSlotStackLimit());
         if (!var2.isEmpty()) {
            var1.dropItem(var2, false);
         }
      }
   }

   public void func_216966_c(int var1, int var2) {
      if (this.beaconSlot.getHasStack()) {
         this.field_216972_f.set(1, var1);
         this.field_216972_f.set(2, var2);
         this.beaconSlot.decrStackSize(1);
      }
   }

   public У_(int var1, ЬЕ var2, Ы0 var3, бС var4) {
      super(аЭ.BEACON, var1);
      assertIntArraySize(var3, 3);
      this.field_216972_f = var3;
      this.worldPosCallable = var4;
      this.beaconSlot = new 3Т(this, this.tileBeacon, 0, 136, 110);
      this.addSlot(this.beaconSlot);
      this.trackIntArray(var3);
      byte var5 = 36;
      short var6 = 137;

      for (int var7 = 0; var7 < 3; var7++) {
         for (int var8 = 0; var8 < 9; var8++) {
            this.addSlot(new иЛ(var2, var8 + var7 * 9 + 9, 36 + var8 * 18, 137 + var7 * 18));
         }
      }

      for (int var9 = 0; var9 < 9; var9++) {
         this.addSlot(new иЛ(var2, var9, 36 + var9 * 18, 195));
      }
   }
}
