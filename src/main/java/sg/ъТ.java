package sg;

public class ъТ implements Вя {
   int pickIndex;

   public int getPickIndex() {
      return pickIndex;
   }

   @Override
   public void readPacketData(6д var1) {
      pickIndex = var1.readVarInt();
   }

   public ъТ(int var1) {
      pickIndex = var1;
   }

   public ъТ() {
   }

   public void processPacket(必к var1) {
      var1.processPickItem(this);
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeVarInt(pickIndex);
   }
}
