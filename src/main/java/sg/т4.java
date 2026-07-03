package sg;

public class т4 implements дж {
   ъХ[] frustum = new ъХ[6];
   boolean disabled = false;
   double cameraX;
   double cameraY;
   double cameraZ;

   public т4(Ф8 var1, Ф8 var2) {
      this.calculateFrustum(var1, var2);
   }

   public ъХ[] getFrustum() {
      return this.frustum;
   }

   private void setFrustumPlane(Ф8 var1, int var2, int var3, int var4, int var5) {
      ъХ var6 = new ъХ((float)var2, (float)var3, (float)var4, 1.0F);
      var6.transform(var1);
      var6.normalize();
      this.frustum[var5] = var6;
   }

   @Override
   public void setCameraPosition(double var1, double var3, double var5) {
      this.cameraX = var1;
      this.cameraY = var3;
      this.cameraZ = var5;
   }

   private void calculateFrustum(Ф8 var1, Ф8 var2) {
      Ф8 var3 = var2.copy();
      var3.mul(var1);
      var3.transpose();
      this.setFrustumPlane(var3, -1, 0, 0, 0);
      this.setFrustumPlane(var3, 1, 0, 0, 1);
      this.setFrustumPlane(var3, 0, -1, 0, 2);
      this.setFrustumPlane(var3, 0, 1, 0, 3);
      this.setFrustumPlane(var3, 0, 0, -1, 4);
      this.setFrustumPlane(var3, 0, 0, 1, 5);
   }

   private boolean isBoxInFrustumRaw(float var1, float var2, float var3, float var4, float var5, float var6) {
      for (int var7 = 0; var7 < 6; var7++) {
         ъХ var8 = this.frustum[var7];
         float var9 = var8.getX();
         float var10 = var8.getY();
         float var11 = var8.getZ();
         float var12 = var8.getW();
         if (var9 * var1 + var10 * var2 + var11 * var3 + var12 <= 0.0F
            && var9 * var4 + var10 * var2 + var11 * var3 + var12 <= 0.0F
            && var9 * var1 + var10 * var5 + var11 * var3 + var12 <= 0.0F
            && var9 * var4 + var10 * var5 + var11 * var3 + var12 <= 0.0F
            && var9 * var1 + var10 * var2 + var11 * var6 + var12 <= 0.0F
            && var9 * var4 + var10 * var2 + var11 * var6 + var12 <= 0.0F
            && var9 * var1 + var10 * var5 + var11 * var6 + var12 <= 0.0F
            && var9 * var4 + var10 * var5 + var11 * var6 + var12 <= 0.0F) {
            return false;
         }
      }

      return true;
   }

   @Override
   public boolean isBoxInFrustumFully(double var1, double var3, double var5, double var7, double var9, double var11) {
      if (this.disabled) {
         return true;
      } else {
         float var13 = (float)var1;
         float var14 = (float)var3;
         float var15 = (float)var5;
         float var16 = (float)var7;
         float var17 = (float)var9;
         float var18 = (float)var11;

         for (int var19 = 0; var19 < 6; var19++) {
            ъХ var20 = this.frustum[var19];
            float var21 = var20.getX();
            float var22 = var20.getY();
            float var23 = var20.getZ();
            float var24 = var20.getW();
            if (var19 < 4) {
               if (var21 * var13 + var22 * var14 + var23 * var15 + var24 <= 0.0F
                  || var21 * var16 + var22 * var14 + var23 * var15 + var24 <= 0.0F
                  || var21 * var13 + var22 * var17 + var23 * var15 + var24 <= 0.0F
                  || var21 * var16 + var22 * var17 + var23 * var15 + var24 <= 0.0F
                  || var21 * var13 + var22 * var14 + var23 * var18 + var24 <= 0.0F
                  || var21 * var16 + var22 * var14 + var23 * var18 + var24 <= 0.0F
                  || var21 * var13 + var22 * var17 + var23 * var18 + var24 <= 0.0F
                  || var21 * var16 + var22 * var17 + var23 * var18 + var24 <= 0.0F) {
                  return false;
               }
            } else if (var21 * var13 + var22 * var14 + var23 * var15 + var24 <= 0.0F
               && var21 * var16 + var22 * var14 + var23 * var15 + var24 <= 0.0F
               && var21 * var13 + var22 * var17 + var23 * var15 + var24 <= 0.0F
               && var21 * var16 + var22 * var17 + var23 * var15 + var24 <= 0.0F
               && var21 * var13 + var22 * var14 + var23 * var18 + var24 <= 0.0F
               && var21 * var16 + var22 * var14 + var23 * var18 + var24 <= 0.0F
               && var21 * var13 + var22 * var17 + var23 * var18 + var24 <= 0.0F
               && var21 * var16 + var22 * var17 + var23 * var18 + var24 <= 0.0F) {
               return false;
            }
         }

         return true;
      }
   }

   private boolean isBoxInFrustum(double var1, double var3, double var5, double var7, double var9, double var11) {
      if (this.disabled) {
         return true;
      } else {
         float var13 = (float)(var1 - this.cameraX);
         float var14 = (float)(var3 - this.cameraY);
         float var15 = (float)(var5 - this.cameraZ);
         float var16 = (float)(var7 - this.cameraX);
         float var17 = (float)(var9 - this.cameraY);
         float var18 = (float)(var11 - this.cameraZ);
         return this.isBoxInFrustumRaw(var13, var14, var15, var16, var17, var18);
      }
   }

   @Override
   public boolean isBoundingBoxInFrustum(эл var1) {
      return this.isBoxInFrustum(var1.minX, var1.minY, var1.minZ, var1.maxX, var1.maxY, var1.maxZ);
   }
}
