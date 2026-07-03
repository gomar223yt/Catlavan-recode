package sg;

public class ЭГ implements Вя {
   ф hand;

   public void processPacket(必к var1) {
      var1.handleAnimation(this);
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeEnumValue(this.hand);
   }

   public ф getHand() {
      return this.hand;
   }

   public ЭГ() {
   }

   @Override
   public void readPacketData(6д var1) {
      this.hand = (ф)var1.readEnumValue(ф.class);
   }

   public ЭГ(ф var1) {
      this.hand = var1;
   }
}
