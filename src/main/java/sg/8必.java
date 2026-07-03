package sg;

public class 8必 implements Вя {
   int field_210354_a;

   public int func_210353_a() {
      return this.field_210354_a;
   }

   public void processPacket(必к var1) {
      var1.processSelectTrade(this);
   }

   public _必/* $VF was: 8必*/(int var1) {
      this.field_210354_a = var1;
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeVarInt(this.field_210354_a);
   }

   @Override
   public void readPacketData(6д var1) {
      this.field_210354_a = var1.readVarInt();
   }

   public _必/* $VF was: 8必*/() {
   }
}
