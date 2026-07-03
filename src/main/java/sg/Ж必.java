package sg;

import java.lang.constant.Constable;

public class Ж必 extends ТЙ implements Constable, Comparable {
   int duration;

   public Ж必(int var1, double var2, ъЬ var4) {
      super(var1, var2, var4);
   }

   public Ж必(int var1, double var2) {
      super(var1, var2);
   }

   @Override
   protected double _/* $VF was: 8*/(double var1) {
      double var3 = var1 / (double)this.duration;
      return 1.0 - (var3 - 1.0) * (var3 - 1.0);
   }
}
