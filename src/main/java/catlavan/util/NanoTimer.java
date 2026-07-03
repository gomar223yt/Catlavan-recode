package catlavan.util;

import catlavan.module.render.LagMeter;
import java.util.function.Supplier;

public class NanoTimer implements Supplier {
   long startTime = 0L;
   long accumulatedTime = 0L;

   public void stop() {
      if (LagMeter.active && this.startTime != 0L) {
         this.accumulatedTime = this.accumulatedTime + (System.nanoTime() - this.startTime);
         this.startTime = 0L;
      }
   }

   public void start() {
      if (LagMeter.active && this.startTime == 0L) {
         this.startTime = System.nanoTime();
      }
   }

   private void reset() {
      this.accumulatedTime = 0L;
      this.startTime = 0L;
   }
}
