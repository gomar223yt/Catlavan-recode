package sg;

public class Тп implements Вя {
   int slot;
   int windowId;
   мЕ item = мЕ.EMPTY;

   public int getSlot() {
      return this.slot;
   }

   @Override
   public void readPacketData(6д var1) {
      this.windowId = var1.readByte();
      this.slot = var1.readShort();
      this.item = var1.readItemStack();
   }

   public Тп(int var1, int var2, мЕ var3) {
      this.windowId = var1;
      this.slot = var2;
      this.item = var3.copy();
   }

   public мЕ getStack() {
      return this.item;
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeByte(this.windowId);
      var1.writeShort(this.slot);
      var1.writeItemStack(this.item);
   }

   public Тп() {
   }

   public int getWindowId() {
      return this.windowId;
   }

   public void processPacket(8_ var1) {
      var1.handleSetSlot(this);
   }
}
