package sg;

public class ц9 implements Вя {
   int entityId;
   lЭ effectId;

   public ц9(int var1, lЭ var2) {
      this.entityId = var1;
      this.effectId = var2;
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeVarInt(this.entityId);
      var1.writeByte(lЭ.getId(this.effectId));
   }

   public lЭ getPotion() {
      return this.effectId;
   }

   public ц9() {
   }

   @Override
   public void readPacketData(6д var1) {
      this.entityId = var1.readVarInt();
      this.effectId = lЭ.get(var1.readUnsignedByte());
   }

   public ЪЮ getEntity(Вг var1) {
      return var1.getEntityByID(this.entityId);
   }

   public void processPacket(8_ var1) {
      var1.handleRemoveEntityEffect(this);
   }
}
