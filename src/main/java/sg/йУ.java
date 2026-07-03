package sg;

import java.lang.constant.Constable;

public enum йУ implements Constable, Comparable {
   йУ[] $VALUES;
   int АТ;
   йУ CONSTANT_ALPHA;
   йУ CONSTANT_COLOR;
   йУ DST_ALPHA;
   йУ DST_COLOR;
   йУ ONE;
   йУ ONE_MINUS_CONSTANT_ALPHA;
   йУ ONE_MINUS_CONSTANT_COLOR;
   йУ ONE_MINUS_DST_ALPHA;
   йУ ONE_MINUS_DST_COLOR;
   йУ ONE_MINUS_SRC_ALPHA;
   йУ ONE_MINUS_SRC_COLOR;
   йУ SRC_ALPHA;
   йУ SRC_COLOR;
   йУ ZERO;

   private йУ(int var3) {
      this.АТ = var3;
   }

   public static void фЪ() {
      CONSTANT_ALPHA = new йУ(32771);
      CONSTANT_COLOR = new йУ(32769);
      DST_ALPHA = new йУ(772);
      DST_COLOR = new йУ(774);
      ONE = new йУ(1);
      ONE_MINUS_CONSTANT_ALPHA = new йУ(32772);
      ONE_MINUS_CONSTANT_COLOR = new йУ(32770);
      ONE_MINUS_DST_ALPHA = new йУ(773);
      ONE_MINUS_DST_COLOR = new йУ(775);
      ONE_MINUS_SRC_ALPHA = new йУ(771);
      ONE_MINUS_SRC_COLOR = new йУ(769);
      SRC_ALPHA = new йУ(770);
      SRC_COLOR = new йУ(768);
      ZERO = new йУ(0);
      $VALUES = $values();
   }
}
