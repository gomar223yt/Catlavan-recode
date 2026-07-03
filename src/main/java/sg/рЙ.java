package sg;

public class рЙ implements Вя {
   boolean difficultyLocked;
   яl difficulty;

   public boolean isDifficultyLocked() {
      return this.difficultyLocked;
   }

   public void processPacket(8_ var1) {
      var1.handleServerDifficulty(this);
   }

   public рЙ() {
   }

   public яl getDifficulty() {
      return this.difficulty;
   }

   @Override
   public void readPacketData(6д var1) {
      this.difficulty = яl.byId(var1.readUnsignedByte());
      this.difficultyLocked = var1.readBoolean();
   }

   public рЙ(яl var1, boolean var2) {
      this.difficulty = var1;
      this.difficultyLocked = var2;
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeByte(this.difficulty.getId());
      var1.writeBoolean(this.difficultyLocked);
   }
}
