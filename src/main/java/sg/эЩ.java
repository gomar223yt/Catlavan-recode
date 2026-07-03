package sg;

import java.util.List;
import java.util.Optional;

public class эЩ extends О4 implements аЭ$西 {
   ат craftMatrix = new ат(this, 3, 3);
   List inventorySlots;
   бС worldPosCallable;
   гO craftResult = new гO();
   int windowId;
   М3 player;

   @Override
   public int getHeight() {
      return this.craftMatrix.getHeight();
   }

   protected static void updateCraftingResult(int var0, Вг var1, М3 var2, ат var3, гO var4) {
      if (!var1.isRemote) {
         ГЕ var5 = (ГЕ)var2;
         мЕ var6 = мЕ.EMPTY;
         Optional var7 = var1.getServer().getRecipeManager().getRecipe(lГ.CRAFTING, var3, var1);
         if (var7.isPresent()) {
            пЙ var8 = (пЙ)var7.get();
            if (var4.canUseRecipe(var1, var5, var8)) {
               var6 = var8.getCraftingResult(var3);
            }
         }

         var4.setInventorySlotContents(0, var6);
         var5.connection.sendPacket(new Тп(var0, 0, var6));
      }
   }

   @Override
   public мЕ transferStackInSlot(М3 var1, int var2) {
      мЕ var3 = мЕ.EMPTY;
      иЛ var4 = (иЛ)this.inventorySlots.get(var2);
      if (var4 != null && var4.getHasStack()) {
         мЕ var5 = var4.getStack();
         var3 = var5.copy();
         if (var2 == 0) {
            this.worldPosCallable.consume((var2x, var3x) -> var5.getItem().onCreated(var5, var2x, var1));
            if (!this.mergeItemStack(var5, 10, 46, true)) {
               return мЕ.EMPTY;
            }

            var4.onSlotChange(var5, var3);
         } else if (var2 >= 10 && var2 < 46) {
            if (!this.mergeItemStack(var5, 1, 10, false)) {
               if (var2 < 37) {
                  if (!this.mergeItemStack(var5, 37, 46, false)) {
                     return мЕ.EMPTY;
                  }
               } else if (!this.mergeItemStack(var5, 10, 37, false)) {
                  return мЕ.EMPTY;
               }
            }
         } else if (!this.mergeItemStack(var5, 10, 46, false)) {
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

         мЕ var6 = var4.onTake(var1, var5);
         if (var2 == 0) {
            var1.dropItem(var6, false);
         }
      }

      return var3;
   }

   @Override
   public void clear() {
      this.craftMatrix.clear();
      this.craftResult.clear();
   }

   @Override
   public boolean canInteractWith(М3 var1) {
      return isWithinUsableDistance(this.worldPosCallable, var1, Рщ.CRAFTING_TABLE);
   }

   @Override
   public АЭ func_241850_m() {
      return АЭ.CRAFTING;
   }

   @Override
   public int getWidth() {
      return this.craftMatrix.getWidth();
   }

   @Override
   public boolean matches(иЙ var1) {
      return var1.matches(this.craftMatrix, this.player.world);
   }

   @Override
   public int getSize() {
      return 10;
   }

   @Override
   public boolean canMergeSlot(мЕ var1, иЛ var2) {
      return var2.inventory != this.craftResult && super.canMergeSlot(var1, var2);
   }

   public эЩ(int var1, ЭЯ var2, бС var3) {
      super(аЭ.CRAFTING, var1);
      this.worldPosCallable = var3;
      this.player = var2.player;
      this.addSlot(new т2(var2.player, this.craftMatrix, this.craftResult, 0, 124, 35));

      for (int var4 = 0; var4 < 3; var4++) {
         for (int var5 = 0; var5 < 3; var5++) {
            this.addSlot(new иЛ(this.craftMatrix, var5 + var4 * 3, 30 + var5 * 18, 17 + var4 * 18));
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

   public эЩ(int var1, ЭЯ var2) {
      this(var1, var2, бС.DUMMY);
   }

   @Override
   public void onContainerClosed(М3 var1) {
      super.onContainerClosed(var1);
      this.worldPosCallable.consume((var2, var3) -> this.clearContainer(var1, var2, this.craftMatrix));
   }

   @Override
   public int getOutputSlot() {
      return 0;
   }

   @Override
   public void onCraftMatrixChanged(ЬЕ var1) {
      this.worldPosCallable.consume((var1x, var2) -> updateCraftingResult(this.windowId, var1x, this.player, this.craftMatrix, this.craftResult));
   }

   @Override
   public void fillStackedContents(Ж7 var1) {
      this.craftMatrix.fillStackedContents(var1);
   }
}
