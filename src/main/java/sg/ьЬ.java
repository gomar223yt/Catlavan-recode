package sg;

final class ьЬ implements AutoCloseable {
   Н3[] images;
   Фн this$0;

   @Override
   public void close() {
      for (Н3 var4 : this.images) {
         if (var4 != null) {
            var4.close();
         }
      }
   }

   private ьЬ(Фн var1, 2Ч var2, int var3) {
      this.this$0 = var1;
      super();
      this.images = new Н3[var3 + 1];

      for (int var4 = 0; var4 < this.images.length; var4++) {
         int var5 = var2.spriteWidth >> var4;
         int var6 = var2.spriteHeight >> var4;
         if (this.images[var4] == null) {
            this.images[var4] = new Н3(var5, var6, false);
         }
      }
   }

   private int mix(double var1, int var3, int var4) {
      return (int)(var1 * (double)var3 + (1.0 - var1) * (double)var4);
   }

   private ьЬ(Фн var1, Н3[] var2) {
      this.this$0 = var1;
      super();
      this.images = var2;
   }

   private void uploadInterpolated() {
      double var1 = 1.0 - (double)this.this$0.tickCounter / (double)this.this$0.animationMetadata.getFrameTimeSingle(this.this$0.frameCounter);
      int var3 = this.this$0.animationMetadata.getFrameIndex(this.this$0.frameCounter);
      int var4 = this.this$0.animationMetadata.getFrameCount() == 0 ? this.this$0.getFrameCount() : this.this$0.animationMetadata.getFrameCount();
      int var5 = this.this$0.animationMetadata.getFrameIndex((this.this$0.frameCounter + 1) % var4);
      if (var3 != var5 && var5 >= 0 && var5 < this.this$0.getFrameCount()) {
         if (!this.this$0.isSpriteSingle) {
            for (int var6 = 0; var6 < this.images.length; var6++) {
               int var7 = this.this$0.spriteInfo.spriteWidth >> var6;
               int var8 = this.this$0.spriteInfo.spriteHeight >> var6;

               for (int var9 = 0; var9 < var8; var9++) {
                  for (int var10 = 0; var10 < var7; var10++) {
                     int var11 = this.getPixelColor(var3, var6, var10, var9);
                     int var12 = this.getPixelColor(var5, var6, var10, var9);
                     int var13 = this.mix(var1, var11 >> 16 & 0xFF, var12 >> 16 & 0xFF);
                     int var14 = this.mix(var1, var11 >> 8 & 0xFF, var12 >> 8 & 0xFF);
                     int var15 = this.mix(var1, var11 & 0xFF, var12 & 0xFF);
                     this.images[var6].setPixelRGBA(var10, var9, var11 & 0xFF000000 | var13 << 16 | var14 << 8 | var15);
                  }
               }
            }
         }

         this.this$0.uploadFrames(0, 0, this.images);
      }
   }

   private int getPixelColor(int var1, int var2, int var3, int var4) {
      return this.this$0.frames[var2]
         .getPixelRGBA(
            var3 + (this.this$0.framesX[var1] * this.this$0.spriteInfo.spriteWidth >> var2),
            var4 + (this.this$0.framesY[var1] * this.this$0.spriteInfo.spriteHeight >> var2)
         );
   }
}
