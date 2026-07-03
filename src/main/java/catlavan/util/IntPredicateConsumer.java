package catlavan.util;

import catlavan.event.Event;
import java.util.function.Predicate;

public class IntPredicateConsumer extends Event implements Predicate {
   int value;

   public IntPredicateConsumer(int var1) {
      this.value = var1;
   }
}
