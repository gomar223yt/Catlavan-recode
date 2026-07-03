package catlavan.util;

import java.util.function.Supplier;

final class Vec3f2 implements Supplier {
   float x;
   float y;
   float z;

   private Vec3f2(float var1, float var2, float var3) {
      this.x = var1;
      this.y = var2;
      this.z = var3;
   }
}
