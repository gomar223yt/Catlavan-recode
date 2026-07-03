package sg;

public class l9 implements Comparable {
   long[] values;
   int count;
   int index;

   public l9(int var1) {
      this.values = new long[var1];
   }

   public long nextValue(long var1) {
      if (this.count < this.values.length) {
         this.count++;
      }

      this.values[this.index] = var1;
      this.index = (this.index + 1) % this.values.length;
      long var3 = Long.MAX_VALUE;
      long var5 = Long.MIN_VALUE;
      long var7 = 0L;

      for (int var9 = 0; var9 < this.count; var9++) {
         long var10 = this.values[var9];
         var7 += var10;
         var3 = Math.min(var3, var10);
         var5 = Math.max(var5, var10);
      }

      if (this.count > 2) {
         var7 -= var3 + var5;
         return var7 / (long)(this.count - 2);
      } else {
         return var7 > 0L ? (long)this.count / var7 : 0L;
      }
   }
}
