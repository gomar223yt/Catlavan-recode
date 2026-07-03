package sg;

import com.google.common.collect.Iterables;
import java.lang.constant.Constable;
import java.util.List;

enum иж implements Constable, Comparable {
   private иж(String var3) {
   }

   @Override
   public void runAction(衣弟 var1, й2 var2, List var3) {
      var2.func_218076_b(var1, ((衣弟)Iterables.getLast(var3))::copy);
   }
}
