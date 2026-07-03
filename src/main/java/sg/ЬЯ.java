package sg;

public class ЬЯ implements Вя {
   ф9 item;
   int ticks;

   @Override
   public void readPacketData(6д var1) {
      this.item = ф9.getItemById(var1.readVarInt());
      this.ticks = var1.readVarInt();
   }

   public int getTicks() {
      return this.ticks;
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeVarInt(ф9.getIdFromItem(this.item));
      var1.writeVarInt(this.ticks);
   }

   public ф9 getItem() {
      return this.item;
   }

   public void processPacket(8_ var1) {
      var1.handleCooldown(this);
   }

   public ЬЯ(ф9 var1, int var2) {
      this.item = var1;
      this.ticks = var2;
   }

   public ЬЯ() {
   }
}
