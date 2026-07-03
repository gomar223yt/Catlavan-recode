package sg;

public class Оъ implements Вя {
   int entityId;
   String command;
   boolean trackOutput;

   public Оъ() {
   }

   @Override
   public void readPacketData(6д var1) {
      this.entityId = var1.readVarInt();
      this.command = var1.readString(32767);
      this.trackOutput = var1.readBoolean();
   }

   public void processPacket(必к var1) {
      var1.processUpdateCommandMinecart(this);
   }

   public boolean shouldTrackOutput() {
      return this.trackOutput;
   }

   public 衣Я getCommandBlock(Вг var1) {
      ЪЮ var2 = var1.getEntityByID(this.entityId);
      return var2 instanceof Ри ? ((Ри)var2).getCommandBlockLogic() : null;
   }

   public Оъ(int var1, String var2, boolean var3) {
      this.entityId = var1;
      this.command = var2;
      this.trackOutput = var3;
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeVarInt(this.entityId);
      var1.writeString(this.command);
      var1.writeBoolean(this.trackOutput);
   }

   public String getCommand() {
      return this.command;
   }
}
