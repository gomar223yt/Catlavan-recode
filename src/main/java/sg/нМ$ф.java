package sg;

import com.google.common.collect.Queues;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public final class нМ$ф implements нМ {
   List queues;

   public нМ$ф(int var1) {
      this.queues = IntStream.range(0, var1).mapToObj(var0 -> Queues.newConcurrentLinkedQueue()).collect(Collectors.toList());
   }

   public boolean enqueue(нМ$西 var1) {
      int var2 = var1.getPriority();
      ((ConcurrentLinkedQueue)this.queues.get(var2)).add(var1);
      return true;
   }

   public Runnable poll() {
      for (ConcurrentLinkedQueue var2 : this.queues) {
         Runnable var3 = (Runnable)var2.poll();
         if (var3 != null) {
            return var3;
         }
      }

      return null;
   }

   @Override
   public boolean isEmpty() {
      return this.queues.stream().allMatch(Collection::isEmpty);
   }
}
