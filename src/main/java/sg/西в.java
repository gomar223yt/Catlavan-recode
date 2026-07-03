package sg;

public class 西в implements Вя {
   int transactionId;
   String command;

   public 西в(int var1, String var2) {
      this.transactionId = var1;
      this.command = var2;
   }

   @Override
   public void readPacketData(6д var1) {
      this.transactionId = var1.readVarInt();
      this.command = var1.readString(32500);
   }

   public String getCommand() {
      return this.command;
   }

   public 西в() {
   }

   public void processPacket(必к var1) {
      var1.processTabComplete(this);
   }

   public int getTransactionId() {
      return this.transactionId;
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeVarInt(this.transactionId);
      var1.writeString(this.command, 32500);
   }
}
