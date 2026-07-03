package sg;

import java.util.List;

public class 5П implements Вя {
   List itemStacks;
   int windowId;

   public List getItemStacks() {
      return this.itemStacks;
   }

   public _П/* $VF was: 5П*/(int var1, нп var2) {
      this.windowId = var1;
      this.itemStacks = нп.withSize(var2.size(), мЕ.EMPTY);

      for (int var3 = 0; var3 < this.itemStacks.size(); var3++) {
         this.itemStacks.set(var3, ((мЕ)var2.get(var3)).copy());
      }
   }

   public void processPacket(8_ var1) {
      var1.handleWindowItems(this);
   }

   public _П/* $VF was: 5П*/() {
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeByte(this.windowId);
      var1.writeShort(this.itemStacks.size());

      for (мЕ var3 : this.itemStacks) {
         var1.writeItemStack(var3);
      }
   }

   public int getWindowId() {
      return this.windowId;
   }

   @Override
   public void readPacketData(6д var1) {
      this.windowId = var1.readUnsignedByte();
      short var2 = var1.readShort();
      this.itemStacks = нп.withSize(var2, мЕ.EMPTY);

      for (int var3 = 0; var3 < var2; var3++) {
         this.itemStacks.set(var3, var1.readItemStack());
      }
   }
}
