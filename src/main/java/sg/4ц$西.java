package sg;

import java.util.Iterator;
import java.util.NoSuchElementException;

class 4ц$西 implements Iterator {
   int field_226187_c_;
   4ц this$0;
   int field_226186_b_;

   @Override
   public void remove() {
      if (this.field_226187_c_ == -1) {
         throw new IllegalStateException();
      } else {
         this.this$0.func_226183_d_(this.field_226187_c_);
         this.field_226186_b_--;
         this.field_226187_c_ = -1;
      }
   }

   @Override
   public boolean hasNext() {
      return this.field_226186_b_ < this.this$0.maxIndex;
   }

   private _ц$西/* $VF was: 4ц$西*/(4ц var1) {
      this.this$0 = var1;
      super();
      this.field_226187_c_ = -1;
   }

   @Override
   public Object next() {
      if (this.field_226186_b_ >= this.this$0.maxIndex) {
         throw new NoSuchElementException();
      } else {
         this.field_226187_c_ = this.field_226186_b_++;
         return this.this$0.storage[this.field_226187_c_];
      }
   }
}
