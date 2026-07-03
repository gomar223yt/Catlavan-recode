package sg;

public class ТМ implements Вя {
   цМ blockPosition;
   int pitch;
   int instrument;
   Лм block;

   public цМ getBlockPosition() {
      return this.blockPosition;
   }

   public ТМ() {
   }

   public int getData2() {
      return this.pitch;
   }

   public int getData1() {
      return this.instrument;
   }

   public Лм getBlockType() {
      return this.block;
   }

   @Override
   public void readPacketData(6д var1) {
      this.blockPosition = var1.readBlockPos();
      this.instrument = var1.readUnsignedByte();
      this.pitch = var1.readUnsignedByte();
      this.block = (Лм)2У.BLOCK.getByValue(var1.readVarInt());
   }

   public ТМ(цМ var1, Лм var2, int var3, int var4) {
      this.blockPosition = var1;
      this.block = var2;
      this.instrument = var3;
      this.pitch = var4;
   }

   public void processPacket(8_ var1) {
      var1.handleBlockAction(this);
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeBlockPos(this.blockPosition);
      var1.writeByte(this.instrument);
      var1.writeByte(this.pitch);
      var1.writeVarInt(2У.BLOCK.getId(this.block));
   }
}
