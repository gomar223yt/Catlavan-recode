package sg;

class Л_ implements иЦ {
   2Ч spriteInfo;
   int width;
   int height;

   public Л_(2Ч var1, int var2) {
      this.spriteInfo = var1;
      this.width = гЙ.getMipmapDimension(var1.getSpriteWidth(), var2);
      this.height = гЙ.getMipmapDimension(var1.getSpriteHeight(), var2);
   }

   @Override
   public String toString() {
      return "Holder{width=" + this.width + ", height=" + this.height + ", name=" + this.spriteInfo.getSpriteLocation() + "}";
   }
}
