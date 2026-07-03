package sg;

import java.lang.constant.Constable;

enum л2 implements Constable, Comparable {
   int field_242680_d = 1;
   9Ы field_242681_e = Лм.makeCuboidShape(7.0, 0.0, 7.0, 9.0, 10.0, 9.0);

   @Override
   public boolean func_241854_a(йщ var1, O0 var2, цМ var3, 弟l var4) {
      return !OЯ.compare(var1.getRenderShape(var2, var3).project(var4), this.field_242681_e, 弟3.ONLY_SECOND);
   }
}
