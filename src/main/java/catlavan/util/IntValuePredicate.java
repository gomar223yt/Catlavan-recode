package catlavan.util;

import catlavan.event.Event;
import java.util.function.Predicate;

public class IntValuePredicate extends Event implements Predicate {
   int value;

   public IntValuePredicate(int var1) {
      this.value = var1;
   }

   public int getValue() {
      return this.value;
   }
}
