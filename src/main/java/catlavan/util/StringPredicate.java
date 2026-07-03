package catlavan.util;

import java.util.function.Predicate;

public class StringPredicate implements Predicate {
   public StringPredicate(String var1) {
      this.ФФ = var1;
   }

   public String getValue() {
      return this.ФФ;
   }

   public void setValue(String var1) {
      this.ФФ = var1;
   }
}
