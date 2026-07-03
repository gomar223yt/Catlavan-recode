package sg;

import java.util.Collection;

public class Юл implements Вя {
   int mapId;
   byte mapScale;
   boolean trackingPosition;
   boolean field_218730_d;
   Дл[] icons;
   int minX;
   int minZ;
   int columns;
   int rows;
   byte[] mapDataBytes;

   public int getMapId() {
      return this.mapId;
   }

   public void processPacket(8_ var1) {
      var1.handleMaps(this);
   }

   public Юл(int var1, byte var2, boolean var3, boolean var4, Collection var5, byte[] var6, int var7, int var8, int var9, int var10) {
      this.mapId = var1;
      this.mapScale = var2;
      this.trackingPosition = var3;
      this.field_218730_d = var4;
      this.icons = var5.toArray(new Дл[var5.size()]);
      this.minX = var7;
      this.minZ = var8;
      this.columns = var9;
      this.rows = var10;
      this.mapDataBytes = new byte[var9 * var10];

      for (int var11 = 0; var11 < var9; var11++) {
         for (int var12 = 0; var12 < var10; var12++) {
            this.mapDataBytes[var11 + var12 * var9] = var6[var7 + var11 + (var8 + var12) * 128];
         }
      }
   }

   @Override
   public void readPacketData(6д var1) {
      this.mapId = var1.readVarInt();
      this.mapScale = var1.readByte();
      this.trackingPosition = var1.readBoolean();
      this.field_218730_d = var1.readBoolean();
      this.icons = new Дл[var1.readVarInt()];

      for (int var2 = 0; var2 < this.icons.length; var2++) {
         цю var3 = (цю)var1.readEnumValue(цю.class);
         this.icons[var2] = new Дл(var3, var1.readByte(), var1.readByte(), (byte)(var1.readByte() & 15), var1.readBoolean() ? var1.readTextComponent() : null);
      }

      this.columns = var1.readUnsignedByte();
      if (this.columns > 0) {
         this.rows = var1.readUnsignedByte();
         this.minX = var1.readUnsignedByte();
         this.minZ = var1.readUnsignedByte();
         this.mapDataBytes = var1.readByteArray();
      }
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeVarInt(this.mapId);
      var1.writeByte(this.mapScale);
      var1.writeBoolean(this.trackingPosition);
      var1.writeBoolean(this.field_218730_d);
      var1.writeVarInt(this.icons.length);

      for (Дл var5 : this.icons) {
         var1.writeEnumValue(var5.getType());
         var1.writeByte(var5.getX());
         var1.writeByte(var5.getY());
         var1.writeByte(var5.getRotation() & 15);
         if (var5.getCustomName() != null) {
            var1.writeBoolean(true);
            var1.writeTextComponent(var5.getCustomName());
         } else {
            var1.writeBoolean(false);
         }
      }

      var1.writeByte(this.columns);
      if (this.columns > 0) {
         var1.writeByte(this.rows);
         var1.writeByte(this.minX);
         var1.writeByte(this.minZ);
         var1.writeByteArray(this.mapDataBytes);
      }
   }

   public Юл() {
   }

   public void setMapdataTo(м4 var1) {
      var1.scale = this.mapScale;
      var1.trackingPosition = this.trackingPosition;
      var1.locked = this.field_218730_d;
      var1.mapDecorations.clear();

      for (int var2 = 0; var2 < this.icons.length; var2++) {
         Дл var3 = this.icons[var2];
         var1.mapDecorations.put("icon-" + var2, var3);
      }

      for (int var4 = 0; var4 < this.columns; var4++) {
         for (int var5 = 0; var5 < this.rows; var5++) {
            var1.colors[this.minX + var4 + (this.minZ + var5) * 128] = this.mapDataBytes[var4 + var5 * this.columns];
         }
      }
   }
}
