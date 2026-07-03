package sg;

public class 5Й implements Вя {
   int collectedItemEntityId;
   int collectedQuantity;
   int entityId;

   public _Й/* $VF was: 5Й*/() {
   }

   public int getCollectedItemEntityID() {
      return this.collectedItemEntityId;
   }

   public int getAmount() {
      return this.collectedQuantity;
   }

   public int getEntityID() {
      return this.entityId;
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeVarInt(this.collectedItemEntityId);
      var1.writeVarInt(this.entityId);
      var1.writeVarInt(this.collectedQuantity);
   }

   public _Й/* $VF was: 5Й*/(int var1, int var2, int var3) {
      this.collectedItemEntityId = var1;
      this.entityId = var2;
      this.collectedQuantity = var3;
   }

   public void processPacket(8_ var1) {
      var1.handleCollectItem(this);
   }

   @Override
   public void readPacketData(6д var1) {
      this.collectedItemEntityId = var1.readVarInt();
      this.entityId = var1.readVarInt();
      this.collectedQuantity = var1.readVarInt();
   }
}
