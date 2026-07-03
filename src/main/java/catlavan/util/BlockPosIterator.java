package catlavan.util;

import com.google.common.collect.AbstractIterator;
import java.util.Iterator;

class BlockPosIterator extends AbstractIterator implements Iterator {
   MutableBlockPos current;
   NodeRange bounds;

   protected Object computeNext() {
      if (this.current == null) {
         this.current = new MutableBlockPos(this.bounds.start.getX(), this.bounds.start.getY(), this.bounds.start.getZ(), 3);
         return this.current;
      } else if (this.current.equals(this.bounds.end)) {
         return (MutableBlockPos)this.endOfData();
      } else {
         int var1 = this.current.getX();
         int var2 = this.current.getY();
         int var3 = this.current.getZ();
         if (var1 < this.bounds.end.getX()) {
            var1++;
         } else if (var3 < this.bounds.end.getZ()) {
            var1 = this.bounds.start.getX();
            var3++;
         } else if (var2 < this.bounds.end.getY()) {
            var1 = this.bounds.start.getX();
            var3 = this.bounds.start.getZ();
            var2++;
         }

         this.current.method1687(var1, var2, var3);
         return this.current;
      }
   }

   BlockPosIterator(NodeRange var1) {
      this.bounds = var1;
      super();
      this.current = null;
   }
}
