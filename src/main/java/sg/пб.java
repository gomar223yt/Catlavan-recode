package sg;

public class пб implements Вя {
   int windowId;
   short uid;
   boolean accepted;

   public пб(int var1, short var2, boolean var3) {
      windowId = var1;
      this.uid = var2;
      this.accepted = var3;
   }

   public void processPacket(必к var1) {
      var1.processConfirmTransaction(this);
   }

   public short getUid() {
      return this.uid;
   }

   public пб() {
   }

   public int getWindowId() {
      return windowId;
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeByte(windowId);
      var1.writeShort(this.uid);
      var1.writeByte(this.accepted ? 1 : 0);
   }

   @Override
   public void readPacketData(6д var1) {
      windowId = var1.readByte();
      this.uid = var1.readShort();
      this.accepted = var1.readByte() != 0;
   }
}
