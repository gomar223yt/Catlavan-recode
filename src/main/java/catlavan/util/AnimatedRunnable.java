package catlavan.util;

import catlavan.event.Event;
import sg.ф9;

public class AnimatedRunnable extends Event implements Runnable {
   float progress;
   ф9 target;

   public void method7784(float var1) {
      this.progress = var1;
   }

   public AnimatedRunnable(ф9 var1) {
      this.target = var1;
   }
}
