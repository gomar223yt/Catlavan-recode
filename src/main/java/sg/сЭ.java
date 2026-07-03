package sg;

import java.util.function.Function;

class сЭ implements Function {
   int min;
   int max;
   ыо spanFacing;
   int anchor;

   public void expand(int var1) {
      if (var1 < this.min) {
         this.min = var1;
      } else if (var1 > this.max) {
         this.max = var1;
      }
   }

   public сЭ(ыо var1, int var2, int var3) {
      this.spanFacing = var1;
      this.min = var2;
      this.max = var2;
      this.anchor = var3;
   }

   public int getMin() {
      return this.min;
   }

   public ыо getFacing() {
      return this.spanFacing;
   }

   public int getMax() {
      return this.max;
   }

   public int getAnchor() {
      return this.anchor;
   }
}
