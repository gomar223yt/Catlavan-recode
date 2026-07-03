package sg;

public class 3ф implements Вя {
   long id;

   public _ф/* $VF was: 3ф*/(long var1) {
      this.id = var1;
   }

   public _ф/* $VF was: 3ф*/() {
   }

   @Override
   public void readPacketData(6д var1) {
      this.id = var1.readLong();
   }

   public long getId() {
      return this.id;
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeLong(this.id);
   }

   public void processPacket(8_ var1) {
      var1.handleKeepAlive(this);
   }
}
