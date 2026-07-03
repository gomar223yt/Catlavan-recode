package sg;

import org.apache.commons.lang3.Validate;

public class ЕБ implements Вя {
   бВ sound;
   А衣 category;
   int posX;
   int posY;
   int posZ;
   float soundVolume;
   float soundPitch;

   public ЕБ() {
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeVarInt(2У.SOUND_EVENT.getId(this.sound));
      var1.writeEnumValue(this.category);
      var1.writeInt(this.posX);
      var1.writeInt(this.posY);
      var1.writeInt(this.posZ);
      var1.writeFloat(this.soundVolume);
      var1.writeFloat(this.soundPitch);
   }

   public float getVolume() {
      return this.soundVolume;
   }

   public А衣 getCategory() {
      return this.category;
   }

   public void processPacket(8_ var1) {
      var1.handleSoundEffect(this);
   }

   @Override
   public void readPacketData(6д var1) {
      this.sound = (бВ)2У.SOUND_EVENT.getByValue(var1.readVarInt());
      this.category = (А衣)var1.readEnumValue(А衣.class);
      this.posX = var1.readInt();
      this.posY = var1.readInt();
      this.posZ = var1.readInt();
      this.soundVolume = var1.readFloat();
      this.soundPitch = var1.readFloat();
   }

   public double getZ() {
      return (double)((float)this.posZ / 8.0F);
   }

   public бВ getSound() {
      return this.sound;
   }

   public double getY() {
      return (double)((float)this.posY / 8.0F);
   }

   public double getX() {
      return (double)((float)this.posX / 8.0F);
   }

   public float getPitch() {
      return this.soundPitch;
   }

   public ЕБ(бВ var1, А衣 var2, double var3, double var5, double var7, float var9, float var10) {
      Validate.notNull(var1, "sound", new Object[0]);
      this.sound = var1;
      this.category = var2;
      this.posX = (int)(var3 * 8.0);
      this.posY = (int)(var5 * 8.0);
      this.posZ = (int)(var7 * 8.0);
      this.soundVolume = var9;
      this.soundPitch = var10;
   }
}
