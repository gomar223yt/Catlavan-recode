package sg;

public class чl implements Вя {
   int field_240842_b_;
   boolean field_240843_c_;
   цМ field_240841_a_;

   public int func_240845_c_() {
      return this.field_240842_b_;
   }

   public boolean func_240846_d_() {
      return this.field_240843_c_;
   }

   public void processPacket(必к var1) {
      var1.func_230549_a_(this);
   }

   public чl() {
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeBlockPos(this.field_240841_a_);
      var1.writeVarInt(this.field_240842_b_);
      var1.writeBoolean(this.field_240843_c_);
   }

   public цМ func_240844_b_() {
      return this.field_240841_a_;
   }

   public чl(цМ var1, int var2, boolean var3) {
      this.field_240841_a_ = var1;
      this.field_240842_b_ = var2;
      this.field_240843_c_ = var3;
   }

   @Override
   public void readPacketData(6д var1) {
      this.field_240841_a_ = var1.readBlockPos();
      this.field_240842_b_ = var1.readVarInt();
      this.field_240843_c_ = var1.readBoolean();
   }
}
