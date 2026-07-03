package sg;

public class ъО implements Вя {
   int windowId;
   до recipe;

   public ъО(int var1, иЙ var2) {
      this.windowId = var1;
      this.recipe = var2.getId();
   }

   @Override
   public void readPacketData(6д var1) {
      this.windowId = var1.readByte();
      this.recipe = var1.readResourceLocation();
   }

   public int getWindowId() {
      return this.windowId;
   }

   public void processPacket(8_ var1) {
      var1.handlePlaceGhostRecipe(this);
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeByte(this.windowId);
      var1.writeResourceLocation(this.recipe);
   }

   public ъО() {
   }

   public до getRecipeId() {
      return this.recipe;
   }
}
