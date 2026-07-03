package catlavan.render;

import catlavan.util.DirectionOrdinalTable;
import java.util.function.Consumer;
import sg.弟l;

public class ModelFaceBoundsChecker implements Consumer {
   float minZ;
   float maxY;
   float maxX;
   float minY;
   float maxZ;
   float minX = Float.MAX_VALUE;

   public boolean isFaceFlat(弟l var1) {
      float var2;
      float var3;
      float var4;
      switch (DirectionOrdinalTable.DIRECTION_ORDINAL_MAP[var1.ordinal()]) {
         case 1:
            var2 = this.getMinY();
            var3 = this.getMaxY();
            var4 = 0.0F;
            break;
         case 2:
            var2 = this.getMinY();
            var3 = this.getMaxY();
            var4 = 1.0F;
            break;
         case 3:
            var2 = this.getMinZ();
            var3 = this.getMaxZ();
            var4 = 0.0F;
            break;
         case 4:
            var2 = this.getMinZ();
            var3 = this.getMaxZ();
            var4 = 1.0F;
            break;
         case 5:
            var2 = this.getMinX();
            var3 = this.getMaxX();
            var4 = 0.0F;
            break;
         case 6:
            var2 = this.getMinX();
            var3 = this.getMaxX();
            var4 = 1.0F;
            break;
         default:
            return false;
      }

      return var2 == var4 && var3 == var4;
   }

   public float getMinZ() {
      return this.minZ;
   }

   public float getMaxY() {
      return this.maxY;
   }

   public float getMaxX() {
      return this.maxX;
   }

   public float getMinY() {
      return this.minY;
   }

   public float getMaxZ() {
      return this.maxZ;
   }

   public boolean isFaceFullyVisible(弟l var1) {
      float var2;
      float var3;
      float var4;
      float var5;
      switch (DirectionOrdinalTable.DIRECTION_ORDINAL_MAP[var1.ordinal()]) {
         case 1:
         case 2:
            var2 = this.getMinX();
            var3 = this.getMaxX();
            var4 = this.getMinZ();
            var5 = this.getMaxZ();
            break;
         case 3:
         case 4:
            var2 = this.getMinX();
            var3 = this.getMaxX();
            var4 = this.getMinY();
            var5 = this.getMaxY();
            break;
         case 5:
         case 6:
            var2 = this.getMinY();
            var3 = this.getMaxY();
            var4 = this.getMinZ();
            var5 = this.getMaxZ();
            break;
         default:
            return false;
      }

      return var2 == 0.0F && var3 == 1.0F && var4 == 0.0F && var5 == 1.0F;
   }

   public float getMinX() {
      return this.minX;
   }

   public ModelFaceBoundsChecker(int[] var1) {
      this.minY = Float.MAX_VALUE;
      this.minZ = Float.MAX_VALUE;
      this.maxX = -Float.MAX_VALUE;
      this.maxY = -Float.MAX_VALUE;
      this.maxZ = -Float.MAX_VALUE;
      int var2 = var1.length / 4;

      for (int var3 = 0; var3 < 4; var3++) {
         int var4 = var3 * var2;
         float var5 = Float.intBitsToFloat(var1[var4 + 0]);
         float var6 = Float.intBitsToFloat(var1[var4 + 1]);
         float var7 = Float.intBitsToFloat(var1[var4 + 2]);
         if (this.minX > var5) {
            this.minX = var5;
         }

         if (this.minY > var6) {
            this.minY = var6;
         }

         if (this.minZ > var7) {
            this.minZ = var7;
         }

         if (this.maxX < var5) {
            this.maxX = var5;
         }

         if (this.maxY < var6) {
            this.maxY = var6;
         }

         if (this.maxZ < var7) {
            this.maxZ = var7;
         }
      }
   }
}
