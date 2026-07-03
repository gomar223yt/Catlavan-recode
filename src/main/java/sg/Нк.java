package sg;

public class Нк implements Вя {
   int entityId;
   int type;

   @Override
   public void writePacketData(6д var1) {
      var1.writeVarInt(this.entityId);
      var1.writeByte(this.type);
   }

   public int getEntityID() {
      return this.entityId;
   }

   public int getAnimationType() {
      return this.type;
   }

   public Нк() {
   }

   public Нк(ЪЮ var1, int var2) {
      this.entityId = var1.getEntityId();
      this.type = var2;
   }

   @Override
   public void readPacketData(6д var1) {
      this.entityId = var1.readVarInt();
      this.type = var1.readUnsignedByte();
   }

   public void processPacket(8_ var1) {
      var1.handleAnimation(this);
   }
}
