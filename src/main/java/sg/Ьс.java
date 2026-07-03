package sg;

public class Ьс implements Вя {
   int primaryEffect;
   int secondaryEffect;

   public void processPacket(必к var1) {
      var1.processUpdateBeacon(this);
   }

   public Ьс(int var1, int var2) {
      this.primaryEffect = var1;
      this.secondaryEffect = var2;
   }

   public Ьс() {
   }

   public int getSecondaryEffect() {
      return this.secondaryEffect;
   }

   @Override
   public void readPacketData(6д var1) {
      this.primaryEffect = var1.readVarInt();
      this.secondaryEffect = var1.readVarInt();
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeVarInt(this.primaryEffect);
      var1.writeVarInt(this.secondaryEffect);
   }

   public int getPrimaryEffect() {
      return this.primaryEffect;
   }
}
