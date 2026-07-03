package sg;

import java.lang.constant.Constable;
import sg.СЮ.西;

public enum СЮ implements Constable, Comparable {
   static СЮ[] $VALUES = new СЮ[]{СЮ.NONE, СЮ.LEFT_RIGHT, СЮ.FRONT_BACK};
   лм orientation;
   static СЮ LEFT_RIGHT = new СЮ(null);
   static СЮ FRONT_BACK = new СЮ(null);
   СЮ NONE;

   private СЮ(лм var3) {
      this.orientation = var3;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public int mirrorRotation(int var1, int var2) {
      int var3 = var2 / 2;
      int var4 = var1 > var3 ? var1 - var2 : var1;
      switch (西.$SwitchMap$net$minecraft$util$Mirror[this.ordinal()]) {
         case 1:
            return (var2 - var4) % var2;
         case 2:
            return (var3 - var4 + var2) % var2;
         default:
            return var1;
      }
   }

   public Х9 toRotation(弟l var1) {
      弟l$ы var2 = var1.getAxis();
      return this == LEFT_RIGHT && var2 == 弟l$ы.Z || this == FRONT_BACK && var2 == 弟l$ы.X ? Х9.CLOCKWISE_180 : Х9.NONE;
   }

   public 弟l mirror(弟l var1) {
      if (this == FRONT_BACK && var1.getAxis() == 弟l$ы.X) {
         return var1.getOpposite();
      } else {
         return this == LEFT_RIGHT && var1.getAxis() == 弟l$ы.Z ? var1.getOpposite() : var1;
      }
   }

   public лм getOrientation() {
      return this.orientation;
   }

   public static void _ь/* $VF was: 7ь*/() {
      NONE = new СЮ(лм.IDENTITY);
      LEFT_RIGHT = new СЮ(лм.INVERT_Z);
      FRONT_BACK = new СЮ(лм.INVERT_X);
      $VALUES = $values();
   }
}
