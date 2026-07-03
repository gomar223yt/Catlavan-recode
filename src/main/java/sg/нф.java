package sg;

import com.google.common.collect.Lists;
import java.util.List;

public class нф extends КУ implements аЭ$西 {
   List recipes;
   Runnable inventoryUpdateListener;
   оМ selectedRecipe = оМ.single();
   гO inventory;
   иЛ outputInventorySlot;
   ЬЕ inputInventory;
   List inventorySlots;
   Вг world;
   мЕ itemStackInput;
   бС worldPosCallable;
   иЛ inputInventorySlot;

   public int getRecipeListSize() {
      return this.recipes.size();
   }

   public void setInventoryUpdateListener(Runnable var1) {
      this.inventoryUpdateListener = var1;
   }

   private void updateRecipeResultSlot() {
      if (!this.recipes.isEmpty() && this.func_241818_d_(this.selectedRecipe.get())) {
         А9 var1 = (А9)this.recipes.get(this.selectedRecipe.get());
         this.inventory.setRecipeUsed(var1);
         this.outputInventorySlot.putStack(var1.getCraftingResult(this.inputInventory));
      } else {
         this.outputInventorySlot.putStack(мЕ.EMPTY);
      }

      this.detectAndSendChanges();
   }

   public нф(int var1, ЭЯ var2) {
      this(var1, var2, бС.DUMMY);
   }

   @Override
   public мЕ transferStackInSlot(М3 var1, int var2) {
      мЕ var3 = мЕ.EMPTY;
      иЛ var4 = (иЛ)this.inventorySlots.get(var2);
      if (var4 != null && var4.getHasStack()) {
         мЕ var5 = var4.getStack();
         ф9 var6 = var5.getItem();
         var3 = var5.copy();
         if (var2 == 1) {
            var6.onCreated(var5, var1.world, var1);
            if (!this.mergeItemStack(var5, 2, 38, true)) {
               return мЕ.EMPTY;
            }

            var4.onSlotChange(var5, var3);
         } else if (var2 == 0) {
            if (!this.mergeItemStack(var5, 2, 38, false)) {
               return мЕ.EMPTY;
            }
         } else if (this.world.getRecipeManager().getRecipe(lГ.STONECUTTING, new ыO(var5), this.world).isPresent()) {
            if (!this.mergeItemStack(var5, 0, 1, false)) {
               return мЕ.EMPTY;
            }
         } else if (var2 >= 2 && var2 < 29) {
            if (!this.mergeItemStack(var5, 29, 38, false)) {
               return мЕ.EMPTY;
            }
         } else if (var2 >= 29 && var2 < 38 && !this.mergeItemStack(var5, 2, 29, false)) {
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
   public boolean enchantItem(М3 var1, int var2) {
      if (this.func_241818_d_(var2)) {
         this.selectedRecipe.set(var2);
         this.updateRecipeResultSlot();
      }

      return true;
   }

   @Override
   public аЭ getType() {
      return аЭ.STONECUTTER;
   }

   @Override
   public boolean canMergeSlot(мЕ var1, иЛ var2) {
      return var2.inventory != this.inventory && super.canMergeSlot(var1, var2);
   }

   private void updateAvailableRecipes(ЬЕ var1, мЕ var2) {
      this.recipes.clear();
      this.selectedRecipe.set(-1);
      this.outputInventorySlot.putStack(мЕ.EMPTY);
      if (!var2.isEmpty()) {
         this.recipes = this.world.getRecipeManager().getRecipes(lГ.STONECUTTING, var1, this.world);
      }
   }

   public нф(int var1, ЭЯ var2, бС var3) {
      super(аЭ.STONECUTTER, var1);
      this.recipes = Lists.newArrayList();
      this.itemStackInput = мЕ.EMPTY;
      this.inventoryUpdateListener = () -> {
      };
      this.inputInventory = new 必Д(this, 1);
      this.inventory = new гO();
      this.worldPosCallable = var3;
      this.world = var2.player.world;
      this.inputInventorySlot = this.addSlot(new иЛ(this.inputInventory, 0, 20, 33));
      this.outputInventorySlot = this.addSlot(new кж(this, this.inventory, 1, 143, 33, var3));

      for (int var4 = 0; var4 < 3; var4++) {
         for (int var5 = 0; var5 < 9; var5++) {
            this.addSlot(new иЛ(var2, var5 + var4 * 9 + 9, 8 + var5 * 18, 84 + var4 * 18));
         }
      }

      for (int var6 = 0; var6 < 9; var6++) {
         this.addSlot(new иЛ(var2, var6, 8 + var6 * 18, 142));
      }

      this.trackInt(this.selectedRecipe);
   }

   @Override
   public boolean canInteractWith(М3 var1) {
      return isWithinUsableDistance(this.worldPosCallable, var1, Рщ.STONECUTTER);
   }

   public List getRecipeList() {
      return this.recipes;
   }

   @Override
   public void onContainerClosed(М3 var1) {
      super.onContainerClosed(var1);
      this.inventory.removeStackFromSlot(1);
      this.worldPosCallable.consume((var2, var3) -> this.clearContainer(var1, var1.world, this.inputInventory));
   }

   @Override
   public void onCraftMatrixChanged(ЬЕ var1) {
      мЕ var2 = this.inputInventorySlot.getStack();
      if (var2.getItem() != this.itemStackInput.getItem()) {
         this.itemStackInput = var2.copy();
         this.updateAvailableRecipes(var1, var2);
      }
   }

   public int getSelectedRecipe() {
      return this.selectedRecipe.get();
   }

   public boolean hasItemsinInputSlot() {
      return this.inputInventorySlot.getHasStack() && !this.recipes.isEmpty();
   }

   private boolean func_241818_d_(int var1) {
      return var1 >= 0 && var1 < this.recipes.size();
   }
}
