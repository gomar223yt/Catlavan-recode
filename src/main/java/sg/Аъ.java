package sg;

public class Аъ implements Вя {
   int windowId;
   int property;
   int value;

   public Аъ(int var1, int var2, int var3) {
      this.windowId = var1;
      this.property = var2;
      this.value = var3;
   }

   public int getWindowId() {
      return this.windowId;
   }

   public int getValue() {
      return this.value;
   }

   public Аъ() {
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeByte(this.windowId);
      var1.writeShort(this.property);
      var1.writeShort(this.value);
   }

   public int getProperty() {
      return this.property;
   }

   public void processPacket(8_ var1) {
      var1.handleWindowProperty(this);
   }

   @Override
   public void readPacketData(6д var1) {
      this.windowId = var1.readUnsignedByte();
      this.property = var1.readShort();
      this.value = var1.readShort();
   }
}
