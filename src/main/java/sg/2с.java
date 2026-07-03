package sg;

public class 2с implements Вя {
   long clientTime;

   @Override
   public void writePacketData(6д var1) {
      var1.writeLong(this.clientTime);
   }

   public void processPacket(Ла var1) {
      var1.handlePong(this);
   }

   @Override
   public void readPacketData(6д var1) {
      this.clientTime = var1.readLong();
   }

   public _с/* $VF was: 2с*/(long var1) {
      this.clientTime = var1;
   }

   public _с/* $VF was: 2с*/() {
   }
}
