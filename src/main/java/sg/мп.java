package sg;

public interface мп extends 弟Ы {
   @Override
   default int pickRandom(int var1, int var2, int var3, int var4) {
      int var5 = this.random(4);
      if (var5 == 0) {
         return var1;
      } else if (var5 == 1) {
         return var2;
      } else {
         return var5 == 2 ? var3 : var4;
      }
   }

   @Override
   default int pickRandom(int var1, int var2) {
      return this.random(2) == 0 ? var1 : var2;
   }

   @Override
   default 9ч makeArea(П5 var1, 9ч var2, 9ч var3) {
      return this.makeArea(var1);
   }

   @Override
   void setPosition(long var1, long var3);

   @Override
   default 9ч makeArea(П5 var1, 9ч var2) {
      return this.makeArea(var1);
   }

   @Override
   9ч makeArea(П5 var1);
}
