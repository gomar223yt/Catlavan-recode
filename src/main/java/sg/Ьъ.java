package sg;

public class Ьъ implements Вя {
   double y;
   double z;
   double x;
   float yaw;
   float pitch;

   public void processPacket(8_ var1) {
      var1.handleMoveVehicle(this);
   }

   public double getY() {
      return this.y;
   }

   public Ьъ() {
   }

   public double getZ() {
      return this.z;
   }

   @Override
   public void readPacketData(6д var1) {
      this.x = var1.readDouble();
      this.y = var1.readDouble();
      this.z = var1.readDouble();
      this.yaw = var1.readFloat();
      this.pitch = var1.readFloat();
   }

   public Ьъ(ЪЮ var1) {
      this.x = var1.getPosX();
      this.y = var1.getPosY();
      this.z = var1.getPosZ();
      this.yaw = var1.rotationYaw;
      this.pitch = var1.rotationPitch;
   }

   public float getYaw() {
      return this.yaw;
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

   public float getPitch() {
      return this.pitch;
   }
}
