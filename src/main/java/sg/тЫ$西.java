package sg;

import java.util.concurrent.Executor;
import java.util.function.Consumer;

class тЫ$西 extends ВБ implements Consumer {
   тЫ this$0;

   @Override
   protected Тц setChunkLevel(long var1, int var3, Тц var4, int var5) {
      return this.this$0.setChunkLevel(var1, var3, var4, var5);
   }

   protected тЫ$西(тЫ var1, Executor var2, Executor var3) {
      this.this$0 = var1;
      super(var2, var3);
   }

   @Override
   protected boolean contains(long var1) {
      return this.this$0.unloadableChunks.contains(var1);
   }

   @Override
   protected Тц getChunkHolder(long var1) {
      return this.this$0.func_219220_a(var1);
   }
}
