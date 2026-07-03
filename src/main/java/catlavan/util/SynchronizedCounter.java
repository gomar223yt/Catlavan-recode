package catlavan.util;

import java.util.function.Supplier;

public class SynchronizedCounter implements Supplier {
   int current;
   int initialValue;

   public synchronized int getAndIncrement() {
      return this.current++;
   }

   public int get() {
      return this.current;
   }

   public SynchronizedCounter(int var1) {
      this.initialValue = var1;
      this.current = var1;
   }

   public synchronized void reset() {
      this.current = this.initialValue;
   }
}
