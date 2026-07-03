package catlavan.util;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Predicate;

final class PredicateWithCache implements Predicate {
   static int SENTINEL_VALUE = Integer.MIN_VALUE;
   int state = SENTINEL_VALUE;
   Map cache = new HashMap();

   private PredicateWithCache() {
   }
}
