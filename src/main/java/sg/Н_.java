package sg;

public class Н_ implements Вя {
   boolean field_218777_a;

   public Н_(boolean var1) {
      this.field_218777_a = var1;
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeBoolean(this.field_218777_a);
   }

   public void processPacket(必к var1) {
      var1.func_217261_a(this);
   }

   @Override
   public void readPacketData(6д var1) {
      this.field_218777_a = var1.readBoolean();
   }

   public Н_() {
   }

   public boolean func_218776_b() {
      return this.field_218777_a;
   }
}
