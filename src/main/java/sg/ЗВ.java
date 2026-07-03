package sg;

import java.util.List;

public class ЗВ extends О4 implements Runnable {
   ат craftMatrix = new ат(this, 2, 2);
   гO craftResult = new гO();
   boolean isLocalWorld;
   М3 player;
   static м2[] VALID_EQUIPMENT_SLOTS;
   List inventorySlots;
   int windowId;
   до LOCATION_BLOCKS_TEXTURE;
   до EMPTY_ARMOR_SLOT_HELMET;
   до EMPTY_ARMOR_SLOT_CHESTPLATE;
   до EMPTY_ARMOR_SLOT_LEGGINGS;
   до EMPTY_ARMOR_SLOT_BOOTS;
   до EMPTY_ARMOR_SLOT_SHIELD;
   до[] ARMOR_SLOT_TEXTURES;

   public ЗВ(ЭЯ var1, boolean var2, М3 var3) {
      super((аЭ)null, 0);
      this.isLocalWorld = var2;
      this.player = var3;
      this.addSlot(new т2(var1.player, this.craftMatrix, this.craftResult, 0, 154, 28));

      for (int var4 = 0; var4 < 2; var4++) {
         for (int var5 = 0; var5 < 2; var5++) {
            this.addSlot(new иЛ(this.craftMatrix, var5 + var4 * 2, 98 + var5 * 18, 18 + var4 * 18));
         }
      }

      for (int var6 = 0; var6 < 4; var6++) {
         м2 var9 = VALID_EQUIPMENT_SLOTS[var6];
         this.addSlot(new ЗВ$西(this, var1, 39 - var6, 8, 8 + var6 * 18, var9));
      }

      for (int var7 = 0; var7 < 3; var7++) {
         for (int var10 = 0; var10 < 9; var10++) {
            this.addSlot(new иЛ(var1, var10 + (var7 + 1) * 9, 8 + var10 * 18, 84 + var7 * 18));
         }
      }

      for (int var8 = 0; var8 < 9; var8++) {
         this.addSlot(new иЛ(var1, var8, 8 + var8 * 18, 142));
      }

      this.addSlot(new ЗВ$ф(this, var1, 40, 77, 62));
   }

   @Override
   public boolean canInteractWith(М3 var1) {
      return true;
   }

   @Override
   public int getHeight() {
      return this.craftMatrix.getHeight();
   }

   @Override
   public АЭ func_241850_m() {
      return АЭ.CRAFTING;
   }

   public ат func_234641_j_() {
      return this.craftMatrix;
   }

   @Override
   public мЕ transferStackInSlot(М3 var1, int var2) {
      мЕ var3 = мЕ.EMPTY;
      иЛ var4 = (иЛ)this.inventorySlots.get(var2);
      if (var4 != null && var4.getHasStack()) {
         мЕ var5 = var4.getStack();
         var3 = var5.copy();
         м2 var6 = 0Ф.getSlotForItemStack(var3);
         if (var2 == 0) {
            if (!this.mergeItemStack(var5, 9, 45, true)) {
               return мЕ.EMPTY;
            }

            var4.onSlotChange(var5, var3);
         } else if (var2 >= 1 && var2 < 5) {
            if (!this.mergeItemStack(var5, 9, 45, false)) {
               return мЕ.EMPTY;
            }
         } else if (var2 >= 5 && var2 < 9) {
            if (!this.mergeItemStack(var5, 9, 45, false)) {
               return мЕ.EMPTY;
            }
         } else if (var6.getSlotType() == 衣4.ARMOR && !((иЛ)this.inventorySlots.get(8 - var6.getIndex())).getHasStack()) {
            int var7 = 8 - var6.getIndex();
            if (!this.mergeItemStack(var5, var7, var7 + 1, false)) {
               return мЕ.EMPTY;
            }
         } else if (var6 == м2.OFFHAND && !((иЛ)this.inventorySlots.get(45)).getHasStack()) {
            if (!this.mergeItemStack(var5, 45, 46, false)) {
               return мЕ.EMPTY;
            }
         } else if (var2 >= 9 && var2 < 36) {
            if (!this.mergeItemStack(var5, 36, 45, false)) {
               return мЕ.EMPTY;
            }
         } else if (var2 >= 36 && var2 < 45) {
            if (!this.mergeItemStack(var5, 9, 36, false)) {
               return мЕ.EMPTY;
            }
         } else if (!this.mergeItemStack(var5, 9, 45, false)) {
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

         мЕ var8 = var4.onTake(var1, var5);
         if (var2 == 0) {
            var1.dropItem(var8, false);
         }
      }

      return var3;
   }

   @Override
   public boolean matches(иЙ var1) {
      return var1.matches(this.craftMatrix, this.player.world);
   }

   @Override
   public void fillStackedContents(Ж7 var1) {
      this.craftMatrix.fillStackedContents(var1);
   }

   @Override
   public int getSize() {
      return 5;
   }

   @Override
   public int getWidth() {
      return this.craftMatrix.getWidth();
   }

   @Override
   public void clear() {
      this.craftResult.clear();
      this.craftMatrix.clear();
   }

   @Override
   public void onContainerClosed(М3 var1) {
      super.onContainerClosed(var1);
      this.craftResult.clear();
      if (!var1.world.isRemote) {
         this.clearContainer(var1, var1.world, this.craftMatrix);
      }
   }

   @Override
   public void onCraftMatrixChanged(ЬЕ var1) {
      эЩ.updateCraftingResult(this.windowId, this.player.world, this.player, this.craftMatrix, this.craftResult);
   }

   @Override
   public boolean canMergeSlot(мЕ var1, иЛ var2) {
      return var2.inventory != this.craftResult && super.canMergeSlot(var1, var2);
   }

   @Override
   public int getOutputSlot() {
      return 0;
   }

   public static void 必х() {
      LOCATION_BLOCKS_TEXTURE = new до("textures/atlas/blocks.png");
      EMPTY_ARMOR_SLOT_HELMET = new до("item/empty_armor_slot_helmet");
      EMPTY_ARMOR_SLOT_CHESTPLATE = new до("item/empty_armor_slot_chestplate");
      EMPTY_ARMOR_SLOT_LEGGINGS = new до("item/empty_armor_slot_leggings");
      EMPTY_ARMOR_SLOT_BOOTS = new до("item/empty_armor_slot_boots");
      EMPTY_ARMOR_SLOT_SHIELD = new до("item/empty_armor_slot_shield");
      ARMOR_SLOT_TEXTURES = new до[]{EMPTY_ARMOR_SLOT_BOOTS, EMPTY_ARMOR_SLOT_LEGGINGS, EMPTY_ARMOR_SLOT_CHESTPLATE, EMPTY_ARMOR_SLOT_HELMET};
      VALID_EQUIPMENT_SLOTS = new м2[]{м2.HEAD, м2.CHEST, м2.LEGS, м2.FEET};
   }
}
