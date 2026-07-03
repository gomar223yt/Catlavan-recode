package sg;

public class нЯ implements Вя {
   String[] lines;
   цМ pos;

   public String[] getLines() {
      return this.lines;
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeBlockPos(this.pos);

      for (int var2 = 0; var2 < 4; var2++) {
         var1.writeString(this.lines[var2]);
      }
   }

   @Override
   public void readPacketData(6д var1) {
      this.pos = var1.readBlockPos();
      this.lines = new String[4];

      for (int var2 = 0; var2 < 4; var2++) {
         this.lines[var2] = var1.readString(384);
      }
   }

   public void processPacket(必к var1) {
      var1.processUpdateSign(this);
   }

   public нЯ(цМ var1, String var2, String var3, String var4, String var5) {
      this.pos = var1;
      this.lines = new String[]{var2, var3, var4, var5};
   }

   public цМ getPosition() {
      return this.pos;
   }

   public нЯ() {
   }
}
