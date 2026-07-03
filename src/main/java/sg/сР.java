package sg;

import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

public class сР implements в1 {
   int taskCount;
   Set taskSet;
   AtomicInteger asyncCompleted;
   int syncCompleted;
   AtomicInteger asyncScheduled;
   int syncScheduled;
   CompletableFuture resultListFuture;
   CompletableFuture allAsyncCompleted = new CompletableFuture();
   Йу resourceManager;

   @Override
   public float estimateExecutionSpeed() {
      int var1 = this.taskCount - this.taskSet.size();
      float var2 = (float)(this.asyncCompleted.get() * 2 + this.syncCompleted * 2 + var1 * 1);
      float var3 = (float)(this.asyncScheduled.get() * 2 + this.syncScheduled * 2 + this.taskCount * 1);
      return var2 / var3;
   }

   @Override
   public void join() {
      if (this.resultListFuture.isCompletedExceptionally()) {
         this.resultListFuture.join();
      }
   }

   @Override
   public boolean asyncPartDone() {
      return this.allAsyncCompleted.isDone();
   }

   protected сР(Executor var1, Executor var2, Йу var3, List var4, Ч1 var5, CompletableFuture var6) {
      this.asyncScheduled = new AtomicInteger();
      this.asyncCompleted = new AtomicInteger();
      this.resourceManager = var3;
      this.taskCount = var4.size();
      this.asyncScheduled.incrementAndGet();
      var6.thenRun(this.asyncCompleted::incrementAndGet);
      ArrayList var7 = Lists.newArrayList();
      CompletableFuture var8 = var6;
      this.taskSet = Sets.newHashSet(var4);

      for (ОI var10 : var4) {
         CompletableFuture var12 = var5.create(new O_(this, var2, var10, var8), var3, var10, var2x -> {
            this.asyncScheduled.incrementAndGet();
            var1.execute(() -> {
               var2x.run();
               this.asyncCompleted.incrementAndGet();
            });
         }, var2x -> {
            this.syncScheduled++;
            var2.execute(() -> {
               var2x.run();
               this.syncCompleted++;
            });
         });
         var7.add(var12);
         var8 = var12;
      }

      this.resultListFuture = 诶У.gather(var7);
   }

   public static сР create(Йу var0, List var1, Executor var2, Executor var3, CompletableFuture var4) {
      return new сР(var2, var3, var0, var1, (var1x, var2x, var3x, var4x, var5) -> var3x.reload(var1x, var2x, 衣ь.INSTANCE, 衣ь.INSTANCE, var2, var5), var4);
   }

   @Override
   public boolean fullyDone() {
      return this.resultListFuture.isDone();
   }

   @Override
   public CompletableFuture onceDone() {
      return this.resultListFuture.thenApply(var0 -> фг.INSTANCE);
   }
}
