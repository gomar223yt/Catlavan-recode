package sg;

public class ЫЗ implements Вя {
   float health;
   int foodLevel;
   float saturationLevel;

   public void processPacket(8_ var1) {
      var1.handleUpdateHealth(this);
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeFloat(this.health);
      var1.writeVarInt(this.foodLevel);
      var1.writeFloat(this.saturationLevel);
   }

   @Override
   public void readPacketData(6д var1) {
      this.health = var1.readFloat();
      this.foodLevel = var1.readVarInt();
      this.saturationLevel = var1.readFloat();
   }

   public ЫЗ() {
   }

   public ЫЗ(float var1, int var2, float var3) {
      this.health = var1;
      this.foodLevel = var2;
      this.saturationLevel = var3;
   }

   public int getFoodLevel() {
      return this.foodLevel;
   }

   public float getSaturationLevel() {
      return this.saturationLevel;
   }

   public float getHealth() {
      return this.health;
   }
}
