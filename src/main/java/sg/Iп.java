package sg;

public class Iп implements Вя {
   int x;
   int z;

   public void processPacket(8_ var1) {
      var1.processChunkUnload(this);
   }

   public int getX() {
      return this.x;
   }

   @Override
   public void readPacketData(6д var1) {
      this.x = var1.readInt();
      this.z = var1.readInt();
   }

   public Iп() {
   }

   public Iп(int var1, int var2) {
      this.x = var1;
      this.z = var2;
   }

   public int getZ() {
      return this.z;
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeInt(this.x);
      var1.writeInt(this.z);
   }
}
