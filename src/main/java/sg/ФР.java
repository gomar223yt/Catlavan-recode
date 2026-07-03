package sg;

public class ФР implements Вя {
   int transactionId;
   ЛЛ tag;

   @Override
   public boolean shouldSkipErrors() {
      return true;
   }

   @Override
   public void readPacketData(6д var1) {
      this.transactionId = var1.readVarInt();
      this.tag = var1.readCompoundTag();
   }

   public ФР(int var1, ЛЛ var2) {
      this.transactionId = var1;
      this.tag = var2;
   }

   public ЛЛ getTag() {
      return this.tag;
   }

   public void processPacket(8_ var1) {
      var1.handleNBTQueryResponse(this);
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeVarInt(this.transactionId);
      var1.writeCompoundTag(this.tag);
   }

   public ФР() {
   }

   public int getTransactionId() {
      return this.transactionId;
   }
}
