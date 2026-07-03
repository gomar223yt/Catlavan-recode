package sg;

public class 5Ъ implements Вя {
   ф hand;
   8衣 field_218795_a;

   public void processPacket(必к var1) {
      var1.processTryUseItemOnBlock(this);
   }

   public _Ъ/* $VF was: 5Ъ*/(ф var1, 8衣 var2) {
      this.hand = var1;
      this.field_218795_a = var2;
   }

   public ф getHand() {
      return this.hand;
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeEnumValue(this.hand);
      var1.writeBlockRay(this.field_218795_a);
   }

   @Override
   public void readPacketData(6д var1) {
      this.hand = (ф)var1.readEnumValue(ф.class);
      this.field_218795_a = var1.readBlockRay();
   }

   public _Ъ/* $VF was: 5Ъ*/() {
   }

   public 8衣 func_218794_c() {
      return this.field_218795_a;
   }
}
