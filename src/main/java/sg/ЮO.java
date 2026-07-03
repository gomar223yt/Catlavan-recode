package sg;

public class ЮO implements Вя {
   int soundType;
   цМ soundPos;
   int soundData;
   boolean serverWide;

   public ЮO(int var1, цМ var2, int var3, boolean var4) {
      this.soundType = var1;
      this.soundPos = var2.toImmutable();
      this.soundData = var3;
      this.serverWide = var4;
   }

   public int getSoundType() {
      return this.soundType;
   }

   public цМ getSoundPos() {
      return this.soundPos;
   }

   @Override
   public void readPacketData(6д var1) {
      this.soundType = var1.readInt();
      this.soundPos = var1.readBlockPos();
      this.soundData = var1.readInt();
      this.serverWide = var1.readBoolean();
   }

   public int getSoundData() {
      return this.soundData;
   }

   public void processPacket(8_ var1) {
      var1.handleEffect(this);
   }

   public ЮO() {
   }

   public boolean isSoundServerwide() {
      return this.serverWide;
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeInt(this.soundType);
      var1.writeBlockPos(this.soundPos);
      var1.writeInt(this.soundData);
      var1.writeBoolean(this.serverWide);
   }
}
