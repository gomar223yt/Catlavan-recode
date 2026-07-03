package sg;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;

class O_ implements 4Ь {
   сР this$0;
   Executor val$gameExecutor;
   ОI val$ifuturereloadlistener;
   CompletableFuture val$completablefuture1;

   @Override
   public CompletableFuture markCompleteAwaitingOthers(Object var1) {
      this.val$gameExecutor.execute(() -> {
         this.this$0.taskSet.remove(var1x);
         if (this.this$0.taskSet.isEmpty()) {
            this.this$0.allAsyncCompleted.complete(фг.INSTANCE);
         }
      });
      return this.this$0.allAsyncCompleted.thenCombine(this.val$completablefuture1, (var1x, var2) -> var1);
   }

   O_(сР var1, Executor var2, ОI var3, CompletableFuture var4) {
      this.this$0 = var1;
      this.val$gameExecutor = var2;
      this.val$ifuturereloadlistener = var3;
      this.val$completablefuture1 = var4;
      super();
   }
}
