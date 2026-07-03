package sg;

public class ух implements Вя {
   long clientTime;

   @Override
   public void readPacketData(6д var1) {
      this.clientTime = var1.readLong();
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeLong(this.clientTime);
   }

   public long getClientTime() {
      return this.clientTime;
   }

   public void processPacket(н6 var1) {
      var1.processPing(this);
   }

   public ух() {
   }

   public ух(long var1) {
      this.clientTime = var1;
   }
}
