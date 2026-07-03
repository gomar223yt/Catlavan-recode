package sg;

import java.util.Spliterator;
import java.util.Spliterators.AbstractSpliterator;
import java.util.function.Consumer;

class ъС$西 extends AbstractSpliterator implements Spliterator {
   ъС val$start;
   ъС val$end;
   int val$l;
   int val$k;
   ъС current;

   ъС$西(long var1, int var3, ъС var4, ъС var5, int var6, int var7) {
      this.val$start = var4;
      this.val$end = var5;
      this.val$l = var6;
      this.val$k = var7;
      super(var1, var3);
   }

   @Override
   public boolean tryAdvance(Consumer var1) {
      if (this.current == null) {
         this.current = this.val$start;
      } else {
         int var2 = this.current.x;
         int var3 = this.current.z;
         if (var2 == this.val$end.x) {
            if (var3 == this.val$end.z) {
               return false;
            }

            this.current = new ъС(this.val$start.x, var3 + this.val$l);
         } else {
            this.current = new ъС(var2 + this.val$k, var3);
         }
      }

      var1.accept(this.current);
      return true;
   }
}
