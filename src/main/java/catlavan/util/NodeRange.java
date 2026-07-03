package catlavan.util;

import java.util.Iterator;
import sg.цМ;

class NodeRange implements Iterable {
   цМ start;
   цМ end;

   @Override
   public Iterator iterator() {
      return new BlockPosIterator(this);
   }

   NodeRange(цМ var1, цМ var2) {
      this.start = var1;
      this.end = var2;
      super();
   }
}
