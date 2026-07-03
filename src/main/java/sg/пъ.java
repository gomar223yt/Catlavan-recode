package sg;

import java.util.Locale;

public class пъ extends до implements Comparable {
   String variant;

   public пъ(до var1, String var2) {
      this(var1.toString(), var2);
   }

   public пъ(String var1, String var2) {
      this(parsePathString(var1 + "#" + var2));
   }

   public String getVariant() {
      return this.variant;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 instanceof пъ && super.equals(var1)) {
         пъ var2 = (пъ)var1;
         return this.variant.equals(var2.variant);
      } else {
         return false;
      }
   }

   public пъ(String var1) {
      this(parsePathString(var1));
   }

   @Override
   public String toString() {
      return super.toString() + "#" + this.variant;
   }

   @Override
   public int hashCode() {
      return 31 * super.hashCode() + this.variant.hashCode();
   }

   protected static String[] parsePathString(String var0) {
      String[] var1 = new String[]{null, var0, ""};
      int var2 = var0.indexOf(35);
      String var3 = var0;
      if (var2 >= 0) {
         var1[2] = var0.substring(var2 + 1, var0.length());
         if (var2 > 1) {
            var3 = var0.substring(0, var2);
         }
      }

      System.arraycopy(до.decompose(var3, ':'), 0, var1, 0, 2);
      return var1;
   }

   protected пъ(String[] var1) {
      super(var1);
      this.variant = var1[2].toLowerCase(Locale.ROOT);
   }
}
