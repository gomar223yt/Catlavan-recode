package sg;

import java.util.List;

public abstract class 46 extends КУ implements аЭ$西 {
   бС field_234644_e_;
   ЬЕ field_234643_d_;
   List inventorySlots;
   гO field_234642_c_ = new гO();
   М3 field_234645_f_;

   protected abstract boolean func_230303_b_(М3 var1, boolean var2);

   protected boolean func_241210_a_(мЕ var1) {
      return false;
   }

   @Override
   public boolean canInteractWith(М3 var1) {
      return (Boolean)this.field_234644_e_
         .applyOrElse(
            (var2, var3) -> !this.func_230302_a_(var2.getBlockState(var3))
                  ? false
                  : var1.getDistanceSq((double)var3.getX() + 0.5, (double)var3.getY() + 0.5, (double)var3.getZ() + 0.5) <= 64.0,
            true
         );
   }

   protected abstract boolean func_230302_a_(йщ var1);

   @Override
   public void onCraftMatrixChanged(ЬЕ var1) {
      super.onCraftMatrixChanged(var1);
      if (var1 == this.field_234643_d_) {
         this.updateRepairOutput();
      }
   }

   @Override
   public void onContainerClosed(М3 var1) {
      super.onContainerClosed(var1);
      this.field_234644_e_.consume((var2, var3) -> this.clearContainer(var1, var2, this.field_234643_d_));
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
         } else if (var2 != 0 && var2 != 1) {
            if (var2 >= 3 && var2 < 39) {
               int var6 = this.func_241210_a_(var3) ? 1 : 0;
               if (!this.mergeItemStack(var5, var6, 2, false)) {
                  return мЕ.EMPTY;
               }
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

   protected abstract мЕ func_230301_a_(М3 var1, мЕ var2);

   public _6/* $VF was: 46*/(аЭ var1, int var2, ЭЯ var3, бС var4) {
      super(var1, var2);
      this.field_234643_d_ = new ЩЕ(this, 2);
      this.field_234644_e_ = var4;
      this.field_234645_f_ = var3.player;
      this.addSlot(new иЛ(this.field_234643_d_, 0, 27, 47));
      this.addSlot(new иЛ(this.field_234643_d_, 1, 76, 47));
      this.addSlot(new 4ш(this, this.field_234642_c_, 2, 134, 47));

      for (int var5 = 0; var5 < 3; var5++) {
         for (int var6 = 0; var6 < 9; var6++) {
            this.addSlot(new иЛ(var3, var6 + var5 * 9 + 9, 8 + var6 * 18, 84 + var5 * 18));
         }
      }

      for (int var7 = 0; var7 < 9; var7++) {
         this.addSlot(new иЛ(var3, var7, 8 + var7 * 18, 142));
      }
   }

   public abstract void updateRepairOutput();
}
