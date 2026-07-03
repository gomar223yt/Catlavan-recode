package sg;

public class ЕП implements Вя {
   ф hand;

   public ф getHand() {
      return this.hand;
   }

   public void processPacket(8_ var1) {
      var1.handleOpenBookPacket(this);
   }

   public ЕП() {
   }

   public ЕП(ф var1) {
      this.hand = var1;
   }

   @Override
   public void readPacketData(6д var1) {
      this.hand = (ф)var1.readEnumValue(ф.class);
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeEnumValue(this.hand);
   }
}
