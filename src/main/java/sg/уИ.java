package sg;

public class уИ implements Вя {
   String command;
   цМ pos;
   хж mode;
   boolean trackOutput;
   boolean conditional;
   boolean auto;

   public String getCommand() {
      return this.command;
   }

   public void processPacket(必к var1) {
      var1.processUpdateCommandBlock(this);
   }

   public уИ() {
   }

   @Override
   public void readPacketData(6д var1) {
      this.pos = var1.readBlockPos();
      this.command = var1.readString(32767);
      this.mode = (хж)var1.readEnumValue(хж.class);
      byte var2 = var1.readByte();
      this.trackOutput = (var2 & 1) != 0;
      this.conditional = (var2 & 2) != 0;
      this.auto = (var2 & 4) != 0;
   }

   public цМ getPos() {
      return this.pos;
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeBlockPos(this.pos);
      var1.writeString(this.command);
      var1.writeEnumValue(this.mode);
      byte var2 = 0;
      if (this.trackOutput) {
         var2 |= 1;
      }

      if (this.conditional) {
         var2 |= 2;
      }

      if (this.auto) {
         var2 |= 4;
      }

      var1.writeByte(var2);
   }

   public хж getMode() {
      return this.mode;
   }

   public boolean isAuto() {
      return this.auto;
   }

   public уИ(цМ var1, String var2, хж var3, boolean var4, boolean var5, boolean var6) {
      this.pos = var1;
      this.command = var2;
      this.trackOutput = var4;
      this.conditional = var5;
      this.auto = var6;
      this.mode = var3;
   }

   public boolean shouldTrackOutput() {
      return this.trackOutput;
   }

   public boolean isConditional() {
      return this.conditional;
   }
}
