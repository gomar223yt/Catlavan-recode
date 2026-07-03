package sg;

public class ИД implements Вя {
   弟ы action;
   double targetSize;
   double diameter;
   long timeUntilTarget;
   double centerX;
   double centerZ;
   int warningDistance;
   int warningTime;
   int size;

   public void apply(пг var1) {
      switch (7Э.$SwitchMap$net$minecraft$network$play$server$SWorldBorderPacket$Action[this.action.ordinal()]) {
         case 1:
            var1.setTransition(this.targetSize);
            break;
         case 2:
            var1.setTransition(this.diameter, this.targetSize, this.timeUntilTarget);
            break;
         case 3:
            var1.setCenter(this.centerX, this.centerZ);
            break;
         case 4:
            var1.setWarningDistance(this.warningDistance);
            break;
         case 5:
            var1.setWarningTime(this.warningTime);
            break;
         case 6:
            var1.setCenter(this.centerX, this.centerZ);
            if (this.timeUntilTarget > 0L) {
               var1.setTransition(this.diameter, this.targetSize, this.timeUntilTarget);
            } else {
               var1.setTransition(this.targetSize);
            }

            var1.setSize(this.size);
            var1.setWarningDistance(this.warningDistance);
            var1.setWarningTime(this.warningTime);
      }
   }

   public ИД(пг var1, 弟ы var2) {
      this.action = var2;
      this.centerX = var1.getCenterX();
      this.centerZ = var1.getCenterZ();
      this.diameter = var1.getDiameter();
      this.targetSize = var1.getTargetSize();
      this.timeUntilTarget = var1.getTimeUntilTarget();
      this.size = var1.getSize();
      this.warningDistance = var1.getWarningDistance();
      this.warningTime = var1.getWarningTime();
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeEnumValue(this.action);
      switch (7Э.$SwitchMap$net$minecraft$network$play$server$SWorldBorderPacket$Action[this.action.ordinal()]) {
         case 1:
            var1.writeDouble(this.targetSize);
            break;
         case 2:
            var1.writeDouble(this.diameter);
            var1.writeDouble(this.targetSize);
            var1.writeVarLong(this.timeUntilTarget);
            break;
         case 3:
            var1.writeDouble(this.centerX);
            var1.writeDouble(this.centerZ);
            break;
         case 4:
            var1.writeVarInt(this.warningDistance);
            break;
         case 5:
            var1.writeVarInt(this.warningTime);
            break;
         case 6:
            var1.writeDouble(this.centerX);
            var1.writeDouble(this.centerZ);
            var1.writeDouble(this.diameter);
            var1.writeDouble(this.targetSize);
            var1.writeVarLong(this.timeUntilTarget);
            var1.writeVarInt(this.size);
            var1.writeVarInt(this.warningDistance);
            var1.writeVarInt(this.warningTime);
      }
   }

   public ИД() {
   }

   public void processPacket(8_ var1) {
      var1.handleWorldBorder(this);
   }

   @Override
   public void readPacketData(6д var1) {
      this.action = (弟ы)var1.readEnumValue(弟ы.class);
      switch (7Э.$SwitchMap$net$minecraft$network$play$server$SWorldBorderPacket$Action[this.action.ordinal()]) {
         case 1:
            this.targetSize = var1.readDouble();
            break;
         case 2:
            this.diameter = var1.readDouble();
            this.targetSize = var1.readDouble();
            this.timeUntilTarget = var1.readVarLong();
            break;
         case 3:
            this.centerX = var1.readDouble();
            this.centerZ = var1.readDouble();
            break;
         case 4:
            this.warningDistance = var1.readVarInt();
            break;
         case 5:
            this.warningTime = var1.readVarInt();
            break;
         case 6:
            this.centerX = var1.readDouble();
            this.centerZ = var1.readDouble();
            this.diameter = var1.readDouble();
            this.targetSize = var1.readDouble();
            this.timeUntilTarget = var1.readVarLong();
            this.size = var1.readVarInt();
            this.warningDistance = var1.readVarInt();
            this.warningTime = var1.readVarInt();
      }
   }
}
