package sg;

public class 4Г implements Вя {
   щЖ reason;

   public _Г/* $VF was: 4Г*/() {
   }

   public щЖ getReason() {
      return this.reason;
   }

   @Override
   public void readPacketData(6д var1) {
      this.reason = щЖ$西.getComponentFromJsonLenient(var1.readString(262144));
   }

   public _Г/* $VF was: 4Г*/(щЖ var1) {
      this.reason = var1;
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeTextComponent(this.reason);
   }

   public void processPacket(е1 var1) {
      var1.handleDisconnect(this);
   }
}
