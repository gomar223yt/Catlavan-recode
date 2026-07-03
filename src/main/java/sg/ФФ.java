package sg;

public class ФФ implements Вя {
   мЕ stack = мЕ.EMPTY;
   int slotId;

   public ФФ(int var1, мЕ var2) {
      this.slotId = var1;
      this.stack = var2.copy();
   }

   public ФФ() {
   }

   public мЕ getStack() {
      return this.stack;
   }

   @Override
   public void readPacketData(6д var1) {
      this.slotId = var1.readShort();
      this.stack = var1.readItemStack();
   }

   public void processPacket(必к var1) {
      var1.processCreativeInventoryAction(this);
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeShort(this.slotId);
      var1.writeItemStack(this.stack);
   }

   public int getSlotId() {
      return this.slotId;
   }
}
