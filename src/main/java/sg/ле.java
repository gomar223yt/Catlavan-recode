package sg;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;

public interface ле extends ОI, AutoCloseable {
   @Override
   default CompletableFuture reload(4Ь var1, Йу var2, Эъ var3, Эъ var4, Executor var5, Executor var6) {
      return var1.markCompleteAwaitingOthers(фг.INSTANCE).thenRunAsync(() -> {
         var4.startTick();
         var4.startSection("listener");
         this.onResourceManagerReload(var2);
         var4.endSection();
         var4.endTick();
      }, var6);
   }

   @Override
   void onResourceManagerReload(Йу var1);
}
