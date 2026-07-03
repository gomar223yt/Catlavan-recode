package sg;

import java.util.List;

public abstract class Лг extends О4 implements аЭ$西 {
   lГ recipeType;
   АЭ field_242384_g;
   ЬЕ furnaceInventory;
   Ы0 furnaceData;
   Вг world;
   List inventorySlots;

   protected Лг(аЭ var1, lГ var2, АЭ var3, int var4, ЭЯ var5) {
      this(var1, var2, var3, var4, var5, new ыO(3), new ъъ(4));
   }

   protected Лг(аЭ var1, lГ var2, АЭ var3, int var4, ЭЯ var5, ЬЕ var6, Ы0 var7) {
      super(var1, var4);
      this.recipeType = var2;
      this.field_242384_g = var3;
      assertInventorySize(var6, 3);
      assertIntArraySize(var7, 4);
      this.furnaceInventory = var6;
      this.furnaceData = var7;
      this.world = var5.player.world;
      this.addSlot(new иЛ(var6, 0, 56, 17));
      this.addSlot(new _с(this, var6, 1, 56, 53));
      this.addSlot(new щл(var5.player, var6, 2, 116, 35));

      for (int var8 = 0; var8 < 3; var8++) {
         for (int var9 = 0; var9 < 9; var9++) {
            this.addSlot(new иЛ(var5, var9 + var8 * 9 + 9, 8 + var9 * 18, 84 + var8 * 18));
         }
      }

      for (int var10 = 0; var10 < 9; var10++) {
         this.addSlot(new иЛ(var5, var10, 8 + var10 * 18, 142));
      }

      this.trackIntArray(var7);
   }

   protected boolean isFuel(мЕ var1) {
      return 9Й.isFuel(var1);
   }

   public int getCookProgressionScaled() {
      int var1 = this.furnaceData.get(2);
      int var2 = this.furnaceData.get(3);
      return var2 != 0 && var1 != 0 ? var1 * 24 / var2 : 0;
   }

   @Override
   public boolean canInteractWith(М3 var1) {
      return this.furnaceInventory.isUsableByPlayer(var1);
   }

   protected boolean hasRecipe(мЕ var1) {
      return this.world.getRecipeManager().getRecipe(this.recipeType, new ыO(var1), this.world).isPresent();
   }

   @Override
   public int getWidth() {
      return 1;
   }

   public int getBurnLeftScaled() {
      int var1 = this.furnaceData.get(1);
      if (var1 == 0) {
         var1 = 200;
      }

      return this.furnaceData.get(0) * 13 / var1;
   }

   @Override
   public int getHeight() {
      return 1;
   }

   @Override
   public void fillStackedContents(Ж7 var1) {
      if (this.furnaceInventory instanceof 0Г) {
         ((0Г)this.furnaceInventory).fillStackedContents(var1);
      }
   }

   @Override
   public boolean matches(иЙ var1) {
      return var1.matches(this.furnaceInventory, this.world);
   }

   @Override
   public int getSize() {
      return 3;
   }

   @Override
   public int getOutputSlot() {
      return 2;
   }

   @Override
   public void func_217056_a(boolean var1, иЙ var2, ГЕ var3) {
      new йТ(this).place(var3, var2, var1);
   }

   @Override
   public АЭ func_241850_m() {
      return this.field_242384_g;
   }

   public boolean isBurning() {
      return this.furnaceData.get(0) > 0;
   }

   @Override
   public void clear() {
      this.furnaceInventory.clear();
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
         } else if (var2 != 1 && var2 != 0) {
            if (this.hasRecipe(var5)) {
               if (!this.mergeItemStack(var5, 0, 1, false)) {
                  return мЕ.EMPTY;
               }
            } else if (this.isFuel(var5)) {
               if (!this.mergeItemStack(var5, 1, 2, false)) {
                  return мЕ.EMPTY;
               }
            } else if (var2 >= 3 && var2 < 30) {
               if (!this.mergeItemStack(var5, 30, 39, false)) {
                  return мЕ.EMPTY;
               }
            } else if (var2 >= 30 && var2 < 39 && !this.mergeItemStack(var5, 3, 30, false)) {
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
}
