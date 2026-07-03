package sg;

public class К8 implements Вя {
   float pitch;
   double z;
   double x;
   double y;
   float yaw;

   public float getPitch() {
      return this.pitch;
   }

   public double getZ() {
      return this.z;
   }

   public К8() {
   }

   public double getX() {
      return this.x;
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeDouble(this.x);
      var1.writeDouble(this.y);
      var1.writeDouble(this.z);
      var1.writeFloat(this.yaw);
      var1.writeFloat(this.pitch);
   }

   public float getYaw() {
      return this.yaw;
   }

   public double getY() {
      return this.y;
   }

   @Override
   public void readPacketData(6д var1) {
      this.x = var1.readDouble();
      this.y = var1.readDouble();
      this.z = var1.readDouble();
      this.yaw = var1.readFloat();
      this.pitch = var1.readFloat();
   }

   public void processPacket(必к var1) {
      var1.processVehicleMove(this);
   }

   public К8(ЪЮ var1) {
      this.x = var1.getPosX();
      this.y = var1.getPosY();
      this.z = var1.getPosZ();
      this.yaw = var1.rotationYaw;
      this.pitch = var1.rotationPitch;
   }
}
