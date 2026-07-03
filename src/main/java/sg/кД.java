package sg;

class кД implements хА {
   int field_238397_c_;
   float field_238396_b_;
   в西 this$0;

   public int func_238398_a_() {
      return this.field_238397_c_;
   }

   @Override
   public boolean accept(int var1, 衣8 var2, int var3) {
      this.field_238396_b_ = this.field_238396_b_ - this.this$0.field_238347_a_.getWidth(var3, var2);
      if (this.field_238396_b_ >= 0.0F) {
         this.field_238397_c_ = var1 + Character.charCount(var3);
         return true;
      } else {
         return false;
      }
   }

   public void func_238399_b_() {
      this.field_238397_c_ = 0;
   }

   public кД(в西 var1, float var2) {
      this.this$0 = var1;
      super();
      this.field_238396_b_ = var2;
   }
}
