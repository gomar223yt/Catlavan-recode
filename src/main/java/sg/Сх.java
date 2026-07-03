package sg;

public class Сх implements Вя {
   boolean sneaking;
   float strafeSpeed;
   float forwardSpeed;
   boolean jumping;

   public boolean isSneaking() {
      return this.sneaking;
   }

   public Сх() {
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeFloat(this.strafeSpeed);
      var1.writeFloat(this.forwardSpeed);
      byte var2 = 0;
      if (this.jumping) {
         var2 = (byte)(var2 | 1);
      }

      if (this.sneaking) {
         var2 = (byte)(var2 | 2);
      }

      var1.writeByte(var2);
   }

   public Сх(float var1, float var2, boolean var3, boolean var4) {
      this.strafeSpeed = var1;
      this.forwardSpeed = var2;
      this.jumping = var3;
      this.sneaking = var4;
   }

   @Override
   public void readPacketData(6д var1) {
      this.strafeSpeed = var1.readFloat();
      this.forwardSpeed = var1.readFloat();
      byte var2 = var1.readByte();
      this.jumping = (var2 & 1) > 0;
      this.sneaking = (var2 & 2) > 0;
   }

   public float getStrafeSpeed() {
      return this.strafeSpeed;
   }

   public boolean isJumping() {
      return this.jumping;
   }

   public void processPacket(必к var1) {
      var1.processInput(this);
   }

   public float getForwardSpeed() {
      return this.forwardSpeed;
   }
}
