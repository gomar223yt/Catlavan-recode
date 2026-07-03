package sg;

import java.util.function.Supplier;

public final class гМ implements Supplier {
   3С multiTextureData;
   К衣 format;
   int vertexCount;
   int drawMode;

   public К衣 getFormat() {
      return this.format;
   }

   private гМ(К衣 var1, int var2, int var3, 3С var4) {
      this(var1, var2, var3);
      this.multiTextureData = var4;
   }

   public int getVertexCount() {
      return this.vertexCount;
   }

   public int getDrawMode() {
      return this.drawMode;
   }

   private гМ(К衣 var1, int var2, int var3) {
      this.format = var1;
      this.vertexCount = var2;
      this.drawMode = var3;
   }

   public 3С getMultiTextureData() {
      return this.multiTextureData;
   }
}
