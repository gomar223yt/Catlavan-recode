package sg;

public class 9l extends дР implements Вя {
   boolean moving;
   boolean rotating;
   double x;
   double y;
   double z;
   float yaw;
   float pitch;
   boolean onGround;

   public _l/* $VF was: 9l*/() {
      this.moving = true;
      this.rotating = true;
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeDouble(this.x);
      var1.writeDouble(this.y);
      var1.writeDouble(this.z);
      var1.writeFloat(this.yaw);
      var1.writeFloat(this.pitch);
      super.writePacketData(var1);
   }

   @Override
   public void readPacketData(6д var1) {
      this.x = var1.readDouble();
      this.y = var1.readDouble();
      this.z = var1.readDouble();
      this.yaw = var1.readFloat();
      this.pitch = var1.readFloat();
      super.readPacketData(var1);
   }

   public _l/* $VF was: 9l*/(double var1, double var3, double var5, float var7, float var8, boolean var9) {
      this.x = var1;
      this.y = var3;
      this.z = var5;
      this.yaw = var7;
      this.pitch = var8;
      this.onGround = var9;
      this.rotating = true;
      this.moving = true;
   }
}
