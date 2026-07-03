package sg;

import com.google.common.collect.Maps;
import com.mojang.datafixers.util.Either;
import java.io.File;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Function;
import java.util.function.Supplier;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Чэ implements AutoCloseable {
   AtomicBoolean field_227082_c_ = new AtomicBoolean();
   РЛ field_235969_c_;
   Map field_227085_f_ = Maps.newLinkedHashMap();
   Ер field_227084_e_;
   Logger LOGGER;

   @Override
   public void close() {
      if (this.field_227082_c_.compareAndSet(false, true)) {
         CompletableFuture var1 = this.field_235969_c_.func_213141_a(var0 -> new нМ$西(Чэ$ф.HIGH.ordinal(), () -> var0.enqueue(фг.INSTANCE)));
         var1.join();
         this.field_235969_c_.close();
         this.field_227085_f_.forEach(this::func_227091_a_);
         this.field_227085_f_.clear();
         this.field_227084_e_.close();
      }
   }

   protected Чэ(File var1, boolean var2, String var3) {
      this.field_227084_e_ = new Ер(var1, var2);
      this.field_235969_c_ = new РЛ(new нМ$ф(Чэ$ф.values().length), 诶У.getRenderingService(), "IOWorker-" + var3);
   }

   public ЛЛ func_227090_a_(ъС var1) {
      CompletableFuture var2 = this.func_235975_a_(() -> {
         Чэ$西 var2x = (Чэ$西)this.field_227085_f_.get(var1);
         if (var2x != null) {
            return Either.left(var2x.field_227113_a_);
         } else {
            ЛЛ var3 = this.field_227084_e_.readChunk(var1);
            return Either.left(var3);
         }
      });
      return (ЛЛ)var2.join();
   }

   private void func_235978_b_() {
      Iterator var1 = this.field_227085_f_.entrySet().iterator();
      if (var1.hasNext()) {
         Entry var2 = (Entry)var1.next();
         var1.remove();
         this.func_227091_a_((ъС)var2.getKey(), (Чэ$西)var2.getValue());
         this.func_235982_c_();
      }
   }

   private void func_235982_c_() {
      this.field_235969_c_.enqueue(new нМ$西(Чэ$ф.LOW.ordinal(), this::func_235978_b_));
   }

   public CompletableFuture func_227093_a_(ъС var1, ЛЛ var2) {
      return this.func_235975_a_(() -> {
         Чэ$西 var3 = this.field_227085_f_.computeIfAbsent(var1, var1xx -> new Чэ$西(var2));
         var3.field_227113_a_ = var2;
         return Either.left(var3.field_227114_b_);
      }).thenCompose(Function.identity());
   }

   private void func_227091_a_(ъС var1, Чэ$西 var2) {
      this.field_227084_e_.writeChunk(var1, var2.field_227113_a_);
      var2.field_227114_b_.complete((Void)null);
   }

   public CompletableFuture func_227088_a_() {
      CompletableFuture var1 = this.func_235975_a_(
            () -> Either.left(
                  CompletableFuture.allOf(this.field_227085_f_.values().stream().map(var0 -> var0.field_227114_b_).toArray(CompletableFuture[]::new))
               )
         )
         .thenCompose(Function.identity());
      return var1.thenCompose(var1x -> this.func_235975_a_(() -> {
            this.field_227084_e_.func_235987_a_();
            return Either.left((Void)null);
         }));
   }

   private CompletableFuture func_235975_a_(Supplier var1) {
      return this.field_235969_c_.func_233528_c_(var2 -> new нМ$西(Чэ$ф.HIGH.ordinal(), () -> {
            if (!this.field_227082_c_.get()) {
               var2.enqueue((Either)var1.get());
            }

            this.func_235982_c_();
         }));
   }

   public static void цЭК() {
      LOGGER = LogManager.getLogger();
   }
}
