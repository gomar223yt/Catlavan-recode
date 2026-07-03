package sg;

import java.util.UUID;

public class хЩ implements Вя {
   double z;
   double y;
   int entityId;
   UUID uniqueId;
   1Х type;
   double x;
   int pitch;
   int yaw;
   int data;
   int speedX;
   int speedY;
   int speedZ;

   public double getZ() {
      return this.z;
   }

   public double getY() {
      return this.y;
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeVarInt(this.entityId);
      var1.writeUniqueId(this.uniqueId);
      var1.writeVarInt(2У.ENTITY_TYPE.getId(this.type));
      var1.writeDouble(this.x);
      var1.writeDouble(this.y);
      var1.writeDouble(this.z);
      var1.writeByte(this.pitch);
      var1.writeByte(this.yaw);
      var1.writeInt(this.data);
      var1.writeShort(this.speedX);
      var1.writeShort(this.speedY);
      var1.writeShort(this.speedZ);
   }

   public хЩ() {
   }

   public double func_218695_h() {
      return (double)this.speedY / 8000.0;
   }

   @Override
   public void readPacketData(6д var1) {
      this.entityId = var1.readVarInt();
      this.uniqueId = var1.readUniqueId();
      this.type = (1Х)2У.ENTITY_TYPE.getByValue(var1.readVarInt());
      this.x = var1.readDouble();
      this.y = var1.readDouble();
      this.z = var1.readDouble();
      this.pitch = var1.readByte();
      this.yaw = var1.readByte();
      this.data = var1.readInt();
      this.speedX = var1.readShort();
      this.speedY = var1.readShort();
      this.speedZ = var1.readShort();
   }

   public int getEntityID() {
      return this.entityId;
   }

   public хЩ(ЪЮ var1, 1Х var2, int var3, цМ var4) {
      this(
         var1.getEntityId(),
         var1.getUniqueID(),
         (double)var4.getX(),
         (double)var4.getY(),
         (double)var4.getZ(),
         var1.rotationPitch,
         var1.rotationYaw,
         var2,
         var3,
         var1.getMotion()
      );
   }

   public double func_218693_g() {
      return (double)this.speedX / 8000.0;
   }

   public double func_218692_i() {
      return (double)this.speedZ / 8000.0;
   }

   public хЩ(ЪЮ var1) {
      this(var1, 0);
   }

   public int getYaw() {
      return this.yaw;
   }

   public double getX() {
      return this.x;
   }

   public int getData() {
      return this.data;
   }

   public хЩ(int var1, UUID var2, double var3, double var5, double var7, float var9, float var10, 1Х var11, int var12, Ды var13) {
      this.entityId = var1;
      this.uniqueId = var2;
      this.x = var3;
      this.y = var5;
      this.z = var7;
      this.pitch = УХ.floor(var9 * 256.0F / 360.0F);
      this.yaw = УХ.floor(var10 * 256.0F / 360.0F);
      this.type = var11;
      this.data = var12;
      this.speedX = (int)(УХ.clamp(var13.x, -3.9, 3.9) * 8000.0);
      this.speedY = (int)(УХ.clamp(var13.y, -3.9, 3.9) * 8000.0);
      this.speedZ = (int)(УХ.clamp(var13.z, -3.9, 3.9) * 8000.0);
   }

   public void processPacket(8_ var1) {
      var1.handleSpawnObject(this);
   }

   public int getPitch() {
      return this.pitch;
   }

   public 1Х getType() {
      return this.type;
   }

   public хЩ(ЪЮ var1, int var2) {
      this(
         var1.getEntityId(),
         var1.getUniqueID(),
         var1.getPosX(),
         var1.getPosY(),
         var1.getPosZ(),
         var1.rotationPitch,
         var1.rotationYaw,
         var1.getType(),
         var2,
         var1.getMotion()
      );
   }

   public UUID getUniqueId() {
      return this.uniqueId;
   }
}
