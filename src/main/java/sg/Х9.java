package sg;

import com.google.common.collect.Lists;
import java.lang.constant.Constable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public enum Х9 implements Constable, Comparable {
   static Х9[] $VALUES = new Х9[]{Х9.NONE, Х9.CLOCKWISE_90, Х9.CLOCKWISE_180, Х9.COUNTERCLOCKWISE_90};
   лм orientation;
   Х9 CLOCKWISE_180;
   Х9 COUNTERCLOCKWISE_90;
   Х9 NONE;
   Х9 CLOCKWISE_90;

   private Х9(лм var3) {
      this.orientation = var3;
   }

   public Х9 add(Х9 var1) {
      switch (Х9$西.$SwitchMap$net$minecraft$util$Rotation[var1.ordinal()]) {
         case 3:
            switch (Х9$西.$SwitchMap$net$minecraft$util$Rotation[this.ordinal()]) {
               case 1:
                  return CLOCKWISE_180;
               case 2:
                  return COUNTERCLOCKWISE_90;
               case 3:
                  return NONE;
               case 4:
                  return CLOCKWISE_90;
            }
         case 4:
            switch (Х9$西.$SwitchMap$net$minecraft$util$Rotation[this.ordinal()]) {
               case 1:
                  return COUNTERCLOCKWISE_90;
               case 2:
                  return NONE;
               case 3:
                  return CLOCKWISE_90;
               case 4:
                  return CLOCKWISE_180;
            }
         case 2:
            switch (Х9$西.$SwitchMap$net$minecraft$util$Rotation[this.ordinal()]) {
               case 1:
                  return CLOCKWISE_90;
               case 2:
                  return CLOCKWISE_180;
               case 3:
                  return COUNTERCLOCKWISE_90;
               case 4:
                  return NONE;
            }
         default:
            return this;
      }
   }

   public лм getOrientation() {
      return this.orientation;
   }

   public 弟l rotate(弟l var1) {
      if (var1.getAxis() == 弟l$ы.Y) {
         return var1;
      } else {
         switch (Х9$西.$SwitchMap$net$minecraft$util$Rotation[this.ordinal()]) {
            case 2:
               return var1.rotateY();
            case 3:
               return var1.getOpposite();
            case 4:
               return var1.rotateYCCW();
            default:
               return var1;
         }
      }
   }

   public int rotate(int var1, int var2) {
      switch (Х9$西.$SwitchMap$net$minecraft$util$Rotation[this.ordinal()]) {
         case 2:
            return (var1 + var2 / 4) % var2;
         case 3:
            return (var1 + var2 / 2) % var2;
         case 4:
            return (var1 + var2 * 3 / 4) % var2;
         default:
            return var1;
      }
   }

   public static Х9 randomRotation(Random var0) {
      return (Х9)诶У.getRandomObject(values(), var0);
   }

   public static List shuffledRotations(Random var0) {
      ArrayList var1 = Lists.newArrayList(values());
      Collections.shuffle(var1, var0);
      return var1;
   }

   public static void 必必а() {
      NONE = new Х9(лм.IDENTITY);
      CLOCKWISE_90 = new Х9(лм.ROT_90_Y_NEG);
      CLOCKWISE_180 = new Х9(лм.ROT_180_FACE_XZ);
      COUNTERCLOCKWISE_90 = new Х9(лм.ROT_90_Y_POS);
      $VALUES = $values();
   }
}
