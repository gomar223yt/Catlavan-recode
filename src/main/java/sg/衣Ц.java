package sg;

public class 衣Ц extends дР implements Вя {
   double x;
   double y;
   double z;
   boolean onGround;
   boolean moving;

   public 衣Ц(double var1, double var3, double var5, boolean var7) {
      this.x = var1;
      this.y = var3;
      this.z = var5;
      this.onGround = var7;
      this.moving = true;
   }

   @Override
   public void readPacketData(6д var1) {
      this.x = var1.readDouble();
      this.y = var1.readDouble();
      this.z = var1.readDouble();
      super.readPacketData(var1);
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeDouble(this.x);
      var1.writeDouble(this.y);
      var1.writeDouble(this.z);
      super.writePacketData(var1);
   }

   public 衣Ц() {
      this.moving = true;
   }
}
