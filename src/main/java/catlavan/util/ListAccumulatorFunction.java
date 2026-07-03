package catlavan.util;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

class ListAccumulatorFunction implements Function {
   List accumulated = new ArrayList();
   int index = 0;
   List field_ilList;

   private ListAccumulatorFunction(List var1) {
      this.field_ilList = var1;
   }
}
