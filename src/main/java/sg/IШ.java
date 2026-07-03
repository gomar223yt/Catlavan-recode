package sg;

public class IШ implements Вя {
   int entityId;

   public IШ(ЪЮ var1) {
      this.entityId = var1.getEntityId();
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeVarInt(this.entityId);
   }

   public ЪЮ getEntity(Вг var1) {
      return var1.getEntityByID(this.entityId);
   }

   public void processPacket(8_ var1) {
      var1.handleCamera(this);
   }

   public IШ() {
   }

   @Override
   public void readPacketData(6д var1) {
      this.entityId = var1.readVarInt();
   }
}
