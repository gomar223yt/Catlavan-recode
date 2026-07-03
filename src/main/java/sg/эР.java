package sg;

public class эР implements Вя {
   int windowId;
   до recipeId;
   boolean placeAll;

   @Override
   public void writePacketData(6д var1) {
      var1.writeByte(this.windowId);
      var1.writeResourceLocation(this.recipeId);
      var1.writeBoolean(this.placeAll);
   }

   public boolean shouldPlaceAll() {
      return this.placeAll;
   }

   public int getWindowId() {
      return this.windowId;
   }

   public эР() {
   }

   public до getRecipeId() {
      return this.recipeId;
   }

   public эР(int var1, иЙ var2, boolean var3) {
      this.windowId = var1;
      this.recipeId = var2.getId();
      this.placeAll = var3;
   }

   @Override
   public void readPacketData(6д var1) {
      this.windowId = var1.readByte();
      this.recipeId = var1.readResourceLocation();
      this.placeAll = var1.readBoolean();
   }

   public void processPacket(必к var1) {
      var1.processPlaceRecipe(this);
   }
}
