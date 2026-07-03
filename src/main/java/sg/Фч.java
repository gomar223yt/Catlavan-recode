package sg;

import java.util.function.Supplier;

public class Фч implements Supplier {
   String attributeName;
   boolean shouldWatch;
   double defaultValue;

   public String getAttributeName() {
      return this.attributeName;
   }

   public double clampValue(double var1) {
      return var1;
   }

   public Фч setShouldWatch(boolean var1) {
      this.shouldWatch = var1;
      return this;
   }

   public double getDefaultValue() {
      return this.defaultValue;
   }

   protected Фч(String var1, double var2) {
      this.defaultValue = var2;
      this.attributeName = var1;
   }

   public boolean getShouldWatch() {
      return this.shouldWatch;
   }
}
