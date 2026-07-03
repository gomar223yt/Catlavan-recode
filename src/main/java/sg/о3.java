package sg;

public class о3 implements Вя {
   int entityId;
   double posX;
   double posY;
   double posZ;
   byte yaw;
   byte pitch;
   boolean onGround;

   public о3(ЪЮ var1) {
      this.entityId = var1.getEntityId();
      this.posX = var1.getPosX();
      this.posY = var1.getPosY();
      this.posZ = var1.getPosZ();
      this.yaw = (byte)((int)(var1.rotationYaw * 256.0F / 360.0F));
      this.pitch = (byte)((int)(var1.rotationPitch * 256.0F / 360.0F));
      this.onGround = var1.isOnGround();
   }

   public byte getYaw() {
      return this.yaw;
   }

   public byte getPitch() {
      return this.pitch;
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeVarInt(this.entityId);
      var1.writeDouble(this.posX);
      var1.writeDouble(this.posY);
      var1.writeDouble(this.posZ);
      var1.writeByte(this.yaw);
      var1.writeByte(this.pitch);
      var1.writeBoolean(this.onGround);
   }

   public void processPacket(8_ var1) {
      var1.handleEntityTeleport(this);
   }

   public double getY() {
      return this.posY;
   }

   public boolean isOnGround() {
      return this.onGround;
   }

   public double getZ() {
      return this.posZ;
   }

   public int getEntityId() {
      return this.entityId;
   }

   @Override
   public void readPacketData(6д var1) {
      this.entityId = var1.readVarInt();
      this.posX = var1.readDouble();
      this.posY = var1.readDouble();
      this.posZ = var1.readDouble();
      this.yaw = var1.readByte();
      this.pitch = var1.readByte();
      this.onGround = var1.readBoolean();
   }

   public о3() {
   }

   public double getX() {
      return this.posX;
   }
}
