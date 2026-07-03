package sg;

import catlavan.util.BackOutEasing;
import java.util.function.Supplier;

public class ир implements Supplier {
   Object lineString;
   int updateCounterCreated;
   int chatLineID;
   ТЙ scaleAnimation = new BackOutEasing(500, 1.0, 0.5F);

   public Object getLineString() {
      return this.lineString;
   }

   public int getUpdatedCounter() {
      return this.updateCounterCreated;
   }

   public int getChatLineID() {
      return this.chatLineID;
   }

   public ир(int var1, Object var2, int var3) {
      this.lineString = var2;
      this.updateCounterCreated = var1;
      this.chatLineID = var3;
   }
}
