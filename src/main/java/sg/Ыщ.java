package sg;

public class Ыщ implements Вя {
   int compressionThreshold;

   public void processPacket(е1 var1) {
      var1.handleEnableCompression(this);
   }

   @Override
   public void readPacketData(6д var1) {
      this.compressionThreshold = var1.readVarInt();
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeVarInt(this.compressionThreshold);
   }

   public Ыщ(int var1) {
      this.compressionThreshold = var1;
   }

   public Ыщ() {
   }

   public int getCompressionThreshold() {
      return this.compressionThreshold;
   }
}
