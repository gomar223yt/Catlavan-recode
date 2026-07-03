package sg;

public class ЫЪ implements Вя {
   int containerId;
   жа offers;
   int level;
   int xp;
   boolean field_218740_e;
   boolean field_223478_f;

   public void processPacket(8_ var1) {
      var1.handleMerchantOffers(this);
   }

   public int getContainerId() {
      return this.containerId;
   }

   public ЫЪ(int var1, жа var2, int var3, int var4, boolean var5, boolean var6) {
      this.containerId = var1;
      this.offers = var2;
      this.level = var3;
      this.xp = var4;
      this.field_218740_e = var5;
      this.field_223478_f = var6;
   }

   public жа getOffers() {
      return this.offers;
   }

   public int getExp() {
      return this.xp;
   }

   public boolean func_218735_f() {
      return this.field_218740_e;
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeVarInt(this.containerId);
      this.offers.write(var1);
      var1.writeVarInt(this.level);
      var1.writeVarInt(this.xp);
      var1.writeBoolean(this.field_218740_e);
      var1.writeBoolean(this.field_223478_f);
   }

   @Override
   public void readPacketData(6д var1) {
      this.containerId = var1.readVarInt();
      this.offers = жа.read(var1);
      this.level = var1.readVarInt();
      this.xp = var1.readVarInt();
      this.field_218740_e = var1.readBoolean();
      this.field_223478_f = var1.readBoolean();
   }

   public ЫЪ() {
   }

   public boolean func_223477_g() {
      return this.field_223478_f;
   }

   public int getLevel() {
      return this.level;
   }
}
