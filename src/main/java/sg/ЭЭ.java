package sg;

public class ЭЭ extends Т3 implements AutoCloseable {
   до textureLocation;
   boolean colored;
   8о entry;
   Аж field_228158_e_;
   Аж field_228159_f_;

   public ЭЭ(до var1, boolean var2) {
      this.textureLocation = var1;
      this.colored = var2;
      this.entry = new 8о(0, 0, 256, 256);
      вO.prepareImage(var2 ? 4Л.RGBA : 4Л.INTENSITY, this.getGlTextureId(), 256, 256);
      this.field_228158_e_ = Аж.getText(var1);
      this.field_228159_f_ = Аж.getTextSeeThrough(var1);
   }

   public до getTextureLocation() {
      return this.textureLocation;
   }

   @Override
   public void close() {
      this.deleteGlTexture();
   }

   public н必 createTexturedGlyph(1ж var1) {
      if (var1.isColored() != this.colored) {
         return null;
      } else {
         8о var2 = this.entry.func_211224_a(var1);
         if (var2 != null) {
            this.bindTexture();
            var1.uploadGlyph(var2.xOffset, var2.yOffset);
            float var3 = 256.0F;
            float var4 = 256.0F;
            float var5 = 0.01F;
            return new н必(
               this.field_228158_e_,
               this.field_228159_f_,
               ((float)var2.xOffset + 0.01F) / 256.0F,
               ((float)var2.xOffset - 0.01F + (float)var1.getWidth()) / 256.0F,
               ((float)var2.yOffset + 0.01F) / 256.0F,
               ((float)var2.yOffset - 0.01F + (float)var1.getHeight()) / 256.0F,
               var1.func_211198_f(),
               var1.func_211199_g(),
               var1.func_211200_h(),
               var1.func_211204_i()
            );
         } else {
            return null;
         }
      }
   }

   @Override
   public void loadTexture(Йу var1) {
   }
}
