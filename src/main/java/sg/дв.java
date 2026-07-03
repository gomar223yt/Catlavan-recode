package sg;

import it.unimi.dsi.fastutil.doubles.DoubleList;
import java.util.function.Supplier;

public final class дв extends 9Ы implements Supplier {
   Ц4 part;

   protected дв(Ц4 var1) {
      super(var1);
   }

   @Override
   protected DoubleList getValues(弟l$ы var1) {
      return new п0(this.part.getSize(var1));
   }

   @Override
   protected int getClosestIndex(弟l$ы var1, double var2) {
      int var4 = this.part.getSize(var1);
      return УХ.clamp(УХ.floor(var2 * (double)var4), -1, var4);
   }
}
