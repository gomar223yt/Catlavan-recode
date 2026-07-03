package sg;

public class ъй implements Вя {
   ф hand;

   public ъй(ф var1) {
      this.hand = var1;
   }

   public ф getHand() {
      return this.hand;
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeEnumValue(this.hand);
   }

   public void processPacket(必к var1) {
      var1.processTryUseItem(this);
   }

   public ъй() {
   }

   @Override
   public void readPacketData(6д var1) {
      this.hand = (ф)var1.readEnumValue(ф.class);
   }
}
