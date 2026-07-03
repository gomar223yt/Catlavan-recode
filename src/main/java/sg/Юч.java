package sg;

public class Юч implements Вя {
   int entityId;
   byte yaw;

   @Override
   public void writePacketData(6д var1) {
      var1.writeVarInt(this.entityId);
      var1.writeByte(this.yaw);
   }

   @Override
   public void readPacketData(6д var1) {
      this.entityId = var1.readVarInt();
      this.yaw = var1.readByte();
   }

   public void processPacket(8_ var1) {
      var1.handleEntityHeadLook(this);
   }

   public Юч() {
   }

   public byte getYaw() {
      return this.yaw;
   }

   public Юч(ЪЮ var1, byte var2) {
      this.entityId = var1.getEntityId();
      this.yaw = var2;
   }

   public ЪЮ getEntity(Вг var1) {
      return var1.getEntityByID(this.entityId);
   }
}
