package sg;

import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.stream.Collectors;

public class юИ extends КУ implements аЭ$西 {
   ЬЕ inputInventory;
   бС worldPosCallable;
   ЬЕ outputInventory = new гO();
   List inventorySlots;

   @Override
   public void onCraftMatrixChanged(ЬЕ var1) {
      super.onCraftMatrixChanged(var1);
      if (var1 == this.inputInventory) {
         this.updateRecipeOutput();
      }
   }

   public юИ(int var1, ЭЯ var2) {
      this(var1, var2, бС.DUMMY);
   }

   private мЕ removeEnchantments(мЕ var1, int var2, int var3) {
      мЕ var4 = var1.copy();
      var4.removeChildTag("Enchantments");
      var4.removeChildTag("StoredEnchantments");
      if (var2 > 0) {
         var4.setDamage(var2);
      } else {
         var4.removeChildTag("Damage");
      }

      var4.setCount(var3);
      Map var5 = ЯО.getEnchantments(var1)
         .entrySet()
         .stream()
         .filter(var0 -> ((жЭ)var0.getKey()).isCurse())
         .collect(Collectors.toMap(Entry::getKey, Entry::getValue));
      ЯО.setEnchantments(var5, var4);
      var4.setRepairCost(0);
      if (var4.getItem() == оТ.ENCHANTED_BOOK && var5.size() == 0) {
         var4 = new мЕ(оТ.BOOK);
         if (var1.hasDisplayName()) {
            var4.setDisplayName(var1.getDisplayName());
         }
      }

      for (int var6 = 0; var6 < var5.size(); var6++) {
         var4.setRepairCost(ША.getNewRepairCost(var4.getRepairCost()));
      }

      return var4;
   }

   @Override
   public boolean canInteractWith(М3 var1) {
      return isWithinUsableDistance(this.worldPosCallable, var1, Рщ.GRINDSTONE);
   }

   private мЕ copyEnchantments(мЕ var1, мЕ var2) {
      мЕ var3 = var1.copy();
      Map var4 = ЯО.getEnchantments(var2);

      for (Entry var6 : var4.entrySet()) {
         жЭ var7 = (жЭ)var6.getKey();
         if (!var7.isCurse() || ЯО.getEnchantmentLevel(var7, var3) == 0) {
            var3.addEnchantment(var7, (Integer)var6.getValue());
         }
      }

      return var3;
   }

   public юИ(int var1, ЭЯ var2, бС var3) {
      super(аЭ.GRINDSTONE, var1);
      this.inputInventory = new 西я(this, 2);
      this.worldPosCallable = var3;
      this.addSlot(new зl(this, this.inputInventory, 0, 49, 19));
      this.addSlot(new 1ф(this, this.inputInventory, 1, 49, 40));
      this.addSlot(new ЬА(this, this.outputInventory, 2, 129, 34, var3));

      for (int var4 = 0; var4 < 3; var4++) {
         for (int var5 = 0; var5 < 9; var5++) {
            this.addSlot(new иЛ(var2, var5 + var4 * 9 + 9, 8 + var5 * 18, 84 + var4 * 18));
         }
      }

      for (int var6 = 0; var6 < 9; var6++) {
         this.addSlot(new иЛ(var2, var6, 8 + var6 * 18, 142));
      }
   }

   @Override
   public мЕ transferStackInSlot(М3 var1, int var2) {
      мЕ var3 = мЕ.EMPTY;
      иЛ var4 = (иЛ)this.inventorySlots.get(var2);
      if (var4 != null && var4.getHasStack()) {
         мЕ var5 = var4.getStack();
         var3 = var5.copy();
         мЕ var6 = this.inputInventory.getStackInSlot(0);
         мЕ var7 = this.inputInventory.getStackInSlot(1);
         if (var2 == 2) {
            if (!this.mergeItemStack(var5, 3, 39, true)) {
               return мЕ.EMPTY;
            }

            var4.onSlotChange(var5, var3);
         } else if (var2 != 0 && var2 != 1) {
            if (!var6.isEmpty() && !var7.isEmpty()) {
               if (var2 >= 3 && var2 < 30) {
                  if (!this.mergeItemStack(var5, 30, 39, false)) {
                     return мЕ.EMPTY;
                  }
               } else if (var2 >= 30 && var2 < 39 && !this.mergeItemStack(var5, 3, 30, false)) {
                  return мЕ.EMPTY;
               }
            } else if (!this.mergeItemStack(var5, 0, 2, false)) {
               return мЕ.EMPTY;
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

   @Override
   public void onContainerClosed(М3 var1) {
      super.onContainerClosed(var1);
      this.worldPosCallable.consume((var2, var3) -> this.clearContainer(var1, var2, this.inputInventory));
   }

   private void updateRecipeOutput() {
      мЕ var1 = this.inputInventory.getStackInSlot(0);
      мЕ var2 = this.inputInventory.getStackInSlot(1);
      boolean var3 = !var1.isEmpty() || !var2.isEmpty();
      boolean var4 = !var1.isEmpty() && !var2.isEmpty();
      if (!var3) {
         this.outputInventory.setInventorySlotContents(0, мЕ.EMPTY);
      } else {
         boolean var5 = !var1.isEmpty() && var1.getItem() != оТ.ENCHANTED_BOOK && !var1.isEnchanted()
            || !var2.isEmpty() && var2.getItem() != оТ.ENCHANTED_BOOK && !var2.isEnchanted();
         if (var1.getCount() > 1 || var2.getCount() > 1 || !var4 && var5) {
            this.outputInventory.setInventorySlotContents(0, мЕ.EMPTY);
            this.detectAndSendChanges();
            return;
         }

         byte var6 = 1;
         int var7;
         мЕ var8;
         if (var4) {
            if (var1.getItem() != var2.getItem()) {
               this.outputInventory.setInventorySlotContents(0, мЕ.EMPTY);
               this.detectAndSendChanges();
               return;
            }

            ф9 var9 = var1.getItem();
            int var10 = var9.getMaxDamage() - var1.getDamage();
            int var11 = var9.getMaxDamage() - var2.getDamage();
            int var12 = var10 + var11 + var9.getMaxDamage() * 5 / 100;
            var7 = Math.max(var9.getMaxDamage() - var12, 0);
            var8 = this.copyEnchantments(var1, var2);
            if (!var8.isDamageable()) {
               if (!мЕ.areItemStacksEqual(var1, var2)) {
                  this.outputInventory.setInventorySlotContents(0, мЕ.EMPTY);
                  this.detectAndSendChanges();
                  return;
               }

               var6 = 2;
            }
         } else {
            boolean var13 = !var1.isEmpty();
            var7 = var13 ? var1.getDamage() : var2.getDamage();
            var8 = var13 ? var1 : var2;
         }

         this.outputInventory.setInventorySlotContents(0, this.removeEnchantments(var8, var7, var6));
      }

      this.detectAndSendChanges();
   }
}
