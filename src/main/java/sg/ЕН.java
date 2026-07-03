package sg;

import java.util.function.BiConsumer;

class ЕН implements BiConsumer {
   public float func_229030_d_() {
      return (float)(this.field_229024_a_ >> 24 & 0xFF) / 255.0F;
   }

   public ЕН(int var1, String var2, long var3) {
      this.field_229024_a_ = var1;
      this.field_229025_b_ = var2;
      this.field_229026_c_ = var3;
   }

   public float func_229027_a_() {
      return (float)(this.field_229024_a_ >> 16 & 0xFF) / 255.0F;
   }

   public float func_229029_c_() {
      return (float)(this.field_229024_a_ & 0xFF) / 255.0F;
   }

   public float func_229028_b_() {
      return (float)(this.field_229024_a_ >> 8 & 0xFF) / 255.0F;
   }
}
