package sg;

import com.google.common.collect.ImmutableMap;

public class _п extends Юо {
   public _п() {
      super(ImmutableMap.of(кы.HEARD_BELL_TIME, ро.VALUE_PRESENT));
   }

   @Override
   protected void startExecuting(Oм var1, ск var2, long var3) {
      ЭО var5 = var2.getBrain();
      2Е var6 = var1.findRaid(var2.getPosition());
      if (var6 == null) {
         var5.switchTo(必б.HIDE);
      }
   }
}
