package sg;

public class х2 implements Вя {
   float experienceBar;
   int level;
   int totalExperience;

   public х2() {
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeFloat(this.experienceBar);
      var1.writeVarInt(this.level);
      var1.writeVarInt(this.totalExperience);
   }

   public int getLevel() {
      return this.level;
   }

   public х2(float var1, int var2, int var3) {
      this.experienceBar = var1;
      this.totalExperience = var2;
      this.level = var3;
   }

   public void processPacket(8_ var1) {
      var1.handleSetExperience(this);
   }

   public float getExperienceBar() {
      return this.experienceBar;
   }

   @Override
   public void readPacketData(6д var1) {
      this.experienceBar = var1.readFloat();
      this.level = var1.readVarInt();
      this.totalExperience = var1.readVarInt();
   }

   public int getTotalExperience() {
      return this.totalExperience;
   }
}
