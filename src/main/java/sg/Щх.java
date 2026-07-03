package sg;

public class Щх implements Вя {
   цМ blockPos;
   int tileEntityType;
   ЛЛ nbt;

   public Щх() {
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeBlockPos(this.blockPos);
      var1.writeByte((byte)this.tileEntityType);
      var1.writeCompoundTag(this.nbt);
   }

   public ЛЛ getNbtCompound() {
      return this.nbt;
   }

   public Щх(цМ var1, int var2, ЛЛ var3) {
      this.blockPos = var1;
      this.tileEntityType = var2;
      this.nbt = var3;
   }

   public int getTileEntityType() {
      return this.tileEntityType;
   }

   public цМ getPos() {
      return this.blockPos;
   }

   public void processPacket(8_ var1) {
      var1.handleUpdateTileEntity(this);
   }

   @Override
   public void readPacketData(6д var1) {
      this.blockPos = var1.readBlockPos();
      this.tileEntityType = var1.readUnsignedByte();
      this.nbt = var1.readCompoundTag();
   }
}
