package sg;

public class 9Е implements Вя {
   String name;

   public String getName() {
      return this.name;
   }

   public _Е/* $VF was: 9Е*/() {
   }

   @Override
   public void readPacketData(6д var1) {
      this.name = var1.readString(32767);
   }

   public void processPacket(必к var1) {
      var1.processRenameItem(this);
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeString(this.name);
   }

   public _Е/* $VF was: 9Е*/(String var1) {
      this.name = var1;
   }
}
