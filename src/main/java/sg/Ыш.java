package sg;

public class Ыш extends КУ implements аЭ$西 {
   public Ыш(int var1, ЬЕ var2, Ы0 var3) {
      super(аЭ.LECTERN, var1);
      assertInventorySize(var2, 1);
      assertIntArraySize(var3, 1);
      this.lecternInventory = var2;
      this.field_217019_d = var3;
      this.addSlot(new э8(this, var2, 0, 0, 0));
      this.trackIntArray(var3);
   }

   public int getPage() {
      return this.field_217019_d.get(0);
   }

   @Override
   public boolean canInteractWith(М3 var1) {
      return this.lecternInventory.isUsableByPlayer(var1);
   }

   @Override
   public void updateProgressBar(int var1, int var2) {
      super.updateProgressBar(var1, var2);
      this.detectAndSendChanges();
   }

   @Override
   public boolean enchantItem(М3 var1, int var2) {
      if (var2 >= 100) {
         int var6 = var2 - 100;
         this.updateProgressBar(0, var6);
         return true;
      } else {
         switch (var2) {
            case 1:
               int var3 = this.field_217019_d.get(0);
               this.updateProgressBar(0, var3 - 1);
               return true;
            case 2:
               int var4 = this.field_217019_d.get(0);
               this.updateProgressBar(0, var4 + 1);
               return true;
            case 3:
               if (!var1.isAllowEdit()) {
                  return false;
               }

               мЕ var5 = this.lecternInventory.removeStackFromSlot(0);
               this.lecternInventory.markDirty();
               if (!var1.inventory.addItemStackToInventory(var5)) {
                  var1.dropItem(var5, false);
               }

               return true;
            default:
               return false;
         }
      }
   }

   public мЕ getBook() {
      return this.lecternInventory.getStackInSlot(0);
   }

   public Ыш(int var1) {
      this(var1, new ыO(1), new ъъ(1));
   }
}
