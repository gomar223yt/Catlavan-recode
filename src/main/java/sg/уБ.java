package sg;

public class уБ implements Вя {
   Мэ state;
   float value;
   Мэ field_241764_a_;
   Мэ field_241765_b_;
   Мэ field_241766_c_;
   Мэ field_241767_d_;
   Мэ field_241768_e_;
   Мэ field_241769_f_;
   Мэ field_241770_g_;
   Мэ field_241771_h_;
   Мэ field_241772_i_;
   Мэ field_241773_j_;
   Мэ field_241774_k_;
   Мэ field_241775_l_;

   @Override
   public void readPacketData(6д var1) {
      this.state = (Мэ)Мэ.field_241777_a_.get(var1.readUnsignedByte());
      this.value = var1.readFloat();
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeByte(this.state.field_241778_b_);
      var1.writeFloat(this.value);
   }

   public void processPacket(8_ var1) {
      var1.handleChangeGameState(this);
   }

   public static void _КС/* $VF was: 0КС*/() {
      field_241764_a_ = new Мэ(0);
      field_241765_b_ = new Мэ(1);
      field_241766_c_ = new Мэ(2);
      field_241767_d_ = new Мэ(3);
      field_241768_e_ = new Мэ(4);
      field_241769_f_ = new Мэ(5);
      field_241770_g_ = new Мэ(6);
      field_241771_h_ = new Мэ(7);
      field_241772_i_ = new Мэ(8);
      field_241773_j_ = new Мэ(9);
      field_241774_k_ = new Мэ(10);
      field_241775_l_ = new Мэ(11);
   }

   public уБ() {
   }

   public Мэ func_241776_b_() {
      return this.state;
   }

   public float getValue() {
      return this.value;
   }

   public уБ(Мэ var1, float var2) {
      this.state = var1;
      this.value = var2;
   }
}
