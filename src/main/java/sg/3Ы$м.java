package sg;

import java.lang.constant.Constable;

enum 3Ы$м implements Constable, Comparable {
   3Ы BREAKABLE;

   @Override
   public boolean canEnchantItem(ф9 var1) {
      return var1 instanceof М0 || Лм.getBlockFromItem(var1) instanceof М0 || BREAKABLE.canEnchantItem(var1);
   }
}
