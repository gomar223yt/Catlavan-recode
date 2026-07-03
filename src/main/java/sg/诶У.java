package sg;

import com.google.common.collect.Iterators;
import com.google.common.collect.Lists;
import com.google.common.util.concurrent.MoreExecutors;
import com.mojang.datafixers.DataFixUtils;
import com.mojang.datafixers.DSL.TypeReference;
import com.mojang.datafixers.types.Type;
import com.mojang.serialization.DataResult;
import it.unimi.dsi.fastutil.Hash.Strategy;
import java.io.File;
import java.lang.management.ManagementFactory;
import java.lang.management.RuntimeMXBean;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.Random;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.ForkJoinPool.ForkJoinWorkerThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import java.util.function.LongSupplier;
import java.util.function.Supplier;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class 诶У implements ForkJoinWorkerThreadFactory {
   static AtomicInteger NEXT_SERVER_WORKER_ID;
   static Logger LOGGER;
   Exception exceptionOpenUrl;
   static ExecutorService SERVER_EXECUTOR;
   static ExecutorService RENDERING_SERVICE;
   static ExecutorService CAPE_EXECUTOR;
   static ExecutorService BOOTSTRAP_SERVICE;
   static LongSupplier nanoTimeSupplier;
   UUID DUMMY_UUID;

   private static boolean func_244365_a(BooleanSupplier... var0) {
      for (BooleanSupplier var4 : var0) {
         if (!var4.getAsBoolean()) {
            LOGGER.warn("Failed to execute {}", var4);
            return false;
         }
      }

      return true;
   }

   private static void printException(Thread var0, Throwable var1) {
      pauseDevMode(var1);
      if (var1 instanceof CompletionException) {
         var1 = var1.getCause();
      }

      if (var1 instanceof 衣诶) {
         з8.printToSYSOUT(((衣诶)var1).getCrashReport().getCompleteReport());
         System.exit(-1);
      }

      LOGGER.error(String.format("Caught exception in thread %s", var0), var1);
   }

   public static Collector toMapCollector() {
      return Collectors.toMap(Entry::getKey, Entry::getValue);
   }

   public static String getMessage(Throwable var0) {
      if (var0.getCause() != null) {
         return getMessage(var0.getCause());
      } else {
         return var0.getMessage() != null ? var0.getMessage() : var0.toString();
      }
   }

   public static CompletableFuture completedExceptionallyFuture(Throwable var0) {
      CompletableFuture var1 = new CompletableFuture();
      var1.completeExceptionally(var0);
      return var1;
   }

   public static Object getRandomObject(Object[] var0, Random var1) {
      return var0[var1.nextInt(var0.length)];
   }

   public static void func_240984_a_(Path var0, Path var1, Path var2) {
      Path var3 = var0.relativize(var2);
      Path var4 = var1.resolve(var3);
      Files.copy(var2, var4);
   }

   public static Optional acceptOrElse(Optional var0, Consumer var1, Runnable var2) {
      if (var0.isPresent()) {
         var1.accept(var0.get());
      } else {
         var2.run();
      }

      return var0;
   }

   public static Object getElementAfter(Iterable var0, Object var1) {
      Iterator var2 = var0.iterator();
      Object var3 = var2.next();
      if (var1 != null) {
         Object var4 = var3;

         while (var4 != var1) {
            if (var2.hasNext()) {
               var4 = var2.next();
            }
         }

         if (var2.hasNext()) {
            return var2.next();
         }
      }

      return var3;
   }

   private static Type attemptDataFixInternal(TypeReference var0, String var1) {
      Object var2 = null;
      return ЙО.getDataFixer().getSchema(DataFixUtils.makeKey(Тщ.getVersion().getWorldVersion())).getChoiceType(var0, var1);
   }

   public static long millisecondsSinceEpoch() {
      return Instant.now().toEpochMilli();
   }

   private static ExecutorService startThreadedService() {
      return Executors.newCachedThreadPool(var0 -> {
         Thread var1 = new Thread(var0);
         var1.setName("IO-Worker-" + NEXT_SERVER_WORKER_ID.getAndIncrement());
         var1.setUncaughtExceptionHandler(诶У::printException);
         return var1;
      });
   }

   private static BooleanSupplier func_244362_a(Path var0) {
      return new ХГ(var0);
   }

   private static ExecutorService createNamedService(String var0) {
      int var1 = УХ.clamp(Runtime.getRuntime().availableProcessors() - 1, 1, 7);
      Object var2;
      if (var1 <= 0) {
         var2 = MoreExecutors.newDirectExecutorService();
      } else {
         var2 = new ForkJoinPool(var1, var1x -> {
            т弟 var2x = new т弟(var1x);
            var2x.setName("Worker-" + var0 + "-" + NEXT_SERVER_WORKER_ID.getAndIncrement());
            return var2x;
         }, 诶У::printException, true);
      }

      return (ExecutorService)var2;
   }

   public static void func_240994_l_() {
      _l var0 = new _l("Timer hack thread");
      var0.setDaemon(true);
      var0.setUncaughtExceptionHandler(new Эц(LOGGER));
      var0.start();
   }

   public static String getValueName(ЩФ var0, Object var1) {
      return var0.getName((Comparable)var1);
   }

   public static DataResult validateIntStreamSize(IntStream var0, int var1) {
      int[] var2 = var0.limit((long)(var1 + 1)).toArray();
      if (var2.length != var1) {
         String var3 = "Input is not a list of " + var1 + " ints";
         return var2.length >= var1 ? DataResult.error(var3, Arrays.copyOf(var2, var1)) : DataResult.error(var3);
      } else {
         return DataResult.success(var2);
      }
   }

   private static BooleanSupplier func_244366_b(Path var0) {
      return new ъ必(var0);
   }

   public static Object getLast(List var0) {
      return var0.get(var0.size() - 1);
   }

   public static Exception getExceptionOpenUrl() {
      return exceptionOpenUrl;
   }

   public static int func_240980_a_(String var0, int var1, int var2) {
      int var3 = var0.length();
      if (var2 >= 0) {
         for (int var4 = 0; var1 < var3 && var4 < var2; var4++) {
            if (Character.isHighSurrogate(var0.charAt(var1++)) && var1 < var3 && Character.isLowSurrogate(var0.charAt(var1))) {
               var1++;
            }
         }
      } else {
         for (int var5 = var2; var1 > 0 && var5 < 0; var5++) {
            var1--;
            if (Character.isLowSurrogate(var0.charAt(var1)) && var1 > 0 && Character.isHighSurrogate(var0.charAt(var1 - 1))) {
               var1--;
            }
         }
      }

      return var1;
   }

   public static String makeTranslationKey(String var0, до var1) {
      return var1 == null ? var0 + ".unregistered_sadface" : var0 + "." + var1.getNamespace() + "." + var1.getPath().replace('/', '.');
   }

   public static Executor getServerExecutor() {
      return SERVER_EXECUTOR;
   }

   private static void shutdownService(ExecutorService var0) {
      var0.shutdown();
      boolean var1 = var0.awaitTermination(3L, TimeUnit.SECONDS);
      if (!var1) {
         var0.shutdownNow();
      }
   }

   public static Runnable namedRunnable(Runnable var0, Supplier var1) {
      return var0;
   }

   private static BooleanSupplier func_244363_a(Path var0, Path var1) {
      return new 5Х(var0, var1);
   }

   public static void shutdown() {
      shutdownService(SERVER_EXECUTOR);
      shutdownService(RENDERING_SERVICE);
      shutdownService(CAPE_EXECUTOR);
   }

   public static CompletableFuture gather(List var0) {
      ArrayList var1 = Lists.newArrayListWithCapacity(var0.size());
      CompletableFuture[] var2 = new CompletableFuture[var0.size()];
      CompletableFuture var3 = new CompletableFuture();
      var0.forEach(var3x -> {
         int var4 = var1.size();
         var1.add(null);
         var2[var4] = var3x.whenComplete((var3xx, var4x) -> {
            if (var4x != null) {
               var3.completeExceptionally(var4x);
            } else {
               var1.set(var4, var3xx);
            }
         });
      });
      return CompletableFuture.allOf(var2).applyToEither(var3, var1x -> var1);
   }

   public static String func_244361_a(String var0, дУ var1) {
      return var0.toLowerCase(Locale.ROOT)
         .chars()
         .mapToObj(var1x -> var1.test((char)var1x) ? Character.toString((char)var1x) : "_")
         .collect(Collectors.joining());
   }

   public static Object getElementBefore(Iterable var0, Object var1) {
      Iterator var2 = var0.iterator();
      Object var3 = null;

      while (var2.hasNext()) {
         Object var4 = var2.next();
         if (var4 == var1) {
            if (var3 == null) {
               var3 = var2.hasNext() ? Iterators.getLast(var2) : var1;
            }
            break;
         }

         var3 = var4;
      }

      return var3;
   }

   public static Type attemptDataFix(TypeReference var0, String var1) {
      return !Тщ.useDatafixers ? null : attemptDataFixInternal(var0, var1);
   }

   public static Executor getRenderingService() {
      return RENDERING_SERVICE;
   }

   public static Consumer func_240982_a_(String var0, Consumer var1) {
      return var2 -> var1.accept(var0 + var2);
   }

   public static ExecutorService getCapeExecutor() {
      return CAPE_EXECUTOR;
   }

   public static Executor getBootstrapService() {
      return BOOTSTRAP_SERVICE;
   }

   public static void toRuntimeException(Throwable var0) {
      throw var0 instanceof RuntimeException ? (RuntimeException)var0 : new RuntimeException(var0);
   }

   private static boolean func_244359_a(int var0, String var1, BooleanSupplier... var2) {
      for (int var3 = 0; var3 < var0; var3++) {
         if (func_244365_a(var2)) {
            return true;
         }

         LOGGER.error("Failed to {}, retrying {}/{}", var1, var3, var0);
      }

      LOGGER.error("Failed to {}, aborting, progress might be lost", var1);
      return false;
   }

   public static long nanoTime() {
      return nanoTimeSupplier.getAsLong();
   }

   public static void backupThenUpdate(File var0, File var1, File var2) {
      func_244364_a(var0.toPath(), var1.toPath(), var2.toPath());
   }

   private static BooleanSupplier func_244367_c(Path var0) {
      return new 69(var0);
   }

   public static Object make(Supplier var0) {
      return var0.get();
   }

   public static эЙ getOSType() {
      String var0 = System.getProperty("os.name").toLowerCase(Locale.ROOT);
      if (var0.contains("win")) {
         return эЙ.WINDOWS;
      } else if (var0.contains("mac")) {
         return эЙ.OSX;
      } else if (var0.contains("solaris")) {
         return эЙ.SOLARIS;
      } else if (var0.contains("sunos")) {
         return эЙ.SOLARIS;
      } else if (var0.contains("linux")) {
         return эЙ.LINUX;
      } else {
         return var0.contains("unix") ? эЙ.LINUX : эЙ.UNKNOWN;
      }
   }

   public static Strategy identityHashStrategy() {
      return ЛЖ.INSTANCE;
   }

   public static long milliTime() {
      return nanoTime() / 1000000L;
   }

   public static Throwable pauseDevMode(Throwable var0) {
      if (Тщ.developmentMode) {
         LOGGER.error("Trying to throw a fatal exception, pausing in IDE", var0);

         while (true) {
            Thread.sleep(1000L);
            LOGGER.error("paused");
         }
      }

      return var0;
   }

   public static void func_244364_a(Path var0, Path var1, Path var2) {
      byte var3 = 10;
      if ((!Files.exists(var0) || func_244359_a(10, "create backup " + var2, func_244362_a(var2), func_244363_a(var0, var2), func_244367_c(var2)))
         && func_244359_a(10, "remove old " + var0, func_244362_a(var0), func_244366_b(var0))
         && !func_244359_a(10, "replace " + var0 + " with " + var1, func_244363_a(var1, var0), func_244367_c(var0))) {
         func_244359_a(10, "restore " + var0 + " from " + var2, func_244363_a(var2, var0), func_244367_c(var0));
      }
   }

   public static void юlк() {
      NEXT_SERVER_WORKER_ID = new AtomicInteger(1);
      BOOTSTRAP_SERVICE = createNamedService("Bootstrap");
      SERVER_EXECUTOR = createNamedService("Main");
      RENDERING_SERVICE = startThreadedService();
      nanoTimeSupplier = System::nanoTime;
      DUMMY_UUID = new UUID(0L, 0L);
      LOGGER = LogManager.getLogger();
      CAPE_EXECUTOR = createNamedService("Cape");
   }

   public static Object make(Object var0, Consumer var1) {
      var1.accept(var0);
      return var0;
   }

   public static void setExceptionOpenUrl(Exception var0) {
      exceptionOpenUrl = var0;
   }

   public static int getRandomInt(int[] var0, Random var1) {
      return var0[var1.nextInt(var0.length)];
   }

   public static Stream getJvmFlags() {
      RuntimeMXBean var0 = ManagementFactory.getRuntimeMXBean();
      return var0.getInputArguments().stream().filter(var0x -> var0x.startsWith("-X"));
   }

   public static Stream streamOptional(Optional var0) {
      return var0.isPresent() ? Stream.of(var0.get()) : Stream.empty();
   }
}
