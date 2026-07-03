package sg;

public class т2 extends иЛ {
   int amountCrafted;
   М3 player;
   ЬЕ inventory;
   ат craftMatrix;

   @Override
   protected void onSwapCraft(int var1) {
      this.amountCrafted += var1;
   }

   @Override
   protected void onCrafting(мЕ var1) {
      if (this.amountCrafted > 0) {
         var1.onCrafting(this.player.world, this.player, this.amountCrafted);
      }

      if (this.inventory instanceof Ми) {
         ((Ми)this.inventory).onCrafting(this.player);
      }

      this.amountCrafted = 0;
   }

   @Override
   public мЕ decrStackSize(int var1) {
      if (this.getHasStack()) {
         this.amountCrafted = this.amountCrafted + Math.min(var1, this.getStack().getCount());
      }

      return super.decrStackSize(var1);
   }

   @Override
   protected void onCrafting(мЕ var1, int var2) {
      this.amountCrafted += var2;
      this.onCrafting(var1);
   }

   public т2(М3 var1, ат var2, ЬЕ var3, int var4, int var5, int var6) {
      super(var3, var4, var5, var6);
      this.player = var1;
      this.craftMatrix = var2;
   }

   @Override
   public boolean isItemValid(мЕ var1) {
      return false;
   }

   @Override
   public мЕ onTake(М3 var1, мЕ var2) {
      this.onCrafting(var2);
      нп var3 = var1.world.getRecipeManager().getRecipeNonNull(lГ.CRAFTING, this.craftMatrix, var1.world);

      for (int var4 = 0; var4 < var3.size(); var4++) {
         мЕ var5 = this.craftMatrix.getStackInSlot(var4);
         мЕ var6 = (мЕ)var3.get(var4);
         if (!var5.isEmpty()) {
            this.craftMatrix.decrStackSize(var4, 1);
            var5 = this.craftMatrix.getStackInSlot(var4);
         }

         if (!var6.isEmpty()) {
            if (var5.isEmpty()) {
               this.craftMatrix.setInventorySlotContents(var4, var6);
            } else if (мЕ.areItemsEqual(var5, var6) && мЕ.areItemStackTagsEqual(var5, var6)) {
               var6.grow(var5.getCount());
               this.craftMatrix.setInventorySlotContents(var4, var6);
            } else if (!this.player.inventory.addItemStackToInventory(var6)) {
               this.player.dropItem(var6, false);
            }
         }
      }

      return var2;
   }
}
