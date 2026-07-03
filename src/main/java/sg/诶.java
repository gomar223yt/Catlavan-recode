package sg;

import java.util.function.BooleanSupplier;

public class 诶 extends иЖ implements Comparable {
   BooleanSupplier getterToggle;

   public 诶(String var1, int var2, String var3, BooleanSupplier var4) {
      super(var1, 必я.KEYSYM, var2, var3);
      this.getterToggle = var4;
   }

   @Override
   public void setPressed(boolean var1) {
      if (this.getterToggle.getAsBoolean()) {
         if (var1) {
            super.setPressed(!this.isKeyDown());
         }
      } else {
         super.setPressed(var1);
      }
   }
}
