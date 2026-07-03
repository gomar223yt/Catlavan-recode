package sg;

import java.util.Spliterator;
import java.util.Spliterators.AbstractSpliterator;
import java.util.function.Consumer;

class 弟а extends AbstractSpliterator implements Spliterator {
   l this$0;
   int nextIdx;

   弟а(l var1, long var2, int var4) {
      this.this$0 = var1;
      super(var2, var4);
   }

   @Override
   public boolean tryAdvance(Consumer var1) {
      while (this.nextIdx >= this.this$0.cachedValues.size()) {
         if (!this.this$0.spliterator.tryAdvance(this.this$0.cachedValues::add)) {
            return false;
         }
      }

      var1.accept(this.this$0.cachedValues.get(this.nextIdx++));
      return true;
   }
}
