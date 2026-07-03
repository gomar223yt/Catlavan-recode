package sg;

public class А2 implements Вя {
   int[] entityIDs;

   public int[] getEntityIDs() {
      return this.entityIDs;
   }

   public А2() {
   }

   @Override
   public void readPacketData(6д var1) {
      this.entityIDs = new int[var1.readVarInt()];

      for (int var2 = 0; var2 < this.entityIDs.length; var2++) {
         this.entityIDs[var2] = var1.readVarInt();
      }
   }

   public void processPacket(8_ var1) {
      var1.handleDestroyEntities(this);
   }

   public А2(int... var1) {
      this.entityIDs = var1;
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeVarInt(this.entityIDs.length);

      for (int var5 : this.entityIDs) {
         var1.writeVarInt(var5);
      }
   }
}
