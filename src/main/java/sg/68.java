package sg;

public class 68 implements Вя {
   long key;

   public void processPacket(必к var1) {
      var1.processKeepAlive(this);
   }

   public _8/* $VF was: 68*/() {
   }

   @Override
   public void readPacketData(6д var1) {
      this.key = var1.readLong();
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeLong(this.key);
   }

   public _8/* $VF was: 68*/(long var1) {
      this.key = var1;
   }

   public long getKey() {
      return this.key;
   }
}
