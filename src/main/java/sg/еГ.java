package sg;

public class еГ implements Вя {
   цМ pos;
   йщ state;

   public еГ(O0 var1, цМ var2) {
      this(var2, var1.getBlockState(var2));
   }

   public цМ getPos() {
      return this.pos;
   }

   @Override
   public void readPacketData(6д var1) {
      this.pos = var1.readBlockPos();
      this.state = (йщ)Лм.BLOCK_STATE_IDS.getByValue(var1.readVarInt());
   }

   public void processPacket(8_ var1) {
      var1.handleBlockChange(this);
   }

   public еГ(цМ var1, йщ var2) {
      this.pos = var1;
      this.state = var2;
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeBlockPos(this.pos);
      var1.writeVarInt(Лм.getStateId(this.state));
   }

   public йщ getState() {
      return this.state;
   }

   public еГ() {
   }
}
