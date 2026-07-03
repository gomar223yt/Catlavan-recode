package catlavan.util;

import java.util.function.Consumer;

public class Timer implements Consumer {
   long lastMS = System.currentTimeMillis();

   public boolean hasElapsedReset(long var1, boolean var3) {
      if (System.currentTimeMillis() - this.lastMS > var1) {
         if (var3) {
            this.reset();
         }

         return true;
      } else {
         return false;
      }
   }

   public void setLastMs(long var1) {
      this.lastMS = var1;
   }

   public boolean hasElapsed(long var1) {
      return System.currentTimeMillis() - this.lastMS > var1;
   }

   public long getElapsed() {
      return System.currentTimeMillis() - this.lastMS;
   }

   public long method7537() {
      return this.lastMS;
   }

   public void reset() {
      this.lastMS = System.currentTimeMillis();
   }

   public void resetAlt() {
      this.lastMS = System.currentTimeMillis();
   }
}
