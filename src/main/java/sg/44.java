package sg;

public class 44 implements Вя {
   int motionZ;
   int entityID;
   int motionX;
   int motionY;

   public int getMotionZ() {
      return this.motionZ;
   }

   @Override
   public void readPacketData(6д var1) {
      this.entityID = var1.readVarInt();
      this.motionX = var1.readShort();
      this.motionY = var1.readShort();
      this.motionZ = var1.readShort();
   }

   public _4/* $VF was: 44*/(int var1, Ды var2) {
      this.entityID = var1;
      double var3 = 3.9;
      double var5 = УХ.clamp(var2.x, -3.9, 3.9);
      double var7 = УХ.clamp(var2.y, -3.9, 3.9);
      double var9 = УХ.clamp(var2.z, -3.9, 3.9);
      this.motionX = (int)(var5 * 8000.0);
      this.motionY = (int)(var7 * 8000.0);
      this.motionZ = (int)(var9 * 8000.0);
   }

   public int getMotionX() {
      return this.motionX;
   }

   public _4/* $VF was: 44*/(ЪЮ var1) {
      this(var1.getEntityId(), var1.getMotion());
   }

   public _4/* $VF was: 44*/() {
   }

   public int getMotionY() {
      return this.motionY;
   }

   public void processPacket(8_ var1) {
      var1.handleEntityVelocity(this);
   }

   public int getEntityID() {
      return this.entityID;
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeVarInt(this.entityID);
      var1.writeShort(this.motionX);
      var1.writeShort(this.motionY);
      var1.writeShort(this.motionZ);
   }
}
