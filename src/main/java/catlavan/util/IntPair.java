package catlavan.util;

public class IntPair implements McContextHolder {
   int second;
   int first;

   public int getSecond() {
      return this.second;
   }

   public IntPair(int var1, int var2) {
      this.first = var1;
      this.second = var2;
   }

   public int getFirst() {
      return this.first;
   }
}
