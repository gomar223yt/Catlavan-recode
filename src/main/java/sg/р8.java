package sg;

public class р8 implements Вя {
   яl field_218774_a;

   @Override
   public void writePacketData(6д var1) {
      var1.writeByte(this.field_218774_a.getId());
   }

   @Override
   public void readPacketData(6д var1) {
      this.field_218774_a = яl.byId(var1.readUnsignedByte());
   }

   public void processPacket(必к var1) {
      var1.func_217263_a(this);
   }

   public яl func_218773_b() {
      return this.field_218774_a;
   }

   public р8(яl var1) {
      this.field_218774_a = var1;
   }

   public р8() {
   }
}
