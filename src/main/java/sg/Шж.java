package sg;

public class Шж implements Вя {
   int heldItemHotbarIndex;

   @Override
   public void writePacketData(6д var1) {
      var1.writeByte(this.heldItemHotbarIndex);
   }

   public Шж() {
   }

   public void processPacket(8_ var1) {
      var1.handleHeldItemChange(this);
   }

   @Override
   public void readPacketData(6д var1) {
      this.heldItemHotbarIndex = var1.readByte();
   }

   public int getHeldItemHotbarIndex() {
      return this.heldItemHotbarIndex;
   }

   public Шж(int var1) {
      this.heldItemHotbarIndex = var1;
   }
}
