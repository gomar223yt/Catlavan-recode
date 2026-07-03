package sg;

class мв implements рД {
   0с position;
   float textureU;
   float textureV;

   public мв setTextureUV(float var1, float var2) {
      return new мв(this.position, var1, var2);
   }

   public мв(float var1, float var2, float var3, float var4, float var5) {
      this(new 0с(var1, var2, var3), var4, var5);
   }

   public мв(0с var1, float var2, float var3) {
      this.position = var1;
      this.textureU = var2;
      this.textureV = var3;
   }
}
