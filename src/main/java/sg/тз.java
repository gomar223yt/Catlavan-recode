package sg;

public class тз implements Вя {
   double posZ;
   int entityID;
   double posX;
   double posY;
   int xpValue;

   public double getZ() {
      return this.posZ;
   }

   public void processPacket(8_ var1) {
      var1.handleSpawnExperienceOrb(this);
   }

   public int getEntityID() {
      return this.entityID;
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeVarInt(this.entityID);
      var1.writeDouble(this.posX);
      var1.writeDouble(this.posY);
      var1.writeDouble(this.posZ);
      var1.writeShort(this.xpValue);
   }

   public double getX() {
      return this.posX;
   }

   public int getXPValue() {
      return this.xpValue;
   }

   @Override
   public void readPacketData(6д var1) {
      this.entityID = var1.readVarInt();
      this.posX = var1.readDouble();
      this.posY = var1.readDouble();
      this.posZ = var1.readDouble();
      this.xpValue = var1.readShort();
   }

   public тз() {
   }

   public double getY() {
      return this.posY;
   }

   public тз(НЦ var1) {
      this.entityID = var1.getEntityId();
      this.posX = var1.getPosX();
      this.posY = var1.getPosY();
      this.posZ = var1.getPosZ();
      this.xpValue = var1.getXpValue();
   }
}
