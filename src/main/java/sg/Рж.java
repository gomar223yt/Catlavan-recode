package sg;

import java.util.UUID;

public class Рж implements Вя {
   float percent;
   п必$ф color;
   уН operation;
   UUID uniqueId;
   щЖ name;
   п必$西 overlay;
   boolean darkenSky;
   boolean playEndBossMusic;
   boolean createFog;

   public float getPercent() {
      return this.percent;
   }

   public п必$ф getColor() {
      return this.color;
   }

   public Рж(уН var1, п必 var2) {
      this.operation = var1;
      this.uniqueId = var2.getUniqueId();
      this.name = var2.getName();
      this.percent = var2.getPercent();
      this.color = var2.getColor();
      this.overlay = var2.getOverlay();
      this.darkenSky = var2.shouldDarkenSky();
      this.playEndBossMusic = var2.shouldPlayEndBossMusic();
      this.createFog = var2.shouldCreateFog();
   }

   public щЖ getName() {
      return this.name;
   }

   private int getFlags() {
      byte var1 = 0;
      if (this.darkenSky) {
         var1 |= 1;
      }

      if (this.playEndBossMusic) {
         var1 |= 2;
      }

      if (this.createFog) {
         var1 |= 4;
      }

      return var1;
   }

   public уН getOperation() {
      return this.operation;
   }

   private void setFlags(int var1) {
      this.darkenSky = (var1 & 1) > 0;
      this.playEndBossMusic = (var1 & 2) > 0;
      this.createFog = (var1 & 4) > 0;
   }

   public UUID getUniqueId() {
      return this.uniqueId;
   }

   public boolean shouldDarkenSky() {
      return this.darkenSky;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void writePacketData(6д var1) {
      var1.writeUniqueId(this.uniqueId);
      var1.writeEnumValue(this.operation);
      switch (IЫ.$SwitchMap$net$minecraft$network$play$server$SUpdateBossInfoPacket$Operation[this.operation.ordinal()]) {
         case 1:
            var1.writeTextComponent(this.name);
            var1.writeFloat(this.percent);
            var1.writeEnumValue(this.color);
            var1.writeEnumValue(this.overlay);
            var1.writeByte(this.getFlags());
         case 2:
         default:
            break;
         case 3:
            var1.writeFloat(this.percent);
            break;
         case 4:
            var1.writeTextComponent(this.name);
            break;
         case 5:
            var1.writeEnumValue(this.color);
            var1.writeEnumValue(this.overlay);
            break;
         case 6:
            var1.writeByte(this.getFlags());
      }
   }

   public boolean shouldCreateFog() {
      return this.createFog;
   }

   public boolean shouldPlayEndBossMusic() {
      return this.playEndBossMusic;
   }

   public п必$西 getOverlay() {
      return this.overlay;
   }

   public Рж() {
   }

   public void processPacket(8_ var1) {
      var1.handleUpdateBossInfo(this);
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void readPacketData(6д var1) {
      this.uniqueId = var1.readUniqueId();
      this.operation = (уН)var1.readEnumValue(уН.class);
      switch (IЫ.$SwitchMap$net$minecraft$network$play$server$SUpdateBossInfoPacket$Operation[this.operation.ordinal()]) {
         case 1:
            this.name = var1.readTextComponent();
            this.percent = var1.readFloat();
            this.color = (п必$ф)var1.readEnumValue(п必$ф.class);
            this.overlay = (п必$西)var1.readEnumValue(п必$西.class);
            this.setFlags(var1.readUnsignedByte());
         case 2:
         default:
            break;
         case 3:
            this.percent = var1.readFloat();
            break;
         case 4:
            this.name = var1.readTextComponent();
            break;
         case 5:
            this.color = (п必$ф)var1.readEnumValue(п必$ф.class);
            this.overlay = (п必$西)var1.readEnumValue(п必$西.class);
            break;
         case 6:
            this.setFlags(var1.readUnsignedByte());
      }
   }
}
