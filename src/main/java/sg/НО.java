package sg;

public class НО extends МК implements Вя {
   short posX;
   short posY;
   short posZ;
   byte yaw;
   byte pitch;
   boolean onGround;
   boolean rotating;
   boolean isMovePacket;

   @Override
   public void writePacketData(6д var1) {
      super.writePacketData(var1);
      var1.writeShort(this.posX);
      var1.writeShort(this.posY);
      var1.writeShort(this.posZ);
      var1.writeByte(this.yaw);
      var1.writeByte(this.pitch);
      var1.writeBoolean(this.onGround);
   }

   public НО() {
      this.rotating = true;
      this.isMovePacket = true;
   }

   @Override
   public void readPacketData(6д var1) {
      super.readPacketData(var1);
      this.posX = var1.readShort();
      this.posY = var1.readShort();
      this.posZ = var1.readShort();
      this.yaw = var1.readByte();
      this.pitch = var1.readByte();
      this.onGround = var1.readBoolean();
   }

   public НО(int var1, short var2, short var3, short var4, byte var5, byte var6, boolean var7) {
      super(var1);
      this.posX = var2;
      this.posY = var3;
      this.posZ = var4;
      this.yaw = var5;
      this.pitch = var6;
      this.onGround = var7;
      this.rotating = true;
      this.isMovePacket = true;
   }
}
