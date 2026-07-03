package sg;

public class кЫ implements Вя {
   boolean right;
   boolean left;

   public boolean getRight() {
      return this.right;
   }

   public кЫ() {
   }

   public void processPacket(必к var1) {
      var1.processSteerBoat(this);
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeBoolean(this.left);
      var1.writeBoolean(this.right);
   }

   public кЫ(boolean var1, boolean var2) {
      this.left = var1;
      this.right = var2;
   }

   @Override
   public void readPacketData(6д var1) {
      this.left = var1.readBoolean();
      this.right = var1.readBoolean();
   }

   public boolean getLeft() {
      return this.left;
   }
}
