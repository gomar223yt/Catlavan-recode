package sg;

public class о西 implements Вя {
   int entityId;
   int transactionId;

   public о西() {
   }

   public int getEntityId() {
      return this.entityId;
   }

   public о西(int var1, int var2) {
      this.transactionId = var1;
      this.entityId = var2;
   }

   public int getTransactionId() {
      return this.transactionId;
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeVarInt(this.transactionId);
      var1.writeVarInt(this.entityId);
   }

   public void processPacket(必к var1) {
      var1.processNBTQueryEntity(this);
   }

   @Override
   public void readPacketData(6д var1) {
      this.transactionId = var1.readVarInt();
      this.entityId = var1.readVarInt();
   }
}
