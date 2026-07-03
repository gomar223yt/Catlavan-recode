package sg;

import java.lang.constant.Constable;
import java.util.Arrays;
import java.util.Comparator;

public enum у弟 implements Constable, Comparable {
   у弟[] $VALUES;
   int index;
   String shapeName;
   у弟[] VALUES;
   у弟 SMALL_BALL;
   у弟 LARGE_BALL;
   у弟 STAR;
   у弟 CREEPER;
   у弟 BURST;

   private у弟(int var3, String var4) {
      this.index = var3;
      this.shapeName = var4;
   }

   public int getIndex() {
      return this.index;
   }

   public String getShapeName() {
      return this.shapeName;
   }

   public static у弟 get(int var0) {
      return var0 >= 0 && var0 < VALUES.length ? VALUES[var0] : SMALL_BALL;
   }

   public static void 必0() {
      SMALL_BALL = new у弟(0, "small_ball");
      LARGE_BALL = new у弟(1, "large_ball");
      STAR = new у弟(2, "star");
      CREEPER = new у弟(3, "creeper");
      BURST = new у弟(4, "burst");
      $VALUES = $values();
      VALUES = Arrays.stream(values()).sorted(Comparator.comparingInt(var0 -> var0.index)).toArray(у弟[]::new);
   }
}
