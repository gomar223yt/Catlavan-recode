package sg;

public class 8Е implements Вя {
   int field_218756_a;
   int field_218757_b;

   public int func_218755_b() {
      return this.field_218756_a;
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeVarInt(this.field_218756_a);
      var1.writeVarInt(this.field_218757_b);
   }

   public _Е/* $VF was: 8Е*/() {
   }

   public void processPacket(8_ var1) {
      var1.handleChunkPositionPacket(this);
   }

   public int func_218754_c() {
      return this.field_218757_b;
   }

   @Override
   public void readPacketData(6д var1) {
      this.field_218756_a = var1.readVarInt();
      this.field_218757_b = var1.readVarInt();
   }

   public _Е/* $VF was: 8Е*/(int var1, int var2) {
      this.field_218756_a = var1;
      this.field_218757_b = var2;
   }
}
