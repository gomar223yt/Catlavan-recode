package sg;

public class дР implements Вя {
   boolean rotating;
   float pitch;
   boolean onGround;
   float yaw;
   boolean moving;
   double x;
   double y;
   double z;

   public float getPitch(float var1) {
      return this.rotating ? this.pitch : var1;
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeByte(this.onGround ? 1 : 0);
   }

   public void processPacket(必к var1) {
      var1.processPlayer(this);
   }

   @Override
   public void readPacketData(6д var1) {
      this.onGround = var1.readUnsignedByte() != 0;
   }

   public float getYaw(float var1) {
      return this.rotating ? this.yaw : var1;
   }

   public double getX(double var1) {
      return this.moving ? this.x : var1;
   }

   public дР(boolean var1) {
      this.onGround = var1;
   }

   public double getY(double var1) {
      return this.moving ? this.y : var1;
   }

   public double getZ(double var1) {
      return this.moving ? this.z : var1;
   }

   public boolean isOnGround() {
      return this.onGround;
   }

   public дР() {
   }
}
