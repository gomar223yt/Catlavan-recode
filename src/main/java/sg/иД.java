package sg;

public class иД implements Вя {
   int windowId;
   int button;

   @Override
   public void readPacketData(6д var1) {
      this.windowId = var1.readByte();
      this.button = var1.readByte();
   }

   public int getButton() {
      return this.button;
   }

   public иД() {
   }

   public void processPacket(必к var1) {
      var1.processEnchantItem(this);
   }

   public иД(int var1, int var2) {
      this.windowId = var1;
      this.button = var2;
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeByte(this.windowId);
      var1.writeByte(this.button);
   }

   public int getWindowId() {
      return this.windowId;
   }
}
