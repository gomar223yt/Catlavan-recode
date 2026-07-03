package sg;

final class 3о implements Ъх, 1ж {
   Н3 texture;
   float offsetBold = 1.0F;
   float scale;
   int unpackSkipPixels;
   int unpackSkipRows;
   int width;
   int height;
   int advanceWidth;
   int ascent;

   public boolean isColored() {
      return this.texture.getFormat().getPixelSize() > 1;
   }

   private _о/* $VF was: 3о*/(float var1, Н3 var2, int var3, int var4, int var5, int var6, int var7, int var8) {
      this.scale = var1;
      this.texture = var2;
      this.unpackSkipPixels = var3;
      this.unpackSkipRows = var4;
      this.width = var5;
      this.height = var6;
      this.advanceWidth = var7;
      this.ascent = var8;
   }

   public int getHeight() {
      return this.height;
   }

   public int getWidth() {
      return this.width;
   }

   @Override
   public float getBoldOffset() {
      return this.offsetBold;
   }

   @Override
   public float getAdvance() {
      return (float)this.advanceWidth;
   }

   public void uploadGlyph(int var1, int var2) {
      this.texture.uploadTextureSub(0, var1, var2, this.unpackSkipPixels, this.unpackSkipRows, this.width, this.height, false, false);
   }

   public float getBearingY() {
      return 1ж.super.getBearingY() + 7.0F - (float)this.ascent;
   }

   public float getOversample() {
      return 1.0F / this.scale;
   }
}
