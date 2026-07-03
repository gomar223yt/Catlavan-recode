package sg;

import catlavan.lib.optifine.Config;
import catlavan.network.PacketRunnable;
import com.google.common.collect.Queues;
import java.util.Queue;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.LockSupport;
import java.util.function.BooleanSupplier;
import java.util.function.Supplier;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public abstract class щГ implements AutoCloseable, Executor, Г9 {
   Queue queue = Queues.newConcurrentLinkedQueue();
   String name;
   int drivers;
   static Logger LOGGER;

   @Override
   public void execute(Runnable var1) {
      if (this.shouldDeferTasks()) {
         this.enqueue(this.wrapTask(var1));
      } else {
         var1.run();
      }
   }

   protected щГ(String var1) {
      this.name = var1;
   }

   public CompletableFuture supplyAsync(Supplier var1) {
      return this.shouldDeferTasks() ? CompletableFuture.supplyAsync(var1, this) : CompletableFuture.completedFuture(var1.get());
   }

   protected void drainTasks() {
      int var1 = Integer.MAX_VALUE;
      if (Config.isLazyChunkLoading() && this == 西ж.getInstance()) {
         var1 = this.getTaskCount();
      }

      while (this.driveOne()) {
         if (--var1 <= 0) {
            break;
         }
      }
   }

   public void driveUntil(BooleanSupplier var1) {
      this.drivers++;

      while (!var1.getAsBoolean()) {
         if (!this.driveOne()) {
            this.threadYieldPark();
         }
      }

      this.drivers--;
   }

   protected void dropTasks() {
      this.queue.clear();
   }

   protected boolean shouldDeferTasks() {
      return !this.isOnExecutionThread();
   }

   protected abstract Thread getExecutionThread();

   private double getChunkUpdateWeight(Runnable[] var1) {
      double var2 = 0.0;

      for (int var4 = 0; var4 < var1.length; var4++) {
         Runnable var5 = var1[var4];
         var2 += this.getChunkUpdateWeight(var5);
      }

      return var2;
   }

   private int getCount(Runnable[] var1, double var2) {
      double var4 = 0.0;

      for (int var6 = 0; var6 < var1.length; var6++) {
         Runnable var7 = var1[var6];
         var4 += this.getChunkUpdateWeight(var7);
         if (var4 > var2) {
            return var6 + 1;
         }
      }

      return var1.length;
   }

   protected abstract Runnable wrapTask(Runnable var1);

   public void enqueue(Runnable var1) {
      this.queue.add(var1);
      LockSupport.unpark(this.getExecutionThread());
   }

   protected boolean driveOne() {
      Runnable var1 = (Runnable)this.queue.peek();
      if (var1 == null) {
         return false;
      } else if (this.drivers == 0 && !this.canRun(var1)) {
         return false;
      } else {
         this.run((Runnable)this.queue.remove());
         return true;
      }
   }

   public CompletableFuture runAsync(Runnable var1) {
      if (this.shouldDeferTasks()) {
         return this.deferTask(var1);
      } else {
         var1.run();
         return CompletableFuture.completedFuture((Void)null);
      }
   }

   @Override
   public String getName() {
      return this.name;
   }

   private double getChunkUpdateWeight(Runnable var1) {
      if (var1 instanceof PacketRunnable) {
         PacketRunnable var2 = (PacketRunnable)var1;
         Вя var3 = var2.getPacket();
         if (var3 instanceof рO) {
            return 1.0;
         }

         if (var3 instanceof ДЩ) {
            return 0.2;
         }

         if (var3 instanceof Iп) {
            return 2.6;
         }
      }

      return 0.0;
   }

   public static void Шl() {
      LOGGER = LogManager.getLogger();
   }

   public void runImmediately(Runnable var1) {
      if (!this.isOnExecutionThread()) {
         this.deferTask(var1).join();
      } else {
         var1.run();
      }
   }

   protected void run(Runnable var1) {
      var1.run();
   }

   protected abstract boolean canRun(Runnable var1);

   private CompletableFuture deferTask(Runnable var1) {
      return CompletableFuture.supplyAsync(() -> {
         var1.run();
         return null;
      }, this);
   }

   private int getTaskCount() {
      if (this.queue.isEmpty()) {
         return 0;
      } else {
         Runnable[] var1 = this.queue.toArray(new Runnable[this.queue.size()]);
         double var2 = this.getChunkUpdateWeight(var1);
         if (var2 < 5.0) {
            return Integer.MAX_VALUE;
         } else {
            int var4 = var1.length;
            int var5 = Math.max(Config.getCurrentFps(), 1);
            double var6 = (double)(var4 * 10 / var5);
            return this.getCount(var1, var6);
         }
      }
   }

   public boolean isOnExecutionThread() {
      return Thread.currentThread() == this.getExecutionThread();
   }

   protected void threadYieldPark() {
      Thread.yield();
      LockSupport.parkNanos("waiting for tasks", 100000L);
   }

   public int getQueueSize() {
      return this.queue.size();
   }
}
