package sg;

public final class 2Ч implements Шй {
   int spriteWidth;
   double scaleFactor = 1.0;
   до spriteLocation;
   int spriteHeight;
   ТГ spriteAnimationMetadata;

   public int getSpriteWidth() {
      return this.spriteWidth;
   }

   public double getScaleFactor() {
      return this.scaleFactor;
   }

   public до getSpriteLocation() {
      return this.spriteLocation;
   }

   public void setSpriteWidth(int var1) {
      this.spriteWidth = var1;
   }

   public void setSpriteHeight(int var1) {
      this.spriteHeight = var1;
   }

   public int getSpriteHeight() {
      return this.spriteHeight;
   }

   @Override
   public String toString() {
      return this.spriteLocation
         + ", width: "
         + this.spriteWidth
         + ", height: "
         + this.spriteHeight
         + ", frames: "
         + this.spriteAnimationMetadata.getFrameCount()
         + ", scale: "
         + this.scaleFactor;
   }

   public _Ч/* $VF was: 2Ч*/(до var1, int var2, int var3, ТГ var4) {
      this.spriteLocation = var1;
      this.spriteWidth = var2;
      this.spriteHeight = var3;
      this.spriteAnimationMetadata = var4;
   }

   public ТГ getSpriteAnimationMetadata() {
      return this.spriteAnimationMetadata;
   }

   public void setScaleFactor(double var1) {
      this.scaleFactor = var1;
   }
}
