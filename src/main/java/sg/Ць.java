package sg;

public class Ць implements Вя {
   int field_218705_a;
   int field_218706_b;
   int field_218707_c;

   public int func_218704_b() {
      return this.field_218705_a;
   }

   public void processPacket(8_ var1) {
      var1.handleOpenHorseWindow(this);
   }

   @Override
   public void readPacketData(6д var1) {
      this.field_218705_a = var1.readUnsignedByte();
      this.field_218706_b = var1.readVarInt();
      this.field_218707_c = var1.readInt();
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeByte(this.field_218705_a);
      var1.writeVarInt(this.field_218706_b);
      var1.writeInt(this.field_218707_c);
   }

   public Ць(int var1, int var2, int var3) {
      this.field_218705_a = var1;
      this.field_218706_b = var2;
      this.field_218707_c = var3;
   }

   public Ць() {
   }

   public int func_218702_c() {
      return this.field_218706_b;
   }

   public int func_218703_d() {
      return this.field_218707_c;
   }
}
