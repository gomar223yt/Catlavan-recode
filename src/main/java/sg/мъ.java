package sg;

public class мъ extends дР implements Вя {
   boolean rotating;
   float yaw;
   float pitch;
   boolean onGround;

   public мъ() {
      this.rotating = true;
   }

   public мъ(float var1, float var2, boolean var3) {
      this.yaw = var1;
      this.pitch = var2;
      this.onGround = var3;
      this.rotating = true;
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeFloat(this.yaw);
      var1.writeFloat(this.pitch);
      super.writePacketData(var1);
   }

   @Override
   public void readPacketData(6д var1) {
      this.yaw = var1.readFloat();
      this.pitch = var1.readFloat();
      super.readPacketData(var1);
   }
}
