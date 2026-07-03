package sg;

public class ПВ implements Вя {
   щЖ title;
   int windowId;
   int menuId;

   public щЖ getTitle() {
      return this.title;
   }

   @Override
   public void readPacketData(6д var1) {
      windowId = var1.readVarInt();
      this.menuId = var1.readVarInt();
      this.title = var1.readTextComponent();
   }

   public ПВ(int var1, аЭ var2, щЖ var3) {
      windowId = var1;
      this.menuId = 2У.MENU.getId(var2);
      this.title = var3;
   }

   public int getWindowId() {
      return windowId;
   }

   public аЭ getContainerType() {
      return (аЭ)2У.MENU.getByValue(this.menuId);
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeVarInt(windowId);
      var1.writeVarInt(this.menuId);
      var1.writeTextComponent(this.title);
   }

   public void processPacket(8_ var1) {
      var1.handleOpenWindowPacket(this);
   }

   public ПВ() {
   }
}
