package sg;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.function.Consumer;
import java.util.function.Function;

public interface Г9 extends AutoCloseable, Executor {
   void enqueue(Object var1);

   String getName();

   default CompletableFuture func_213141_a(Function var1) {
      CompletableFuture var2 = new CompletableFuture();
      Object var3 = var1.apply(inline("ask future procesor handle", var2::complete));
      this.enqueue(var3);
      return var2;
   }

   @Override
   default void close() {
   }

   static Г9 inline(String var0, Consumer var1) {
      return new Г9$西(var0, var1);
   }

   default CompletableFuture func_233528_c_(Function var1) {
      CompletableFuture var2 = new CompletableFuture();
      Object var3 = var1.apply(inline("ask future procesor handle", var1x -> {
         var1x.ifLeft(var2::complete);
         var1x.ifRight(var2::completeExceptionally);
      }));
      this.enqueue(var3);
      return var2;
   }
}
