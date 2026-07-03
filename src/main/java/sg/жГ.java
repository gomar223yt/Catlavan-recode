package sg;

import java.util.concurrent.Executor;

public class жГ implements цЭ {
   РЛ executor;
   цЭ delegate;

   @Override
   public void stop() {
      this.executor.enqueue(this.delegate::stop);
   }

   public жГ(цЭ var1, Executor var2) {
      this.delegate = var1;
      this.executor = РЛ.create(var2, "progressListener");
   }

   @Override
   public void statusChanged(ъС var1, РМ var2) {
      this.executor.enqueue((Runnable)() -> this.delegate.statusChanged(var1, var2));
   }

   @Override
   public void start(ъС var1) {
      this.executor.enqueue((Runnable)() -> this.delegate.start(var1));
   }
}
