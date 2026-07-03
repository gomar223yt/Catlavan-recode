package sg;

import com.google.common.collect.Sets;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.function.Function;
import java.util.function.IntConsumer;
import java.util.function.IntSupplier;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class 6К implements Тц$ж, AutoCloseable {
   Map queues;
   РЛ sorter;
   Set field_219095_c;
   Logger LOGGER;

   private _弟 getQueue(Г9 var1) {
      _弟 var2 = (_弟)this.queues.get(var1);
      if (var2 == null) {
         throw (IllegalArgumentException)诶У.pauseDevMode(new IllegalArgumentException("No queue for: " + var1));
      } else {
         return var2;
      }
   }

   public Г9 func_219087_a(Г9 var1, boolean var2) {
      return (Г9)this.sorter
         .func_213141_a(
            var3 -> new нМ$西(
                  0,
                  () -> {
                     this.getQueue(var1);
                     var3.enqueue(
                        Г9.inline(
                           "chunk priority sorter around " + var1.getName(),
                           var3xx -> this.func_219067_a(var1, var3xx.task, var3xx.chunkPos, var3xx.field_219430_c, var2)
                        )
                     );
                  }
               )
         )
         .join();
   }

   public _К/* $VF was: 6К*/(List var1, Executor var2, int var3) {
      this.queues = var1.stream().collect(Collectors.toMap(Function.identity(), var1x -> new _弟(var1x.getName() + "_queue", var3)));
      this.field_219095_c = Sets.newHashSet(var1);
      this.sorter = new РЛ(new нМ$ф(4), var2, "sorter");
   }

   public static 6К$ф func_219069_a(Runnable var0, long var1, IntSupplier var3) {
      return new 6К$ф(var1x -> () -> {
            var0.run();
            var1x.enqueue(фг.INSTANCE);
         }, var1, var3);
   }

   private void func_219067_a(Г9 var1, Function var2, long var3, IntSupplier var5, boolean var6) {
      this.sorter.enqueue(new нМ$西(2, () -> {
         _弟 var7 = this.getQueue(var1);
         int var8 = var5.getAsInt();
         var7.addTaskToChunk(Optional.of(var2), var3, var8);
         if (var6) {
            var7.addTaskToChunk(Optional.empty(), var3, var8);
         }

         if (this.field_219095_c.remove(var1)) {
            this.func_219078_a(var7, var1);
         }
      }));
   }

   @Override
   public void func_219066_a(ъС var1, IntSupplier var2, int var3, IntConsumer var4) {
      this.sorter.enqueue(new нМ$西(0, () -> {
         int var5 = var2.getAsInt();
         this.queues.values().forEach(var3xx -> var3xx.func_219407_a(var5, var1, var3));
         var4.accept(var3);
      }));
   }

   @Override
   public void close() {
      this.queues.keySet().forEach(Г9::close);
   }

   private void func_219074_a(Г9 var1, long var2, Runnable var4, boolean var5) {
      this.sorter.enqueue(new нМ$西(1, () -> {
         _弟 var6 = this.getQueue(var1);
         var6.clearChunkFromQueue(var2, var5);
         if (this.field_219095_c.remove(var1)) {
            this.func_219078_a(var6, var1);
         }

         var4.run();
      }));
   }

   public static 6К$ф func_219081_a(Тц var0, Runnable var1) {
      return func_219069_a(var1, var0.getPosition().asLong(), var0::func_219281_j);
   }

   public static void вн() {
      LOGGER = LogManager.getLogger();
   }

   public String func_225396_a() {
      return this.queues
            .entrySet()
            .stream()
            .map(
               var0 -> ((Г9)var0.getKey()).getName()
                     + "=["
                     + ((_弟)var0.getValue()).getLoadedChunks().stream().map(var0x -> var0x + ":" + new ъС(var0x)).collect(Collectors.joining(","))
                     + "]"
            )
            .collect(Collectors.joining(","))
         + ", s="
         + this.field_219095_c.size();
   }

   public static 6К$西 func_219073_a(Runnable var0, long var1, boolean var3) {
      return new 6К$西(var0, var1, var3);
   }

   public Г9 func_219091_a(Г9 var1) {
      return (Г9)this.sorter
         .func_213141_a(
            var2 -> new нМ$西(
                  0,
                  () -> var2.enqueue(
                        Г9.inline(
                           "chunk priority sorter around " + var1.getName(),
                           var2xx -> this.func_219074_a(var1, var2xx.field_219435_b, var2xx.field_219434_a, var2xx.field_219436_c)
                        )
                     )
               )
         )
         .join();
   }

   private void func_219078_a(_弟 var1, Г9 var2) {
      this.sorter.enqueue(new нМ$西(3, () -> {
         Stream var3 = var1.func_219417_a();
         if (var3 == null) {
            this.field_219095_c.add(var2);
         } else {
            诶У.gather(var3.<CompletableFuture>map(var1xx -> (CompletableFuture)var1xx.map(var2::func_213141_a, var0x -> {
                  var0x.run();
                  return CompletableFuture.completedFuture(фг.INSTANCE);
               })).collect(Collectors.toList())).thenAccept(var3x -> this.func_219078_a(var1, var2));
         }
      }));
   }
}
