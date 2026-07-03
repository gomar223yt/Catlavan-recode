package catlavan.util;

import catlavan.event.Event;
import sg.ЪЮ;

public class ObjectRunnable extends Event implements Runnable {
   ЪЮ target;

   public ObjectRunnable(ЪЮ var1) {
      this.target = var1;
   }
}
