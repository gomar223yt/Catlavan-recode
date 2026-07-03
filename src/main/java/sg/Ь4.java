package sg;

public class Ь4 implements Вя {
   byte logicOpcode;
   int entityId;

   public byte getOpCode() {
      return this.logicOpcode;
   }

   public void processPacket(8_ var1) {
      var1.handleEntityStatus(this);
   }

   public Ь4() {
   }

   public ЪЮ getEntity(Вг var1) {
      return var1.getEntityByID(this.entityId);
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeInt(this.entityId);
      var1.writeByte(this.logicOpcode);
   }

   public Ь4(ЪЮ var1, byte var2) {
      this.entityId = var1.getEntityId();
      this.logicOpcode = var2;
   }

   @Override
   public void readPacketData(6д var1) {
      this.entityId = var1.readInt();
      this.logicOpcode = var1.readByte();
   }
}
