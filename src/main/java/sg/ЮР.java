package sg;

import java.util.UUID;

public class ЮР implements Вя {
   int velocityX;
   int entityId;
   UUID uniqueId;
   int type;
   double x;
   double y;
   double z;
   byte yaw;
   byte pitch;
   byte headPitch;
   int velocityY;
   int velocityZ;

   public int getVelocityX() {
      return this.velocityX;
   }

   public ЮР() {
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeVarInt(this.entityId);
      var1.writeUniqueId(this.uniqueId);
      var1.writeVarInt(this.type);
      var1.writeDouble(this.x);
      var1.writeDouble(this.y);
      var1.writeDouble(this.z);
      var1.writeByte(this.yaw);
      var1.writeByte(this.pitch);
      var1.writeByte(this.headPitch);
      var1.writeShort(this.velocityX);
      var1.writeShort(this.velocityY);
      var1.writeShort(this.velocityZ);
   }

   public byte getHeadPitch() {
      return this.headPitch;
   }

   public int getVelocityY() {
      return this.velocityY;
   }

   public byte getPitch() {
      return this.pitch;
   }

   public double getY() {
      return this.y;
   }

   public int getEntityID() {
      return this.entityId;
   }

   public int getVelocityZ() {
      return this.velocityZ;
   }

   @Override
   public void readPacketData(6д var1) {
      this.entityId = var1.readVarInt();
      this.uniqueId = var1.readUniqueId();
      this.type = var1.readVarInt();
      this.x = var1.readDouble();
      this.y = var1.readDouble();
      this.z = var1.readDouble();
      this.yaw = var1.readByte();
      this.pitch = var1.readByte();
      this.headPitch = var1.readByte();
      this.velocityX = var1.readShort();
      this.velocityY = var1.readShort();
      this.velocityZ = var1.readShort();
   }

   public int getEntityType() {
      return this.type;
   }

   public byte getYaw() {
      return this.yaw;
   }

   public double getZ() {
      return this.z;
   }

   public double getX() {
      return this.x;
   }

   public ЮР(ск var1) {
      this.entityId = var1.getEntityId();
      this.uniqueId = var1.getUniqueID();
      this.type = 2У.ENTITY_TYPE.getId(var1.getType());
      this.x = var1.getPosX();
      this.y = var1.getPosY();
      this.z = var1.getPosZ();
      this.yaw = (byte)((int)(var1.rotationYaw * 256.0F / 360.0F));
      this.pitch = (byte)((int)(var1.rotationPitch * 256.0F / 360.0F));
      this.headPitch = (byte)((int)(var1.rotationYawHead * 256.0F / 360.0F));
      double var2 = 3.9;
      Ды var4 = var1.getMotion();
      double var5 = УХ.clamp(var4.x, -3.9, 3.9);
      double var7 = УХ.clamp(var4.y, -3.9, 3.9);
      double var9 = УХ.clamp(var4.z, -3.9, 3.9);
      this.velocityX = (int)(var5 * 8000.0);
      this.velocityY = (int)(var7 * 8000.0);
      this.velocityZ = (int)(var9 * 8000.0);
   }

   public UUID getUniqueId() {
      return this.uniqueId;
   }

   public void processPacket(8_ var1) {
      var1.handleSpawnMob(this);
   }
}
