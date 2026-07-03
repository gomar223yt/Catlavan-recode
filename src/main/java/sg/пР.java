package sg;

import java.util.List;

public class пР extends КУ implements аЭ$西 {
   бС worldPos;
   List inventorySlots;
   иЛ output;
   иЛ slotDye;
   иЛ slotBanner;
   иЛ slotPattern;
   Runnable runnable;
   оМ field_217034_d = оМ.single();
   ЬЕ inputInventory;
   ЬЕ outputInventory;

   @Override
   public void onContainerClosed(М3 var1) {
      super.onContainerClosed(var1);
      this.worldPos.consume((var2, var3) -> this.clearContainer(var1, var1.world, this.inputInventory));
   }

   @Override
   public мЕ transferStackInSlot(М3 var1, int var2) {
      мЕ var3 = мЕ.EMPTY;
      иЛ var4 = (иЛ)this.inventorySlots.get(var2);
      if (var4 != null && var4.getHasStack()) {
         мЕ var5 = var4.getStack();
         var3 = var5.copy();
         if (var2 == this.output.slotNumber) {
            if (!this.mergeItemStack(var5, 4, 40, true)) {
               return мЕ.EMPTY;
            }

            var4.onSlotChange(var5, var3);
         } else if (var2 != this.slotDye.slotNumber && var2 != this.slotBanner.slotNumber && var2 != this.slotPattern.slotNumber) {
            if (var5.getItem() instanceof 弟Е) {
               if (!this.mergeItemStack(var5, this.slotBanner.slotNumber, this.slotBanner.slotNumber + 1, false)) {
                  return мЕ.EMPTY;
               }
            } else if (var5.getItem() instanceof П弟) {
               if (!this.mergeItemStack(var5, this.slotDye.slotNumber, this.slotDye.slotNumber + 1, false)) {
                  return мЕ.EMPTY;
               }
            } else if (var5.getItem() instanceof ЦМ) {
               if (!this.mergeItemStack(var5, this.slotPattern.slotNumber, this.slotPattern.slotNumber + 1, false)) {
                  return мЕ.EMPTY;
               }
            } else if (var2 >= 4 && var2 < 31) {
               if (!this.mergeItemStack(var5, 31, 40, false)) {
                  return мЕ.EMPTY;
               }
            } else if (var2 >= 31 && var2 < 40 && !this.mergeItemStack(var5, 4, 31, false)) {
               return мЕ.EMPTY;
            }
         } else if (!this.mergeItemStack(var5, 4, 40, false)) {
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

   public void func_217020_a(Runnable var1) {
      this.runnable = var1;
   }

   public пР(int var1, ЭЯ var2, бС var3) {
      super(аЭ.LOOM, var1);
      this.runnable = () -> {
      };
      this.inputInventory = new В9(this, 3);
      this.outputInventory = new Хд(this, 1);
      this.worldPos = var3;
      this.slotBanner = this.addSlot(new 西е(this, this.inputInventory, 0, 13, 26));
      this.slotDye = this.addSlot(new К6(this, this.inputInventory, 1, 33, 26));
      this.slotPattern = this.addSlot(new че(this, this.inputInventory, 2, 23, 45));
      this.output = this.addSlot(new OЫ(this, this.outputInventory, 0, 143, 58, var3));

      for (int var4 = 0; var4 < 3; var4++) {
         for (int var5 = 0; var5 < 9; var5++) {
            this.addSlot(new иЛ(var2, var5 + var4 * 9 + 9, 8 + var5 * 18, 84 + var4 * 18));
         }
      }

      for (int var6 = 0; var6 < 9; var6++) {
         this.addSlot(new иЛ(var2, var6, 8 + var6 * 18, 142));
      }

      this.trackInt(this.field_217034_d);
   }

   public иЛ getOutputSlot() {
      return this.output;
   }

   public пР(int var1, ЭЯ var2) {
      this(var1, var2, бС.DUMMY);
   }

   private void createOutputStack() {
      if (this.field_217034_d.get() > 0) {
         мЕ var1 = this.slotBanner.getStack();
         мЕ var2 = this.slotDye.getStack();
         мЕ var3 = мЕ.EMPTY;
         if (!var1.isEmpty() && !var2.isEmpty()) {
            var3 = var1.copy();
            var3.setCount(1);
            Уш var4 = Уш.values()[this.field_217034_d.get()];
            лЗ var5 = ((П弟)var2.getItem()).getDyeColor();
            ЛЛ var6 = var3.getOrCreateChildTag("BlockEntityTag");
            Мк var7;
            if (var6.contains("Patterns", 9)) {
               var7 = var6.getList("Patterns", 10);
            } else {
               var7 = new Мк();
               var6.put("Patterns", var7);
            }

            ЛЛ var8 = new ЛЛ();
            var8.putString("Pattern", var4.getHashname());
            var8.putInt("Color", var5.getId());
            var7.add(var8);
         }

         if (!мЕ.areItemStacksEqual(var3, this.output.getStack())) {
            this.output.putStack(var3);
         }
      }
   }

   @Override
   public boolean canInteractWith(М3 var1) {
      return isWithinUsableDistance(this.worldPos, var1, Рщ.LOOM);
   }

   public иЛ getBannerSlot() {
      return this.slotBanner;
   }

   @Override
   public boolean enchantItem(М3 var1, int var2) {
      if (var2 > 0 && var2 <= Уш.PATTERN_ITEM_INDEX) {
         this.field_217034_d.set(var2);
         this.createOutputStack();
         return true;
      } else {
         return false;
      }
   }

   public int func_217023_e() {
      return this.field_217034_d.get();
   }

   public иЛ getDyeSlot() {
      return this.slotDye;
   }

   public иЛ getPatternSlot() {
      return this.slotPattern;
   }

   @Override
   public void onCraftMatrixChanged(ЬЕ var1) {
      мЕ var2 = this.slotBanner.getStack();
      мЕ var3 = this.slotDye.getStack();
      мЕ var4 = this.slotPattern.getStack();
      мЕ var5 = this.output.getStack();
      if (var5.isEmpty()
         || !var2.isEmpty()
            && !var3.isEmpty()
            && this.field_217034_d.get() > 0
            && (this.field_217034_d.get() < Уш.BANNER_PATTERNS_COUNT - Уш.BANNERS_WITH_ITEMS || !var4.isEmpty())) {
         if (!var4.isEmpty() && var4.getItem() instanceof ЦМ) {
            ЛЛ var6 = var2.getOrCreateChildTag("BlockEntityTag");
            boolean var7 = var6.contains("Patterns", 9) && !var2.isEmpty() && var6.getList("Patterns", 10).size() >= 6;
            if (var7) {
               this.field_217034_d.set(0);
            } else {
               this.field_217034_d.set(((ЦМ)var4.getItem()).getBannerPattern().ordinal());
            }
         }
      } else {
         this.output.putStack(мЕ.EMPTY);
         this.field_217034_d.set(0);
      }

      this.createOutputStack();
      this.detectAndSendChanges();
   }
}
