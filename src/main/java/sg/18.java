package sg;

class 18 implements Ъх, 1ж {
   Н3 texture;
   int unpackSkipPixels;
   int unpackSkipRows;
   int width;
   int height;

   public void uploadGlyph(int var1, int var2) {
      this.texture.uploadTextureSub(0, var1, var2, this.unpackSkipPixels, this.unpackSkipRows, this.width, this.height, false, false);
   }

   @Override
   public float getAdvance() {
      return (float)(this.width / 2 + 1);
   }

   @Override
   public float getShadowOffset() {
      return 0.5F;
   }

   public boolean isColored() {
      return this.texture.getFormat().getPixelSize() > 1;
   }

   @Override
   public float getBoldOffset() {
      return 0.5F;
   }

   public float getOversample() {
      return 2.0F;
   }

   private _8/* $VF was: 18*/(int var1, int var2, int var3, int var4, Н3 var5) {
      this.width = var3;
      this.height = var4;
      this.unpackSkipPixels = var1;
      this.unpackSkipRows = var2;
      this.texture = var5;
   }

   public int getWidth() {
      return this.width;
   }

   public int getHeight() {
      return this.height;
   }
}
