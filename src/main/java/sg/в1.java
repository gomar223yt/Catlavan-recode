package sg;

import java.util.concurrent.CompletableFuture;
import java.util.function.Function;

public interface в1 extends Function {
   void join();

   boolean fullyDone();

   CompletableFuture onceDone();

   boolean asyncPartDone();

   float estimateExecutionSpeed();
}
