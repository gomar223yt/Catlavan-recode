package sg;

import org.lwjgl.system.MemoryUtil.MemoryAllocator;

public class Ыч implements MemoryAllocator {
   double targetValue;
   double remainingValue;
   double lastAmount;

   public double smooth(double var1, double var3) {
      this.targetValue += var1;
      double var5 = this.targetValue - this.remainingValue;
      double var7 = УХ.lerp(0.5, this.lastAmount, var5);
      double var9 = Math.signum(var5);
      if (var9 * var5 > var9 * this.lastAmount) {
         var5 = var7;
      }

      this.lastAmount = var7;
      this.remainingValue += var5 * var3;
      return var5 * var3;
   }

   public void reset() {
      this.targetValue = 0.0;
      this.remainingValue = 0.0;
      this.lastAmount = 0.0;
   }
}
