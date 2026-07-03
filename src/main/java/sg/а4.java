package sg;

public class а4 implements Вя {
   必И action;
   цМ position;
   弟l facing;

   public а4(必И var1, цМ var2, 弟l var3) {
      this.action = var1;
      this.position = var2.toImmutable();
      this.facing = var3;
   }

   public цМ getPosition() {
      return this.position;
   }

   public void processPacket(必к var1) {
      var1.processPlayerDigging(this);
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeEnumValue(this.action);
      var1.writeBlockPos(this.position);
      var1.writeByte(this.facing.getIndex());
   }

   public 必И getAction() {
      return this.action;
   }

   public а4() {
   }

   @Override
   public void readPacketData(6д var1) {
      this.action = (必И)var1.readEnumValue(必И.class);
      this.position = var1.readBlockPos();
      this.facing = 弟l.byIndex(var1.readUnsignedByte());
   }

   public 弟l getFacing() {
      return this.facing;
   }
}
