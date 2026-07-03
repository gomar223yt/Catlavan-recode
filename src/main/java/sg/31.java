package sg;

import it.unimi.dsi.fastutil.doubles.DoubleList;
import java.lang.constant.Constable;

public class 31 extends 9Ы implements Constable, Comparable {
   弟l$ы axis;
   static DoubleList field_223415_d;
   9Ы shape;

   @Override
   protected DoubleList getValues(弟l$ы var1) {
      return var1 == this.axis ? field_223415_d : this.shape.getValues(var1);
   }

   private static Ц4 makeShapePart(Ц4 var0, 弟l$ы var1, int var2) {
      return new Дж(
         var0,
         var1.getCoordinate(var2, 0, 0),
         var1.getCoordinate(0, var2, 0),
         var1.getCoordinate(0, 0, var2),
         var1.getCoordinate(var2 + 1, var0.xSize, var0.xSize),
         var1.getCoordinate(var0.ySize, var2 + 1, var0.ySize),
         var1.getCoordinate(var0.zSize, var0.zSize, var2 + 1)
      );
   }

   public static void ВГ() {
      field_223415_d = new п0(1);
   }

   public _1/* $VF was: 31*/(9Ы var1, 弟l$ы var2, int var3) {
      super(makeShapePart(var1.part, var2, var3));
      this.shape = var1;
      this.axis = var2;
   }
}
