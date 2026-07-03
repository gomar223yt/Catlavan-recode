package sg;

public class о6 implements Вя {
   int windowId;

   public о6() {
   }

   public о6(int var1) {
      this.windowId = var1;
   }

   public void processPacket(8_ var1) {
      var1.handleCloseWindow(this);
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeByte(this.windowId);
   }

   @Override
   public void readPacketData(6д var1) {
      this.windowId = var1.readUnsignedByte();
   }
}
