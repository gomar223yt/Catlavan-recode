package sg;

import it.unimi.dsi.fastutil.doubles.DoubleArrayList;
import it.unimi.dsi.fastutil.doubles.DoubleList;
import java.util.Arrays;

public final class ПЗ extends 9Ы {
   DoubleList xPoints;
   DoubleList yPoints;
   DoubleList zPoints;

   @Override
   protected DoubleList getValues(弟l$ы var1) {
      switch (эа.$SwitchMap$net$minecraft$util$Direction$Axis[var1.ordinal()]) {
         case 1:
            return this.xPoints;
         case 2:
            return this.yPoints;
         case 3:
            return this.zPoints;
         default:
            throw new IllegalArgumentException();
      }
   }

   protected ПЗ(Ц4 var1, double[] var2, double[] var3, double[] var4) {
      this(
         var1,
         DoubleArrayList.wrap(Arrays.copyOf(var2, var1.getXSize() + 1)),
         DoubleArrayList.wrap(Arrays.copyOf(var3, var1.getYSize() + 1)),
         DoubleArrayList.wrap(Arrays.copyOf(var4, var1.getZSize() + 1))
      );
   }

   ПЗ(Ц4 var1, DoubleList var2, DoubleList var3, DoubleList var4) {
      super(var1);
      int var5 = var1.getXSize() + 1;
      int var6 = var1.getYSize() + 1;
      int var7 = var1.getZSize() + 1;
      if (var5 == var2.size() && var6 == var3.size() && var7 == var4.size()) {
         this.xPoints = var2;
         this.yPoints = var3;
         this.zPoints = var4;
      } else {
         throw (IllegalArgumentException)诶У.pauseDevMode(
            new IllegalArgumentException("Lengths of point arrays must be consistent with the size of the VoxelShape.")
         );
      }
   }
}
