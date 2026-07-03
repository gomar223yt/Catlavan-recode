package sg;

public class кС implements Вя {
   з4 status;

   public кС() {
   }

   public кС(з4 var1) {
      this.status = var1;
   }

   public з4 getStatus() {
      return this.status;
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeEnumValue(this.status);
   }

   @Override
   public void readPacketData(6д var1) {
      this.status = (з4)var1.readEnumValue(з4.class);
   }

   public void processPacket(必к var1) {
      var1.processClientStatus(this);
   }
}
