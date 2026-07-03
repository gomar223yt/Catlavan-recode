package catlavan.util;

import catlavan.event.Event;
import java.util.concurrent.ThreadFactory;

public class ThreadPoolConfig extends Event implements ThreadFactory {
   int maxThreads;
   int currentIndex;
   boolean daemon;

   public int getMaxThreads() {
      return this.maxThreads;
   }

   public ThreadPoolConfig(int var1, int var2, boolean var3) {
      this.currentIndex = var1;
      this.maxThreads = var2;
      this.daemon = var3;
   }

   public int getCurrentIndex() {
      return this.currentIndex;
   }

   public boolean isDaemon() {
      return this.daemon;
   }

   public boolean isFirst() {
      return this.currentIndex == 0;
   }

   public boolean isLast() {
      return this.currentIndex + 1 >= this.maxThreads;
   }
}
