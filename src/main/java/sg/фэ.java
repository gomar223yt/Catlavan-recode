package sg;

public class фэ extends МК implements Вя {
   short posX;
   short posY;
   short posZ;
   boolean onGround;
   boolean isMovePacket;

   @Override
   public void writePacketData(6д var1) {
      super.writePacketData(var1);
      var1.writeShort(this.posX);
      var1.writeShort(this.posY);
      var1.writeShort(this.posZ);
      var1.writeBoolean(this.onGround);
   }

   public фэ() {
      this.isMovePacket = true;
   }

   public фэ(int var1, short var2, short var3, short var4, boolean var5) {
      super(var1);
      this.posX = var2;
      this.posY = var3;
      this.posZ = var4;
      this.onGround = var5;
      this.isMovePacket = true;
   }

   @Override
   public void readPacketData(6д var1) {
      super.readPacketData(var1);
      this.posX = var1.readShort();
      this.posY = var1.readShort();
      this.posZ = var1.readShort();
      this.onGround = var1.readBoolean();
   }
}
