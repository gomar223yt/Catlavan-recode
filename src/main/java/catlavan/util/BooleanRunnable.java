package catlavan.util;

import catlavan.event.Event;

public class BooleanRunnable extends Event implements Runnable {
   boolean value;

   public BooleanRunnable(boolean var1) {
      this.value = var1;
   }

   public boolean getValue() {
      return this.value;
   }
}
