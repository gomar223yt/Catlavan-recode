package sg;

public class СЩ extends МК implements Вя {
   byte yaw;
   byte pitch;
   boolean onGround;
   boolean rotating;

   @Override
   public void writePacketData(6д var1) {
      super.writePacketData(var1);
      var1.writeByte(this.yaw);
      var1.writeByte(this.pitch);
      var1.writeBoolean(this.onGround);
   }

   @Override
   public void readPacketData(6д var1) {
      super.readPacketData(var1);
      this.yaw = var1.readByte();
      this.pitch = var1.readByte();
      this.onGround = var1.readBoolean();
   }

   public СЩ() {
      this.rotating = true;
   }

   public СЩ(int var1, byte var2, byte var3, boolean var4) {
      super(var1);
      this.yaw = var2;
      this.pitch = var3;
      this.rotating = true;
      this.onGround = var4;
   }
}
