package sg;

public class Ч0 implements Вя {
   int breakerId;
   цМ position;
   int progress;

   @Override
   public void writePacketData(6д var1) {
      var1.writeVarInt(this.breakerId);
      var1.writeBlockPos(this.position);
      var1.writeByte(this.progress);
   }

   public int getBreakerId() {
      return this.breakerId;
   }

   public int getProgress() {
      return this.progress;
   }

   public Ч0() {
   }

   public Ч0(int var1, цМ var2, int var3) {
      this.breakerId = var1;
      this.position = var2;
      this.progress = var3;
   }

   public цМ getPosition() {
      return this.position;
   }

   public void processPacket(8_ var1) {
      var1.handleBlockBreakAnim(this);
   }

   @Override
   public void readPacketData(6д var1) {
      this.breakerId = var1.readVarInt();
      this.position = var1.readBlockPos();
      this.progress = var1.readUnsignedByte();
   }
}
