package sg;

import catlavan.lib.optifine.Config;
import catlavan.render.ModelFaceBoundsChecker;
import catlavan.render.RetexturedBakedQuad;
import catlavan.util.Reflector;

public class зЦ implements OХ {
   弟l face;
   чк quadVertexPositions;
   boolean applyDiffuseLighting;
   int[] vertexDataSingle = null;
   int[] vertexData;
   int tintIndex;
   Фн sprite;
   boolean quadEmissiveChecked;
   зЦ quadEmissive;
   ModelFaceBoundsChecker quadBounds;

   public 弟l getFace() {
      if (this.face == null) {
         this.face = лС.getFacingFromVertexData(this.getVertexData());
      }

      return this.face;
   }

   public Ыг[] getVertexPositions(int var1) {
      if (this.quadVertexPositions == null) {
         this.quadVertexPositions = new чк();
      }

      return (Ыг[])this.quadVertexPositions.5(var1);
   }

   public boolean applyDiffuseLighting() {
      return this.applyDiffuseLighting;
   }

   public зЦ(int[] var1, int var2, 弟l var3, Фн var4, boolean var5) {
      this.vertexData = var1;
      this.tintIndex = var2;
      this.face = var3;
      this.sprite = var4;
      this.applyDiffuseLighting = var5;
      this.fixVertexData();
   }

   @Override
   public void pipe(Щ_ var1) {
      Reflector.invokeStaticVoid(Reflector.lightUtilPutBakedQuad, var1, this);
   }

   public double getMidY() {
      ModelFaceBoundsChecker var1 = this.getQuadBounds();
      return (double)((var1.getMaxY() + var1.getMinY()) / 2.0F);
   }

   @Override
   public String toString() {
      return "vertexData: " + this.vertexData.length + ", tint: " + this.tintIndex + ", facing: " + this.face + ", sprite: " + this.sprite;
   }

   public зЦ getQuadEmissive() {
      if (this.quadEmissiveChecked) {
         return this.quadEmissive;
      } else {
         if (this.quadEmissive == null && this.sprite != null && this.sprite.spriteEmissive != null) {
            this.quadEmissive = new RetexturedBakedQuad(this, this.sprite.spriteEmissive);
         }

         this.quadEmissiveChecked = true;
         return this.quadEmissive;
      }
   }

   public boolean hasTintIndex() {
      return this.tintIndex != -1;
   }

   public boolean isFullQuad() {
      ModelFaceBoundsChecker var1 = this.getQuadBounds();
      return var1.isFaceFullyVisible(this.face);
   }

   public int getTintIndex() {
      return this.tintIndex;
   }

   public boolean isFullFaceQuad() {
      return this.isFullQuad() && this.isFaceQuad();
   }

   public double getMidZ() {
      ModelFaceBoundsChecker var1 = this.getQuadBounds();
      return (double)((var1.getMaxZ() + var1.getMinZ()) / 2.0F);
   }

   protected void fixVertexData() {
      if (Config.isShaders()) {
         if (this.vertexData.length == лМ.BLOCK_VANILLA_SIZE) {
            this.vertexData = fixVertexDataSize(this.vertexData, лМ.BLOCK_SHADERS_SIZE);
         }
      } else if (this.vertexData.length == лМ.BLOCK_SHADERS_SIZE) {
         this.vertexData = fixVertexDataSize(this.vertexData, лМ.BLOCK_VANILLA_SIZE);
      }
   }

   public float getMidX() {
      ModelFaceBoundsChecker var1 = this.getQuadBounds();
      return (var1.getMaxX() + var1.getMinX()) / 2.0F;
   }

   public Фн getSprite() {
      if (this.sprite == null) {
         this.sprite = getSpriteByUv(this.getVertexData());
      }

      return this.sprite;
   }

   public ModelFaceBoundsChecker getQuadBounds() {
      if (this.quadBounds == null) {
         this.quadBounds = new ModelFaceBoundsChecker(this.getVertexData());
      }

      return this.quadBounds;
   }

   public int[] getVertexDataSingle() {
      if (this.vertexDataSingle == null) {
         this.vertexDataSingle = makeVertexDataSingle(this.getVertexData(), this.getSprite());
      }

      if (this.vertexDataSingle.length != this.getVertexData().length) {
         this.vertexDataSingle = makeVertexDataSingle(this.getVertexData(), this.getSprite());
      }

      return this.vertexDataSingle;
   }

   public int[] getVertexData() {
      this.fixVertexData();
      return this.vertexData;
   }

   private static Фн getSpriteByUv(int[] var0) {
      float var1 = 1.0F;
      float var2 = 1.0F;
      float var3 = 0.0F;
      float var4 = 0.0F;
      int var5 = var0.length / 4;

      for (int var6 = 0; var6 < 4; var6++) {
         int var7 = var6 * var5;
         float var8 = Float.intBitsToFloat(var0[var7 + 4]);
         float var9 = Float.intBitsToFloat(var0[var7 + 4 + 1]);
         var1 = Math.min(var1, var8);
         var2 = Math.min(var2, var9);
         var3 = Math.max(var3, var8);
         var4 = Math.max(var4, var9);
      }

      float var10 = (var1 + var3) / 2.0F;
      float var11 = (var2 + var4) / 2.0F;
      return Config.getAtlasTexture().getIconByUV((double)var10, (double)var11);
   }

   private static int[] fixVertexDataSize(int[] var0, int var1) {
      int var2 = var0.length / 4;
      int var3 = var1 / 4;
      int[] var4 = new int[var3 * 4];

      for (int var5 = 0; var5 < 4; var5++) {
         int var6 = Math.min(var2, var3);
         System.arraycopy(var0, var5 * var2, var4, var5 * var3, var6);
      }

      return var4;
   }

   public boolean isFaceQuad() {
      ModelFaceBoundsChecker var1 = this.getQuadBounds();
      return var1.isFaceFlat(this.face);
   }

   private static int[] makeVertexDataSingle(int[] var0, Фн var1) {
      int[] var2 = (int[])var0.clone();
      int var3 = var2.length / 4;

      for (int var4 = 0; var4 < 4; var4++) {
         int var5 = var4 * var3;
         float var6 = Float.intBitsToFloat(var2[var5 + 4]);
         float var7 = Float.intBitsToFloat(var2[var5 + 4 + 1]);
         float var8 = var1.toSingleU(var6);
         float var9 = var1.toSingleV(var7);
         var2[var5 + 4] = Float.floatToRawIntBits(var8);
         var2[var5 + 4 + 1] = Float.floatToRawIntBits(var9);
      }

      return var2;
   }
}
