package sg;

import java.lang.constant.Constable;

public enum Ыф implements Constable, Comparable, аы, ЭТ, ът, 50 {
   Ыф[] $VALUES;
   Ыф INSTANCE;

   @Override
   public int apply(弟Ы var1, int var2) {
      return var1.random(10) == 0 && var2 == 21 ? 168 : var2;
   }

   public static void ЯП() {
      INSTANCE = new Ыф();
      $VALUES = $values();
   }
}
