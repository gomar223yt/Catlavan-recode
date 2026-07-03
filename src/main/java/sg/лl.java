package sg;

public class лl implements Вя {
   ца tags;

   public ца getTags() {
      return this.tags;
   }

   @Override
   public void writePacketData(6д var1) {
      this.tags.writeTagCollectionSupplierToBuffer(var1);
   }

   public лl(ца var1) {
      this.tags = var1;
   }

   @Override
   public void readPacketData(6д var1) {
      this.tags = ца.readTagCollectionSupplierFromBuffer(var1);
   }

   public void processPacket(8_ var1) {
      var1.handleTags(this);
   }

   public лl() {
   }
}
