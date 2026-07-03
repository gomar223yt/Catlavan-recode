package catlavan.event;

import java.util.function.Consumer;

public class Event implements Consumer {
   boolean cancelled;

   public boolean isCancelled() {
      return this.cancelled;
   }

   public void setCancelled(boolean var1) {
      this.cancelled = var1;
   }
}
