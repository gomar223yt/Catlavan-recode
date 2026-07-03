package sg;

import java.util.Set;

public class ЛУ implements Вя {
   double z;
   double y;
   int teleportId;
   double x;
   float yaw;
   float pitch;
   Set flags;

   public double getZ() {
      return this.z;
   }

   public double getY() {
      return this.y;
   }

   public int getTeleportId() {
      return this.teleportId;
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeDouble(this.x);
      var1.writeDouble(this.y);
      var1.writeDouble(this.z);
      var1.writeFloat(this.yaw);
      var1.writeFloat(this.pitch);
      var1.writeByte(а0.pack(this.flags));
      var1.writeVarInt(this.teleportId);
   }

   @Override
   public void readPacketData(6д var1) {
      this.x = var1.readDouble();
      this.y = var1.readDouble();
      this.z = var1.readDouble();
      this.yaw = var1.readFloat();
      this.pitch = var1.readFloat();
      this.flags = а0.unpack(var1.readUnsignedByte());
      this.teleportId = var1.readVarInt();
   }

   public float getPitch() {
      return this.pitch;
   }

   public ЛУ(double var1, double var3, double var5, float var7, float var8, Set var9, int var10) {
      this.x = var1;
      this.y = var3;
      this.z = var5;
      this.yaw = var7;
      this.pitch = var8;
      this.flags = var9;
      this.teleportId = var10;
   }

   public Set getFlags() {
      return this.flags;
   }

   public float getYaw() {
      return this.yaw;
   }

   public ЛУ() {
   }

   public double getX() {
      return this.x;
   }

   public void processPacket(8_ var1) {
      var1.handlePlayerPosLook(this);
   }
}
