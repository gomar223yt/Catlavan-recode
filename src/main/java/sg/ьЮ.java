package sg;

import java.lang.constant.Constable;

enum ьЮ implements Constable, Comparable {
   int field_242682_d = 2;
   9Ы field_242683_e = OЯ.combineAndSimplify(OЯ.fullCube(), Лм.makeCuboidShape(2.0, 0.0, 2.0, 14.0, 16.0, 14.0), 弟3.ONLY_FIRST);

   @Override
   public boolean func_241854_a(йщ var1, O0 var2, цМ var3, 弟l var4) {
      return !OЯ.compare(var1.getRenderShape(var2, var3).project(var4), this.field_242683_e, 弟3.ONLY_SECOND);
   }
}
