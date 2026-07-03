package sg;

public class яТ implements Вя {
   Въ action;

   public яТ() {
   }

   public void processPacket(必к var1) {
      var1.handleResourcePackStatus(this);
   }

   public яТ(Въ var1) {
      this.action = var1;
   }

   @Override
   public void readPacketData(6д var1) {
      this.action = (Въ)var1.readEnumValue(Въ.class);
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeEnumValue(this.action);
   }
}
