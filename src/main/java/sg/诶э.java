package sg;

import catlavan.render.MatrixStack;
import catlavan.render.RenderSystem;
import java.util.List;

public class 诶э implements уЗ {
   6а advancement;
   static до TEXTURE_TOASTS;
   boolean hasPlayedSound;

   public 诶э(6а var1) {
      this.advancement = var1;
   }

   @Override
   public ГЛ func_230444_a_(MatrixStack var1, э0 var2, long var3) {
      var2.getMinecraft().getTextureManager().bindTexture(TEXTURE_TOASTS);
      RenderSystem.color3f(1.0F, 1.0F, 1.0F);
      Чз var5 = this.advancement.getDisplay();
      var2.blit(var1, 0, 0, 0, 0, this.func_230445_a_(), this.func_238540_d_());
      if (var5 != null) {
         List var6 = var2.getMinecraft().fontRenderer.trimStringToWidth(var5.getTitle(), 125);
         int var7 = var5.getFrame() == юк.CHALLENGE ? 16746751 : 16776960;
         if (var6.size() == 1) {
            var2.getMinecraft().fontRenderer.func_243248_b(var1, var5.getFrame().getTranslatedToast(), 30.0F, 7.0F, var7 | 0xFF000000);
            var2.getMinecraft().fontRenderer.func_238422_b_(var1, (и诶)var6.get(0), 30.0F, 18.0F, -1);
         } else {
            short var8 = 1500;
            float var9 = 300.0F;
            if (var3 < 1500L) {
               int var10 = УХ.floor(УХ.clamp((float)(1500L - var3) / 300.0F, 0.0F, 1.0F) * 255.0F) << 24 | 67108864;
               var2.getMinecraft().fontRenderer.func_243248_b(var1, var5.getFrame().getTranslatedToast(), 30.0F, 11.0F, var7 | var10);
            } else {
               int var14 = УХ.floor(УХ.clamp((float)(var3 - 1500L) / 300.0F, 0.0F, 1.0F) * 252.0F) << 24 | 67108864;
               int var11 = this.func_238540_d_() / 2 - var6.size() * 9 / 2;

               for (и诶 var13 : var6) {
                  var2.getMinecraft().fontRenderer.func_238422_b_(var1, var13, 30.0F, (float)var11, 16777215 | var14);
                  var11 += 9;
               }
            }
         }

         if (!this.hasPlayedSound && var3 > 0L) {
            this.hasPlayedSound = true;
            if (var5.getFrame() == юк.CHALLENGE) {
               var2.getMinecraft().getSoundHandler().play(цъ.master(фы.UI_TOAST_CHALLENGE_COMPLETE, 1.0F, 1.0F));
            }
         }

         var2.getMinecraft().getItemRenderer().renderItemAndEffectIntoGuiWithoutEntity(var5.getIcon(), 8, 8);
         return var3 >= 5000L ? ГЛ.HIDE : ГЛ.SHOW;
      } else {
         return ГЛ.HIDE;
      }
   }
}
