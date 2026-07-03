package sg;

public class тт implements Вя {
   int windowId;
   short actionNumber;
   boolean accepted;

   public int getWindowId() {
      return this.windowId;
   }

   public short getActionNumber() {
      return this.actionNumber;
   }

   public void processPacket(8_ var1) {
      var1.handleConfirmTransaction(this);
   }

   @Override
   public void readPacketData(6д var1) {
      this.windowId = var1.readUnsignedByte();
      this.actionNumber = var1.readShort();
      this.accepted = var1.readBoolean();
   }

   public тт(int var1, short var2, boolean var3) {
      this.windowId = var1;
      this.actionNumber = var2;
      this.accepted = var3;
   }

   public boolean wasAccepted() {
      return this.accepted;
   }

   public тт() {
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeByte(this.windowId);
      var1.writeShort(this.actionNumber);
      var1.writeBoolean(this.accepted);
   }
}
