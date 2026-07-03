package sg;

class хе implements хА {
   int field_238378_c_;
   衣8 field_238379_d_;
   int field_238384_i_;
   в西 this$0;
   int field_238382_g_;
   衣8 field_238383_h_;
   float field_238377_b_;
   int field_238385_j_;
   float field_238381_f_;
   boolean field_238380_e_;

   private boolean func_238388_a_(int var1, 衣8 var2) {
      this.field_238378_c_ = var1;
      this.field_238379_d_ = var2;
      return false;
   }

   public 衣8 func_238389_b_() {
      return this.field_238379_d_;
   }

   public int func_238386_a_() {
      return this.func_238390_c_() ? this.field_238378_c_ : this.field_238384_i_;
   }

   public хе(в西 var1, float var2) {
      this.this$0 = var1;
      super();
      this.field_238378_c_ = -1;
      this.field_238379_d_ = 衣8.EMPTY;
      this.field_238382_g_ = -1;
      this.field_238383_h_ = 衣8.EMPTY;
      this.field_238377_b_ = Math.max(var2, 1.0F);
   }

   private boolean func_238390_c_() {
      return this.field_238378_c_ != -1;
   }

   @Override
   public boolean accept(int var1, 衣8 var2, int var3) {
      int var4 = var1 + this.field_238385_j_;
      switch (var3) {
         case 10:
            return this.func_238388_a_(var4, var2);
         case 32:
            this.field_238382_g_ = var4;
            this.field_238383_h_ = var2;
         default:
            float var5 = this.this$0.field_238347_a_.getWidth(var3, var2);
            this.field_238381_f_ += var5;
            if (this.field_238380_e_ && this.field_238381_f_ > this.field_238377_b_) {
               return this.field_238382_g_ != -1 ? this.func_238388_a_(this.field_238382_g_, this.field_238383_h_) : this.func_238388_a_(var4, var2);
            } else {
               this.field_238380_e_ |= var5 != 0.0F;
               this.field_238384_i_ = var4 + Character.charCount(var3);
               return true;
            }
      }
   }

   public void func_238387_a_(int var1) {
      this.field_238385_j_ += var1;
   }
}
