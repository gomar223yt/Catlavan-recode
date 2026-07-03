package sg;

public class ЧБ implements Вя {
   цМ signPosition;

   public ЧБ(цМ var1) {
      this.signPosition = var1;
   }

   public цМ getSignPosition() {
      return this.signPosition;
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeBlockPos(this.signPosition);
   }

   @Override
   public void readPacketData(6д var1) {
      this.signPosition = var1.readBlockPos();
   }

   public void processPacket(8_ var1) {
      var1.handleSignEditorOpen(this);
   }

   public ЧБ() {
   }
}
