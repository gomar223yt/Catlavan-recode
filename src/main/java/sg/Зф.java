package sg;

import java.util.UUID;

public class Зф implements Вя {
   double x;
   byte yaw;
   int entityId;
   byte pitch;
   UUID uniqueId;
   double y;
   double z;

   public double getX() {
      return this.x;
   }

   public byte getYaw() {
      return this.yaw;
   }

   public int getEntityID() {
      return this.entityId;
   }

   public byte getPitch() {
      return this.pitch;
   }

   public Зф() {
   }

   @Override
   public void readPacketData(6д var1) {
      this.entityId = var1.readVarInt();
      this.uniqueId = var1.readUniqueId();
      this.x = var1.readDouble();
      this.y = var1.readDouble();
      this.z = var1.readDouble();
      this.yaw = var1.readByte();
      this.pitch = var1.readByte();
   }

   public double getY() {
      return this.y;
   }

   public UUID getUniqueId() {
      return this.uniqueId;
   }

   public double getZ() {
      return this.z;
   }

   public void processPacket(8_ var1) {
      var1.handleSpawnPlayer(this);
   }

   public Зф(М3 var1) {
      this.entityId = var1.getEntityId();
      this.uniqueId = var1.getGameProfile().getId();
      this.x = var1.getPosX();
      this.y = var1.getPosY();
      this.z = var1.getPosZ();
      this.yaw = (byte)((int)(var1.rotationYaw * 256.0F / 360.0F));
      this.pitch = (byte)((int)(var1.rotationPitch * 256.0F / 360.0F));
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeVarInt(this.entityId);
      var1.writeUniqueId(this.uniqueId);
      var1.writeDouble(this.x);
      var1.writeDouble(this.y);
      var1.writeDouble(this.z);
      var1.writeByte(this.yaw);
      var1.writeByte(this.pitch);
   }
}
