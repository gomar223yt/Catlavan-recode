package sg;

import catlavan.render.MatrixStack;
import catlavan.render.RenderSystem;

public class су implements уЗ {
   ГЛ visibility = ГЛ.SHOW;
   static до TEXTURE_TOASTS;
   ЛЫ icon;
   щЖ subtitle;
   щЖ title;
   boolean hasProgressBar;
   float displayedProgress;
   float currentProgress;
   long lastDelta;

   public void hide() {
      this.visibility = ГЛ.HIDE;
   }

   @Override
   public ГЛ func_230444_a_(MatrixStack var1, э0 var2, long var3) {
      var2.getMinecraft().getTextureManager().bindTexture(TEXTURE_TOASTS);
      RenderSystem.color3f(1.0F, 1.0F, 1.0F);
      var2.blit(var1, 0, 0, 0, 96, this.func_230445_a_(), this.func_238540_d_());
      this.icon.func_238543_a_(var1, var2, 6, 6);
      if (this.subtitle == null) {
         var2.getMinecraft().fontRenderer.func_243248_b(var1, this.title, 30.0F, 12.0F, -11534256);
      } else {
         var2.getMinecraft().fontRenderer.func_243248_b(var1, this.title, 30.0F, 7.0F, -11534256);
         var2.getMinecraft().fontRenderer.func_243248_b(var1, this.subtitle, 30.0F, 18.0F, -16777216);
      }

      if (this.hasProgressBar) {
         ФЛ.fill(var1, 3, 28, 157, 29, -1);
         float var5 = (float)УХ.clampedLerp((double)this.displayedProgress, (double)this.currentProgress, (double)((float)(var3 - this.lastDelta) / 100.0F));
         int var6;
         if (this.currentProgress >= this.displayedProgress) {
            var6 = -16755456;
         } else {
            var6 = -11206656;
         }

         ФЛ.fill(var1, 3, 28, (int)(3.0F + 154.0F * var5), 29, var6);
         this.displayedProgress = var5;
         this.lastDelta = var3;
      }

      return this.visibility;
   }

   public су(ЛЫ var1, щЖ var2, щЖ var3, boolean var4) {
      this.icon = var1;
      this.title = var2;
      this.subtitle = var3;
      this.hasProgressBar = var4;
   }

   public void setProgress(float var1) {
      this.currentProgress = var1;
   }
}
