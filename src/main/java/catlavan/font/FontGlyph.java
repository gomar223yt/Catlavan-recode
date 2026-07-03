package catlavan.font;

import sg.26$Л;
import sg.26$ж;
import sg.ЖБ;
import sg.Ф8;
import sg.Я3;
import sg.лМ;
import sg.пВ;

public final class FontGlyph implements пВ {
   int charCode;
   float advance;
   float u0;
   float v0;
   float u1;
   float v1;
   float width;
   float height;
   float yOffset;
   static ЖБ bufferBuilder;
   static Я3 tessellator;

   public FontGlyph(26$ж var1, float var2, float var3) {
      this.charCode = var1.АР();
      this.advance = var1.ЪЯ();
      26$Л var4 = var1.А();
      if (var4 != null) {
         this.u0 = var4.Цш() / var2;
         this.v0 = var4.Цо() / var2;
         this.u1 = 1.0F - var4.Ць() / var3;
         this.v1 = 1.0F - var4.Цф() / var3;
      } else {
         this.u0 = 0.0F;
         this.v0 = 0.0F;
         this.u1 = 0.0F;
         this.v1 = 0.0F;
      }

      26$Л var5 = var1.O();
      if (var5 != null) {
         this.width = var5.Цо() - var5.Цш();
         this.height = var5.Ць() - var5.Цф();
         this.yOffset = var5.Ць();
      } else {
         this.width = 0.0F;
         this.height = 0.0F;
         this.yOffset = 0.0F;
      }
   }

   public float render(Ф8 var1, float var2, float var3, float var4, float var5) {
      float var6 = var4 - this.yOffset * var2 - 1.0F;
      float var7 = this.width * var2;
      float var8 = this.height * var2;
      bufferBuilder.begin(7, лМ.POSITION_COLOR_TEX);
      bufferBuilder.Х(var1, var3, var6, var5).color(255, 255, 255, 255).tex(this.u0, this.u1).endVertex();
      bufferBuilder.Х(var1, var3, var6 + var8, var5).color(255, 255, 255, 255).tex(this.u0, this.v1).endVertex();
      bufferBuilder.Х(var1, var3 + var7, var6 + var8, var5).color(255, 255, 255, 255).tex(this.v0, this.v1).endVertex();
      bufferBuilder.Х(var1, var3 + var7, var6, var5).color(255, 255, 255, 255).tex(this.v0, this.u1).endVertex();
      tessellator.draw();
      return this.method9018(var2);
   }

   public float method9018(float var1) {
      return this.width * (var1 - 1.0F) + (Character.isSpaceChar(this.charCode) ? this.advance * var1 : 0.0F);
   }
}
