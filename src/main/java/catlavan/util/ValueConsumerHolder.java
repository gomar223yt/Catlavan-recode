package catlavan.util;

import catlavan.event.Event;
import sg.Ды;

public class ValueConsumerHolder extends Event implements McContextHolder {
   public ValueConsumerHolder(Ды var1) {
      this.а = var1;
   }

   public void setValue(Ды var1) {
      this.а = var1;
   }

   public Ды getValue() {
      return this.а;
   }
}
