package sg;

public class Ас implements Вя {
   int windowId;

   public Ас(int var1) {
      windowId = var1;
   }

   public void processPacket(必к var1) {
      var1.processCloseWindow(this);
   }

   public Ас() {
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeByte(windowId);
   }

   @Override
   public void readPacketData(6д var1) {
      windowId = var1.readByte();
   }
}
