package sg;

import com.google.common.collect.AbstractIterator;
import java.util.Iterator;

class цМ$ж extends AbstractIterator implements Iterator {
   int totalAmount;
   int val$l;
   int val$i;
   int val$j;
   цМ$Л mutablePos;
   int val$x1;
   int val$y1;
   int val$z1;

   protected цМ computeNext() {
      if (this.totalAmount == this.val$l) {
         return (цМ)this.endOfData();
      } else {
         int var1 = this.totalAmount % this.val$i;
         int var2 = this.totalAmount / this.val$i;
         int var3 = var2 % this.val$j;
         int var4 = var2 / this.val$j;
         this.totalAmount++;
         return this.mutablePos.setPos(this.val$x1 + var1, this.val$y1 + var3, this.val$z1 + var4);
      }
   }

   цМ$ж(int var1, int var2, int var3, int var4, int var5, int var6) {
      this.val$l = var1;
      this.val$i = var2;
      this.val$j = var3;
      this.val$x1 = var4;
      this.val$y1 = var5;
      this.val$z1 = var6;
      super();
      this.mutablePos = new цМ$Л();
   }
}
