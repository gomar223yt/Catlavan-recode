package catlavan.render;

import java.util.function.Supplier;

class RgbaColorSupplier implements Supplier {
   float red = 1.0F;
   float green = 1.0F;
   float blue = 1.0F;
   float alpha = 1.0F;

   public RgbaColorSupplier(float var1, float var2, float var3, float var4) {
      this.red = var1;
      this.green = var2;
      this.blue = var3;
      this.alpha = var4;
   }

   public RgbaColorSupplier() {
      this(1.0F, 1.0F, 1.0F, 1.0F);
   }
}
