package sg;

public class ъы implements Вя {
   int viewDistance;

   @Override
   public void writePacketData(6д var1) {
      var1.writeVarInt(this.viewDistance);
   }

   public int getViewDistance() {
      return this.viewDistance;
   }

   @Override
   public void readPacketData(6д var1) {
      this.viewDistance = var1.readVarInt();
   }

   public ъы(int var1) {
      this.viewDistance = var1;
   }

   public ъы() {
   }

   public void processPacket(8_ var1) {
      var1.handleUpdateViewDistancePacket(this);
   }
}
