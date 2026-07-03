package sg;

import com.mojang.datafixers.util.Either;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.function.Function;

interface РМ$西 extends РМ$ж {
   @Override
   default CompletableFuture doWork(РМ var1, Oм var2, Га var3, ЗД var4, ъ_ var5, Function var6, List var7, чы var8) {
      if (!var8.getStatus().isAtLeast(var1)) {
         this.doWork(var2, var3, var7, var8);
         if (var8 instanceof ьI) {
            ((ьI)var8).setStatus(var1);
         }
      }

      return CompletableFuture.completedFuture(Either.left(var8));
   }

   @Override
   void doWork(Oм var1, Га var2, List var3, чы var4);
}
