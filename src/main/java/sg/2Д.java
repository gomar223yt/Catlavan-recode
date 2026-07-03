package sg;

public class 2Д implements Вя {
   boolean field_244315_b;
   АЭ field_244314_a;
   boolean field_244316_c;

   public boolean func_244318_c() {
      return this.field_244315_b;
   }

   public АЭ func_244317_b() {
      return this.field_244314_a;
   }

   @Override
   public void readPacketData(6д var1) {
      this.field_244314_a = (АЭ)var1.readEnumValue(АЭ.class);
      this.field_244315_b = var1.readBoolean();
      this.field_244316_c = var1.readBoolean();
   }

   public _Д/* $VF was: 2Д*/() {
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeEnumValue(this.field_244314_a);
      var1.writeBoolean(this.field_244315_b);
      var1.writeBoolean(this.field_244316_c);
   }

   public void processPacket(必к var1) {
      var1.func_241831_a(this);
   }

   public boolean func_244319_d() {
      return this.field_244316_c;
   }

   public _Д/* $VF was: 2Д*/(АЭ var1, boolean var2, boolean var3) {
      this.field_244314_a = var1;
      this.field_244315_b = var2;
      this.field_244316_c = var3;
   }
}
