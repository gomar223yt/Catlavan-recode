package sg;

import java.util.UUID;

public class Жа implements Вя {
   int entityID;
   UUID uniqueId;
   int title;
   цМ position;
   弟l facing;

   @Override
   public void writePacketData(6д var1) {
      var1.writeVarInt(this.entityID);
      var1.writeUniqueId(this.uniqueId);
      var1.writeVarInt(this.title);
      var1.writeBlockPos(this.position);
      var1.writeByte(this.facing.getHorizontalIndex());
   }

   public 弟l getFacing() {
      return this.facing;
   }

   public Жа(Лд var1) {
      this.entityID = var1.getEntityId();
      this.uniqueId = var1.getUniqueID();
      this.position = var1.getHangingPosition();
      this.facing = var1.getHorizontalFacing();
      this.title = 2У.MOTIVE.getId(var1.art);
   }

   public void processPacket(8_ var1) {
      var1.handleSpawnPainting(this);
   }

   public UUID getUniqueId() {
      return this.uniqueId;
   }

   public цМ getPosition() {
      return this.position;
   }

   public int getEntityID() {
      return this.entityID;
   }

   public 9т getType() {
      return (9т)2У.MOTIVE.getByValue(this.title);
   }

   @Override
   public void readPacketData(6д var1) {
      this.entityID = var1.readVarInt();
      this.uniqueId = var1.readUniqueId();
      this.title = var1.readVarInt();
      this.position = var1.readBlockPos();
      this.facing = 弟l.byHorizontalIndex(var1.readUnsignedByte());
   }

   public Жа() {
   }
}
