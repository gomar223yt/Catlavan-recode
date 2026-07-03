package sg;

public class 59 implements Вя {
   щЖ reason;

   public _9/* $VF was: 59*/() {
   }

   public _9/* $VF was: 59*/(щЖ var1) {
      this.reason = var1;
   }

   public щЖ getReason() {
      return this.reason;
   }

   @Override
   public void readPacketData(6д var1) {
      this.reason = var1.readTextComponent();
   }

   public void processPacket(8_ var1) {
      var1.handleDisconnect(this);
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeTextComponent(this.reason);
   }
}
