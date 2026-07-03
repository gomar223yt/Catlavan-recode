package sg;

public class г_ implements Вя {
   до soundName;
   float volume;
   int y = Integer.MAX_VALUE;
   int x;
   А衣 category;
   int z;
   float pitch;

   public до getSoundName() {
      return this.soundName;
   }

   public float getVolume() {
      return this.volume;
   }

   public г_() {
   }

   public double getY() {
      return (double)((float)this.y / 8.0F);
   }

   public double getX() {
      return (double)((float)this.x / 8.0F);
   }

   public void processPacket(8_ var1) {
      var1.handleCustomSound(this);
   }

   public А衣 getCategory() {
      return this.category;
   }

   @Override
   public void readPacketData(6д var1) {
      this.soundName = var1.readResourceLocation();
      this.category = (А衣)var1.readEnumValue(А衣.class);
      this.x = var1.readInt();
      this.y = var1.readInt();
      this.z = var1.readInt();
      this.volume = var1.readFloat();
      this.pitch = var1.readFloat();
   }

   public double getZ() {
      return (double)((float)this.z / 8.0F);
   }

   public г_(до var1, А衣 var2, Ды var3, float var4, float var5) {
      this.soundName = var1;
      this.category = var2;
      this.x = (int)(var3.x * 8.0);
      this.y = (int)(var3.y * 8.0);
      this.z = (int)(var3.z * 8.0);
      this.volume = var4;
      this.pitch = var5;
   }

   public float getPitch() {
      return this.pitch;
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeResourceLocation(this.soundName);
      var1.writeEnumValue(this.category);
      var1.writeInt(this.x);
      var1.writeInt(this.y);
      var1.writeInt(this.z);
      var1.writeFloat(this.volume);
      var1.writeFloat(this.pitch);
   }
}
