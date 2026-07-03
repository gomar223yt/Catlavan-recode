package sg;

public class Я0 implements Вя {
   int protocolVersion;
   String ip;
   int port;
   Дш requestedState;

   public Я0(String var1, int var2, Дш var3) {
      this.protocolVersion = Тщ.getVersion().getProtocolVersion();
      this.ip = var1;
      this.port = var2;
      this.requestedState = var3;
   }

   public int getProtocolVersion() {
      return this.protocolVersion;
   }

   public void processPacket(ШЪ var1) {
      var1.processHandshake(this);
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeVarInt(this.protocolVersion);
      var1.writeString(this.ip);
      var1.writeShort(this.port);
      var1.writeVarInt(this.requestedState.getId());
   }

   @Override
   public void readPacketData(6д var1) {
      this.protocolVersion = var1.readVarInt();
      this.ip = var1.readString(255);
      this.port = var1.readUnsignedShort();
      this.requestedState = Дш.getById(var1.readVarInt());
   }

   public Я0() {
   }

   public Дш getRequestedState() {
      return this.requestedState;
   }
}
