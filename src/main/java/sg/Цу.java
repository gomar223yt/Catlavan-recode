package sg;

import java.lang.constant.Constable;

public enum Цу implements Constable, Comparable {
   Цу[] $VALUES;
   static Цу[] AXIS_ROTATIONS = new Цу[]{Цу.NONE, Цу.FORWARD, Цу.BACKWARD};
   Цу NONE;
   Цу FORWARD;
   Цу BACKWARD;
   弟l$ы[] AXES;

   public abstract int getCoordinate(int var1, int var2, int var3, 弟l$ы var4);

   public abstract 弟l$ы rotate(弟l$ы var1);

   public abstract Цу reverse();

   public static Цу from(弟l$ы var0, 弟l$ы var1) {
      return AXIS_ROTATIONS[Math.floorMod(var1.ordinal() - var0.ordinal(), 3)];
   }

   public static void Цю() {
      NONE = new OР();
      FORWARD = new Цм();
      BACKWARD = new фз();
      $VALUES = $values();
      AXES = 弟l$ы.values();
      AXIS_ROTATIONS = values();
   }
}
