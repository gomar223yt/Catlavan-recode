package sg;

public class ТЩ implements Вя {
   цМ field_218790_a;
   до field_240847_b_;
   до field_240848_c_;
   до field_240849_d_;
   String field_218793_d;
   щЪ field_240850_f_;

   public void processPacket(必к var1) {
      var1.func_217262_a(this);
   }

   @Override
   public void readPacketData(6д var1) {
      this.field_218790_a = var1.readBlockPos();
      this.field_240847_b_ = var1.readResourceLocation();
      this.field_240848_c_ = var1.readResourceLocation();
      this.field_240849_d_ = var1.readResourceLocation();
      this.field_218793_d = var1.readString(32767);
      this.field_240850_f_ = щЪ.func_235673_a_(var1.readString(32767)).orElse(щЪ.ALIGNED);
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeBlockPos(this.field_218790_a);
      var1.writeResourceLocation(this.field_240847_b_);
      var1.writeResourceLocation(this.field_240848_c_);
      var1.writeResourceLocation(this.field_240849_d_);
      var1.writeString(this.field_218793_d);
      var1.writeString(this.field_240850_f_.getString());
   }

   public щЪ func_240854_g_() {
      return this.field_240850_f_;
   }

   public ТЩ(цМ var1, до var2, до var3, до var4, String var5, щЪ var6) {
      this.field_218790_a = var1;
      this.field_240847_b_ = var2;
      this.field_240848_c_ = var3;
      this.field_240849_d_ = var4;
      this.field_218793_d = var5;
      this.field_240850_f_ = var6;
   }

   public String func_218788_e() {
      return this.field_218793_d;
   }

   public до func_240851_c_() {
      return this.field_240847_b_;
   }

   public до func_240852_d_() {
      return this.field_240848_c_;
   }

   public ТЩ() {
   }

   public до func_240853_e_() {
      return this.field_240849_d_;
   }

   public цМ func_218789_b() {
      return this.field_218790_a;
   }
}
