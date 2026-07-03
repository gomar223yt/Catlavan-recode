package sg;

public class Нш implements Вя {
   String objectiveName;
   int action;
   щЖ displayName;
   弟т$西 renderType;

   @Override
   public void writePacketData(6д var1) {
      var1.writeString(this.objectiveName);
      var1.writeByte(this.action);
      if (this.action == 0 || this.action == 2) {
         var1.writeTextComponent(this.displayName);
         var1.writeEnumValue(this.renderType);
      }
   }

   public String getObjectiveName() {
      return this.objectiveName;
   }

   public int getAction() {
      return this.action;
   }

   public Нш() {
   }

   public void processPacket(8_ var1) {
      var1.handleScoreboardObjective(this);
   }

   @Override
   public void readPacketData(6д var1) {
      this.objectiveName = var1.readString(16);
      this.action = var1.readByte();
      if (this.action == 0 || this.action == 2) {
         this.displayName = var1.readTextComponent();
         this.renderType = (弟т$西)var1.readEnumValue(弟т$西.class);
      }
   }

   public Нш(зI var1, int var2) {
      this.objectiveName = var1.getName();
      this.displayName = var1.getDisplayName();
      this.renderType = var1.getRenderType();
      this.action = var2;
   }

   public 弟т$西 getRenderType() {
      return this.renderType;
   }

   public щЖ getDisplayName() {
      return this.displayName;
   }
}
