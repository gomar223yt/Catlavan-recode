package sg;

import java.util.Queue;

public final class нМ$Л implements нМ {
   Queue queue;

   public нМ$Л(Queue var1) {
      this.queue = var1;
   }

   @Override
   public Object poll() {
      return this.queue.poll();
   }

   @Override
   public boolean isEmpty() {
      return this.queue.isEmpty();
   }

   @Override
   public boolean enqueue(Object var1) {
      return this.queue.add(var1);
   }
}
