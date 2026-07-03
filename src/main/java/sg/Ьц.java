package sg;

public class Ьц implements Вя {
   мЕ clickedItem = мЕ.EMPTY;
   int slotId;
   short actionNumber;
   int windowId;
   int packedClickData;
   ММ mode;

   public void processPacket(必к var1) {
      var1.processClickWindow(this);
   }

   public мЕ getClickedItem() {
      return this.clickedItem;
   }

   public int getSlotId() {
      return this.slotId;
   }

   public short getActionNumber() {
      return this.actionNumber;
   }

   public int getWindowId() {
      return windowId;
   }

   public Ьц() {
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeByte(windowId);
      var1.writeShort(this.slotId);
      var1.writeByte(this.packedClickData);
      var1.writeShort(this.actionNumber);
      var1.writeEnumValue(this.mode);
      var1.writeItemStack(this.clickedItem);
   }

   public int getUsedButton() {
      return this.packedClickData;
   }

   public Ьц(int var1, int var2, int var3, ММ var4, мЕ var5, short var6) {
      windowId = var1;
      this.slotId = var2;
      this.packedClickData = var3;
      this.clickedItem = var5.copy();
      this.actionNumber = var6;
      this.mode = var4;
   }

   @Override
   public void readPacketData(6д var1) {
      windowId = var1.readByte();
      this.slotId = var1.readShort();
      this.packedClickData = var1.readByte();
      this.actionNumber = var1.readShort();
      this.mode = (ММ)var1.readEnumValue(ММ.class);
      this.clickedItem = var1.readItemStack();
   }

   public ММ getClickType() {
      return this.mode;
   }
}
