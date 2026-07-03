package sg;

public class Iь implements Вя {
   int entityId;
   int vehicleEntityId;

   @Override
   public void readPacketData(6д var1) {
      this.entityId = var1.readInt();
      this.vehicleEntityId = var1.readInt();
   }

   public Iь() {
   }

   public int getEntityId() {
      return this.entityId;
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeInt(this.entityId);
      var1.writeInt(this.vehicleEntityId);
   }

   public Iь(ЪЮ var1, ЪЮ var2) {
      this.entityId = var1.getEntityId();
      this.vehicleEntityId = var2 != null ? var2.getEntityId() : 0;
   }

   public int getVehicleEntityId() {
      return this.vehicleEntityId;
   }

   public void processPacket(8_ var1) {
      var1.handleEntityAttach(this);
   }
}
