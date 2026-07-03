package sg;

public class lэ implements Вя {
   до tab;

   public lэ(до var1) {
      this.tab = var1;
   }

   public lэ() {
   }

   @Override
   public void readPacketData(6д var1) {
      if (var1.readBoolean()) {
         this.tab = var1.readResourceLocation();
      }
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeBoolean(this.tab != null);
      if (this.tab != null) {
         var1.writeResourceLocation(this.tab);
      }
   }

   public void processPacket(8_ var1) {
      var1.handleSelectAdvancementsTab(this);
   }

   public до getTab() {
      return this.tab;
   }
}
