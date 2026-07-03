package sg;

public class дн implements Вя {
   int transactionId;
   цМ pos;

   @Override
   public void writePacketData(6д var1) {
      var1.writeVarInt(this.transactionId);
      var1.writeBlockPos(this.pos);
   }

   public int getTransactionId() {
      return this.transactionId;
   }

   public дн(int var1, цМ var2) {
      this.transactionId = var1;
      this.pos = var2;
   }

   public дн() {
   }

   @Override
   public void readPacketData(6д var1) {
      this.transactionId = var1.readVarInt();
      this.pos = var1.readBlockPos();
   }

   public void processPacket(必к var1) {
      var1.processNBTQueryBlockEntity(this);
   }

   public цМ getPosition() {
      return this.pos;
   }
}
