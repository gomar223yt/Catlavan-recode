package sg;

public class чЛ implements Вя {
   int slotId;

   @Override
   public void writePacketData(6д var1) {
      var1.writeShort(this.slotId);
   }

   public void processPacket(必к var1) {
      var1.processHeldItemChange(this);
   }

   @Override
   public void readPacketData(6д var1) {
      this.slotId = var1.readShort();
   }

   public чЛ(int var1) {
      this.slotId = var1;
   }

   public int getSlotId() {
      return this.slotId;
   }

   public чЛ() {
   }
}
