package sg;

import java.util.BitSet;

public class ДС {
   BitSet field_227118_a_ = new BitSet();

   public void func_227121_b_(int var1, int var2) {
      this.field_227118_a_.clear(var1, var1 + var2);
   }

   public int func_227119_a_(int var1) {
      int var2 = 0;

      while (true) {
         int var3 = this.field_227118_a_.nextClearBit(var2);
         int var4 = this.field_227118_a_.nextSetBit(var3);
         if (var4 == -1 || var4 - var3 >= var1) {
            this.func_227120_a_(var3, var1);
            return var3;
         }

         var2 = var4;
      }
   }

   public void func_227120_a_(int var1, int var2) {
      this.field_227118_a_.set(var1, var1 + var2);
   }
}
