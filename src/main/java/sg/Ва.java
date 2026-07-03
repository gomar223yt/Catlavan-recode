package sg;

public class Ва implements Вя {
   int entityId;
   byte effectId;
   byte amplifier;
   int duration;
   byte flags;

   public Ва(int var1, хЛ var2) {
      this.entityId = var1;
      this.effectId = (byte)(lЭ.getId(var2.getPotion()) & 0xFF);
      this.amplifier = (byte)(var2.getAmplifier() & 0xFF);
      if (var2.getDuration() > 32767) {
         this.duration = 32767;
      } else {
         this.duration = var2.getDuration();
      }

      this.flags = 0;
      if (var2.isAmbient()) {
         this.flags = (byte)(this.flags | 1);
      }

      if (var2.doesShowParticles()) {
         this.flags = (byte)(this.flags | 2);
      }

      if (var2.isShowIcon()) {
         this.flags = (byte)(this.flags | 4);
      }
   }

   public byte getAmplifier() {
      return this.amplifier;
   }

   public int getEntityId() {
      return this.entityId;
   }

   public boolean isMaxDuration() {
      return this.duration == 32767;
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeVarInt(this.entityId);
      var1.writeByte(this.effectId);
      var1.writeByte(this.amplifier);
      var1.writeVarInt(this.duration);
      var1.writeByte(this.flags);
   }

   public boolean doesShowParticles() {
      return (this.flags & 2) == 2;
   }

   public boolean shouldShowIcon() {
      return (this.flags & 4) == 4;
   }

   public int getDuration() {
      return this.duration;
   }

   public void processPacket(8_ var1) {
      var1.handleEntityEffect(this);
   }

   public Ва() {
   }

   public byte getEffectId() {
      return this.effectId;
   }

   public boolean getIsAmbient() {
      return (this.flags & 1) == 1;
   }

   @Override
   public void readPacketData(6д var1) {
      this.entityId = var1.readVarInt();
      this.effectId = var1.readByte();
      this.amplifier = var1.readByte();
      this.duration = var1.readVarInt();
      this.flags = var1.readByte();
   }
}
