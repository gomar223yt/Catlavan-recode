package sg;

import it.unimi.dsi.fastutil.ints.Int2BooleanFunction;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class РЛ implements AutoCloseable, Г9, Runnable {
   AtomicInteger flags = new AtomicInteger(0);
   нМ queue;
   String name;
   Executor delegate;
   Logger LOGGER;

   private boolean shouldSchedule() {
      return (this.flags.get() & 1) != 0 ? false : !this.queue.isEmpty();
   }

   public static РЛ create(Executor var0, String var1) {
      return new РЛ(new нМ$Л(new ConcurrentLinkedQueue()), var0, var1);
   }

   @Override
   public void run() {
      this.driveWhile(var0 -> var0 == 0);
      this.clearActive();
      this.reschedule();
   }

   @Override
   public String toString() {
      return this.name + " " + this.flags.get() + " " + this.queue.isEmpty();
   }

   private void reschedule() {
      if (this.shouldSchedule() && this.setActive()) {
         this.delegate.execute(this);
      }
   }

   private boolean setActive() {
      int var1;
      do {
         var1 = this.flags.get();
         if ((var1 & 3) != 0) {
            return false;
         }
      } while (!this.flags.compareAndSet(var1, var1 | 2));

      return true;
   }

   @Override
   public String getName() {
      return this.name;
   }

   private boolean isActive() {
      return (this.flags.get() & 2) != 0;
   }

   private int driveWhile(Int2BooleanFunction var1) {
      int var2 = 0;

      while (var1.get(var2) && this.driveOne()) {
         var2++;
      }

      return var2;
   }

   private void clearActive() {
      int var1;
      do {
         var1 = this.flags.get();
      } while (!this.flags.compareAndSet(var1, var1 & -3));
   }

   public static void йс() {
      LOGGER = LogManager.getLogger();
   }

   private boolean driveOne() {
      if (!this.isActive()) {
         return false;
      } else {
         Runnable var1 = (Runnable)this.queue.poll();
         if (var1 == null) {
            return false;
         } else {
            String var2;
            Thread var3;
            if (Тщ.developmentMode) {
               var3 = Thread.currentThread();
               var2 = var3.getName();
               var3.setName(this.name);
            } else {
               var3 = null;
               var2 = null;
            }

            var1.run();
            if (var3 != null) {
               var3.setName(var2);
            }

            return true;
         }
      }
   }

   @Override
   public void enqueue(Object var1) {
      this.queue.enqueue(var1);
      this.reschedule();
   }

   public РЛ(нМ var1, Executor var2, String var3) {
      this.delegate = var2;
      this.queue = var1;
      this.name = var3;
   }

   @Override
   public void close() {
      int var1;
      do {
         var1 = this.flags.get();
      } while (!this.flags.compareAndSet(var1, var1 | 1));
   }
}
