package sg;

public class Ку implements Вя {
   int telportId;

   @Override
   public void readPacketData(6д var1) {
      this.telportId = var1.readVarInt();
   }

   public Ку() {
   }

   public void processPacket(必к var1) {
      var1.processConfirmTeleport(this);
   }

   public int getTeleportId() {
      return this.telportId;
   }

   public Ку(int var1) {
      this.telportId = var1;
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeVarInt(this.telportId);
   }
}
